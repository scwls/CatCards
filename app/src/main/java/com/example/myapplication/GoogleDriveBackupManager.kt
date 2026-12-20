package com.example.myapplication

import android.app.PendingIntent
import android.content.Context
import android.net.Uri
import android.util.Log
import com.google.android.gms.auth.api.identity.AuthorizationRequest
import com.google.android.gms.auth.api.identity.Identity
import com.google.android.gms.common.api.Scope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.tasks.await
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.MultipartBody
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONArray
import org.json.JSONObject
import java.io.ByteArrayOutputStream
import java.io.File
import java.io.InputStream
import java.io.OutputStream
import java.util.zip.ZipEntry
import java.util.zip.ZipInputStream
import java.util.zip.ZipOutputStream

class GoogleDriveBackupManager(private val context: Context) {
    private val client = OkHttpClient()
    private val scope = Scope("https://www.googleapis.com/auth/drive.appdata")

    suspend fun getAccessToken(): String {
        return withContext(Dispatchers.IO) {
            val authorizationClient = Identity.getAuthorizationClient(context)
            val request = AuthorizationRequest.builder().setRequestedScopes(listOf(scope)).build()
            val result = authorizationClient.authorize(request).await()
            
            if (result.hasResolution()) {
                throw ResolutionRequiredException(result.pendingIntent)
            }
            
            result.accessToken ?: throw IllegalStateException("Access token is null")
        }
    }
    
    class ResolutionRequiredException(val pendingIntent: PendingIntent?) : Exception()

    suspend fun findBackupFile(accessToken: String, fileName: String): Pair<String, String>? {
        return withContext(Dispatchers.IO) {
            val url = "https://www.googleapis.com/drive/v3/files?spaces=appDataFolder&q=name='$fileName'&fields=files(id,modifiedTime)"
            val request = Request.Builder()
                .url(url)
                .header("Authorization", "Bearer $accessToken")
                .build()

            client.newCall(request).execute().use { response ->
                if (!response.isSuccessful) {
                    throw Exception("Failed to find backup: ${response.code} ${response.message}")
                }
                
                val body = response.body?.string() ?: throw Exception("Empty response body")
                val json = JSONObject(body)
                val files = json.optJSONArray("files")
                
                if (files != null && files.length() > 0) {
                    val fileObj = files.getJSONObject(0)
                    val id = fileObj.getString("id")
                    val modifiedTime = fileObj.optString("modifiedTime", "Unknown")
                    Pair(id, modifiedTime)
                } else {
                    null
                }
            }
        }
    }

    suspend fun uploadBackup(accessToken: String, fileName: String, zipBytes: ByteArray, existingFileId: String?) {
        withContext(Dispatchers.IO) {
            val metadata = JSONObject().apply {
                put("name", fileName)
                if (existingFileId == null) {
                    put("parents", JSONArray(listOf("appDataFolder")))
                }
            }.toString()

            val metadataBody = metadata.toRequestBody("application/json; charset=UTF-8".toMediaType())
            val fileBody = zipBytes.toRequestBody("application/zip".toMediaType())

            val requestBody = MultipartBody.Builder()
                .setType(MultipartBody.FORM)
                .addFormDataPart("metadata", "metadata", metadataBody)
                .addFormDataPart("file", fileName, fileBody)
                .build()
                
            val url = if (existingFileId != null) {
                // Если мы загружаем файл, который был создан другим скоупом (что бывает редко в appDataFolder), 
                // нам может не хватить прав для PATCH, если файл "принадлежит" не нам.
                // В таком случае лучше пересоздать файл.
                "https://www.googleapis.com/upload/drive/v3/files/$existingFileId?uploadType=multipart"
            } else {
                "https://www.googleapis.com/upload/drive/v3/files?uploadType=multipart"
            }
            
            val builder = Request.Builder()
                .url(url)
                .header("Authorization", "Bearer $accessToken")
            
            val request = if (existingFileId != null) {
                builder.patch(requestBody).build()
            } else {
                builder.post(requestBody).build()
            }

            client.newCall(request).execute().use { response ->
                if (!response.isSuccessful) {
                    val errorBody = response.body?.string() ?: ""
                    
                    if ((response.code == 403 || response.code == 404 || errorBody.contains("insufficientFilePermissions")) && existingFileId != null) {
                        // Если 403 (insufficientFilePermissions) или 404 на PATCH, значит файл был 
                        // создан кем-то другим, через другой скоуп, или вообще пропал. 
                        
                        // Пытаемся удалить старый файл, хотя скорее всего тоже получим 403
                        try {
                            val deleteUrl = "https://www.googleapis.com/drive/v3/files/$existingFileId"
                            val deleteRequest = Request.Builder()
                                .url(deleteUrl)
                                .header("Authorization", "Bearer $accessToken")
                                .delete()
                                .build()
                            client.newCall(deleteRequest).execute().close()
                        } catch (e: Exception) {
                            // Игнорируем ошибку удаления
                        }

                        // ВАЖНО: вызываем создание нового файла без существующего ID (POST-запрос)
                        uploadBackup(accessToken, fileName, zipBytes, null)
                        return@use
                    }
                    
                    throw Exception("Failed to upload backup: ${response.code}\n$errorBody")
                }
            }
        }
    }

    suspend fun downloadBackup(accessToken: String, fileId: String): ByteArray {
        return withContext(Dispatchers.IO) {
            val url = "https://www.googleapis.com/drive/v3/files/$fileId?alt=media"
            val request = Request.Builder()
                .url(url)
                .header("Authorization", "Bearer $accessToken")
                .build()

            client.newCall(request).execute().use { response ->
                if (!response.isSuccessful) {
                    throw Exception("Failed to download backup: ${response.code} ${response.message}")
                }
                response.body?.bytes() ?: throw Exception("Empty response body")
            }
        }
    }

    suspend fun deleteBackupFile(accessToken: String, fileId: String) {
        withContext(Dispatchers.IO) {
            val deleteUrl = "https://www.googleapis.com/drive/v3/files/$fileId"
            val deleteRequest = Request.Builder()
                .url(deleteUrl)
                .header("Authorization", "Bearer $accessToken")
                .delete()
                .build()
            client.newCall(deleteRequest).execute().close()
        }
    }

    suspend fun deleteCloudBackupIfExists(fileName: String = "catcards_backup.zip") {
        try {
            val accessToken = getAccessToken()
            val backup = findBackupFile(accessToken, fileName)
            if (backup != null) {
                deleteBackupFile(accessToken, backup.first)
            }
        } catch (e: Exception) {
            Log.e("GoogleDriveBackupManager", "Error deleting cloud backup: ${e.message}")
        }
    }
}
