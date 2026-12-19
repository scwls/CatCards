package com.example.myapplication

import android.content.Context
import androidx.work.Constraints
import androidx.work.CoroutineWorker
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.NetworkType
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.WorkerParameters
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.ByteArrayOutputStream
import java.util.concurrent.TimeUnit

class CloudBackupWorker(appContext: Context, workerParams: WorkerParameters) :
    CoroutineWorker(appContext, workerParams) {

    override suspend fun doWork(): Result = withContext(Dispatchers.IO) {
        try {
            val driveBackupManager = GoogleDriveBackupManager(applicationContext)
            // Пытаемся получить токен тихо
            val token = driveBackupManager.getAccessToken()

            val outputStream = ByteArrayOutputStream()
            createBackup(applicationContext, outputStream)
            val zipBytes = outputStream.toByteArray()

            val existingFile = driveBackupManager.findBackupFile(token, "catcards_backup.zip")
            driveBackupManager.uploadBackup(token, "catcards_backup.zip", zipBytes, existingFile?.first)

            Result.success()
        } catch (e: GoogleDriveBackupManager.ResolutionRequiredException) {
            // Если требуется UI-подтверждение, мы не можем сделать это в фоне
            Result.failure()
        } catch (e: Exception) {
            e.printStackTrace()
            Result.retry()
        }
    }

    companion object {
        fun schedule(context: Context, days: Int) {
            val workManager = WorkManager.getInstance(context)
            if (days <= 0) {
                workManager.cancelUniqueWork("CloudBackupWork")
                return
            }

            val constraints = Constraints.Builder()
                .setRequiredNetworkType(NetworkType.CONNECTED)
                .build()

            val request = PeriodicWorkRequestBuilder<CloudBackupWorker>(
                days.toLong(), TimeUnit.DAYS
            )
                .setConstraints(constraints)
                .build()

            workManager.enqueueUniquePeriodicWork(
                "CloudBackupWork",
                ExistingPeriodicWorkPolicy.UPDATE,
                request
            )
        }
    }
}
