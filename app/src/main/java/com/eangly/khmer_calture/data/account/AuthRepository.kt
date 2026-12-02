package com.eangly.khmer_calture.data.account

import android.content.Context
import com.eangly.khmer_calture.data.sync.CloudStore
import com.google.firebase.FirebaseApp
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.auth.GoogleAuthProvider
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject
import javax.inject.Singleton

/** The signed-in user, as the app shows them. */
data class AppUser(
    val uid: String,
    val name: String?,
    val email: String?,
    val photoUrl: String?,
)

/** Optional sign-in. The app works fully without it; signing in backs up and syncs the user's data. */
interface AuthRepository {
    /** False when this build has no Firebase project configured (no google-services.json). */
    val isAvailable: Boolean

    val currentUser: StateFlow<AppUser?>

    /** Signs in to Firebase with a Google ID token obtained on the phone. */
    suspend fun signInWithGoogle(idToken: String): AppUser

    suspend fun signOut()

    /**
     * Permanently deletes the account and its cloud copy. Firebase only allows this shortly after
     * signing in, so it re-checks the user with a fresh Google ID token first.
     * Data on this phone is kept.
     */
    suspend fun deleteAccount(idToken: String)
}

@Singleton
class FirebaseAuthRepository @Inject constructor(
    @ApplicationContext context: Context,
    private val cloudStore: CloudStore,
) : AuthRepository {

    override val isAvailable: Boolean = FirebaseApp.getApps(context).isNotEmpty()

    private val auth: FirebaseAuth? = if (isAvailable) FirebaseAuth.getInstance() else null

    private val user = MutableStateFlow(auth?.currentUser?.toAppUser())
    override val currentUser: StateFlow<AppUser?> = user.asStateFlow()

    init {
        auth?.addAuthStateListener { user.value = it.currentUser?.toAppUser() }
    }

    override suspend fun signInWithGoogle(idToken: String): AppUser {
        val auth = requireAuth()
        val result = auth.signInWithCredential(GoogleAuthProvider.getCredential(idToken, null)).awaitResult()
        return checkNotNull(result.user) { "Sign-in returned no user" }.toAppUser()
    }

    override suspend fun signOut() {
        auth?.signOut()
    }

    override suspend fun deleteAccount(idToken: String) {
        val firebaseUser = requireAuth().currentUser ?: return
        firebaseUser.reauthenticate(GoogleAuthProvider.getCredential(idToken, null)).awaitResult()
        cloudStore.delete(firebaseUser.uid)
        firebaseUser.delete().awaitResult()
    }

    private fun requireAuth(): FirebaseAuth = checkNotNull(auth) { "Firebase is not configured in this build" }

    private fun FirebaseUser.toAppUser() = AppUser(
        uid = uid,
        name = displayName,
        email = email,
        photoUrl = photoUrl?.toString(),
    )
}
