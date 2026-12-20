package com.example.myapplication

import android.app.Activity
import android.content.Context
import android.content.ContextWrapper
import android.util.Log
import androidx.credentials.ClearCredentialStateRequest
import androidx.credentials.CredentialManager
import androidx.credentials.CustomCredential
import androidx.credentials.GetCredentialRequest
import androidx.credentials.exceptions.GetCredentialCancellationException
import androidx.credentials.exceptions.GetCredentialException
import androidx.credentials.exceptions.NoCredentialException
import com.google.android.libraries.identity.googleid.GetGoogleIdOption
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.GoogleAuthProvider
import kotlinx.coroutines.tasks.await

data class GoogleUserData(
    val email: String,
    val displayName: String?,
    val profilePictureUri: String?,
    val idToken: String
)

fun Context.findActivity(): Activity? {
    var currentContext = this
    while (currentContext is ContextWrapper) {
        if (currentContext is Activity) return currentContext
        currentContext = currentContext.baseContext
    }
    return null
}

class GoogleAuthManager(private val context: Context) {
    private val credentialManager = CredentialManager.create(context)

    suspend fun signIn(context: Context): GoogleUserData? {
        val activityContext = context.findActivity() ?: context
        val webClientId = activityContext.getString(R.string.default_web_client_id)
        
        val googleIdOption = GetGoogleIdOption.Builder()
            .setFilterByAuthorizedAccounts(false)
            .setServerClientId(webClientId)
            .setAutoSelectEnabled(false)
            .build()

        val request = GetCredentialRequest.Builder()
            .addCredentialOption(googleIdOption)
            .build()

        return try {
            val result = credentialManager.getCredential(
                request = request,
                context = activityContext
            )

            val credential = result.credential
            if (credential is CustomCredential && credential.type == GoogleIdTokenCredential.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL) {
                val googleIdTokenCredential = GoogleIdTokenCredential.createFrom(credential.data)
                GoogleUserData(
                    email = googleIdTokenCredential.id,
                    displayName = googleIdTokenCredential.displayName,
                    profilePictureUri = googleIdTokenCredential.profilePictureUri?.toString(),
                    idToken = googleIdTokenCredential.idToken
                )
            } else {
                null
            }
        } catch (e: GetCredentialCancellationException) {
            Log.d("GoogleAuthManager", "Sign-in cancelled by user")
            null
        } catch (e: NoCredentialException) {
            Log.e("GoogleAuthManager", "No credentials available: ${e.message}")
            throw e
        } catch (e: GetCredentialException) {
            Log.e("GoogleAuthManager", "GetCredentialException: ${e.message}", e)
            throw e
        } catch (e: Exception) {
            Log.e("GoogleAuthManager", "Sign-in failed: ${e.message}", e)
            throw e
        }
    }

    suspend fun firebaseAuthWithGoogle(idToken: String): String {
        val firebaseAuth = FirebaseAuth.getInstance()
        val credential = GoogleAuthProvider.getCredential(idToken, null)
        val authResult = firebaseAuth.signInWithCredential(credential).await()
        return authResult.user?.uid ?: throw IllegalStateException("Firebase user is null after sign in")
    }

    suspend fun signOut(context: Context) {
        try {
            credentialManager.clearCredentialState(ClearCredentialStateRequest())
        } catch (e: Exception) {
            Log.e("GoogleAuthManager", "Error clearing credential state: ${e.message}", e)
        }
        FirebaseAuth.getInstance().signOut()
    }
}
