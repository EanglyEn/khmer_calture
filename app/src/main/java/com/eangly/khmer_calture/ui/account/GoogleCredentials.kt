package com.eangly.khmer_calture.ui.account

import android.content.Context
import androidx.credentials.ClearCredentialStateRequest
import androidx.credentials.CredentialManager
import androidx.credentials.CustomCredential
import androidx.credentials.GetCredentialRequest
import androidx.credentials.exceptions.GetCredentialCancellationException
import androidx.credentials.exceptions.GetCredentialException
import com.google.android.libraries.identity.googleid.GetSignInWithGoogleOption
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential

/** Result of asking the phone for the user's Google account. */
sealed interface GoogleTokenResult {
    data class Success(val idToken: String) : GoogleTokenResult
    data object Cancelled : GoogleTokenResult
    data class Failed(val reason: String?) : GoogleTokenResult
}

/**
 * Shows Google's account picker (Android Credential Manager) and returns a Google ID token for
 * Firebase. [activityContext] must be an Activity, because the picker is shown over it.
 */
suspend fun requestGoogleIdToken(activityContext: Context): GoogleTokenResult {
    val serverClientId = webClientId(activityContext)
        ?: return GoogleTokenResult.Failed("Firebase is not configured (no default_web_client_id)")
    val request = GetCredentialRequest.Builder()
        .addCredentialOption(GetSignInWithGoogleOption.Builder(serverClientId).build())
        .build()
    return try {
        val credential = CredentialManager.create(activityContext).getCredential(activityContext, request).credential
        if (credential is CustomCredential && credential.type == GoogleIdTokenCredential.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL) {
            GoogleTokenResult.Success(GoogleIdTokenCredential.createFrom(credential.data).idToken)
        } else {
            GoogleTokenResult.Failed("Unexpected credential type")
        }
    } catch (e: GetCredentialCancellationException) {
        GoogleTokenResult.Cancelled
    } catch (e: GetCredentialException) {
        GoogleTokenResult.Failed(e.message)
    }
}

/** Forgets the chosen Google account on this phone, so the next sign-in asks again. */
suspend fun clearGoogleCredentials(context: Context) {
    runCatching { CredentialManager.create(context).clearCredentialState(ClearCredentialStateRequest()) }
}

/**
 * The OAuth web client id that the google-services Gradle plugin writes into resources from
 * google-services.json. Looked up by name so the app still builds without that file.
 */
private fun webClientId(context: Context): String? {
    @Suppress("DiscouragedApi")
    val id = context.resources.getIdentifier("default_web_client_id", "string", context.packageName)
    return if (id == 0) null else context.getString(id)
}
