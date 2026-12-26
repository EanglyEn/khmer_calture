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

data class AppUser(
    val uid: String,
    val name: String?,
    val email: String?,
    val photoUrl: String?,
)

interface AuthRepository {
    val isAvailable: Boolean

    val currentUser: StateFlow<AppUser?>

    suspend fun signInWithGoogle(idToken: String): AppUser

    suspend fun signOut()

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
