package com.eangly.khmer_calture.data.sync

import com.eangly.khmer_calture.data.account.awaitResult
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import javax.inject.Inject
import javax.inject.Singleton

/** What is synced to the account. */
data class UserData(
    val wishlist: Set<String> = emptySet(),
    val learned: Set<String> = emptySet(),
    val bestQuizScore: Int = 0,
)

/** The account copy, and which phone wrote it last. */
data class CloudCopy(val data: UserData, val writtenByDevice: String?)

/** The user's data in the cloud: one private document per user. */
interface CloudStore {
    suspend fun read(uid: String): CloudCopy?

    /** Emits the account copy now and whenever it changes (e.g. from another phone). */
    fun observe(uid: String): Flow<CloudCopy?>

    suspend fun write(uid: String, data: UserData, deviceId: String)

    suspend fun delete(uid: String)
}

/**
 * Stores each user's data in Firestore at `users/{uid}`. Firestore keeps a copy on the phone, so
 * changes made offline are sent when the phone is back online. Security rules (firestore.rules)
 * let each user read and write only their own document.
 */
@Singleton
class FirestoreCloudStore @Inject constructor() : CloudStore {

    private val firestore: FirebaseFirestore by lazy { FirebaseFirestore.getInstance() }

    private fun document(uid: String) = firestore.collection("users").document(uid)

    override suspend fun read(uid: String): CloudCopy? =
        document(uid).get().awaitResult().takeIf { it.exists() }?.let { it.data.toCloudCopy() }

    override fun observe(uid: String): Flow<CloudCopy?> = callbackFlow {
        val registration = document(uid).addSnapshotListener { snapshot, error ->
            if (error != null) {
                close(error)
            } else {
                trySend(snapshot?.takeIf { it.exists() }?.data.toCloudCopy())
            }
        }
        awaitClose { registration.remove() }
    }

    override suspend fun write(uid: String, data: UserData, deviceId: String) {
        document(uid).set(
            mapOf(
                "wishlist" to data.wishlist.sorted(),
                "learned" to data.learned.sorted(),
                "bestQuizScore" to data.bestQuizScore,
                "deviceId" to deviceId,
                "updatedAt" to FieldValue.serverTimestamp(),
            )
        ).awaitResult()
    }

    override suspend fun delete(uid: String) {
        document(uid).delete().awaitResult()
    }

    private fun Map<String, Any?>?.toCloudCopy(): CloudCopy? {
        if (this == null) return null
        fun strings(key: String) = (this[key] as? List<*>)?.filterIsInstance<String>()?.toSet() ?: emptySet()
        return CloudCopy(
            data = UserData(
                wishlist = strings("wishlist"),
                learned = strings("learned"),
                bestQuizScore = (this["bestQuizScore"] as? Number)?.toInt() ?: 0,
            ),
            writtenByDevice = this["deviceId"] as? String,
        )
    }
}
