package com.eangly.khmer_calture.data.sync

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import kotlinx.coroutines.flow.first
import java.util.UUID
import javax.inject.Inject
import javax.inject.Singleton

/** Bookkeeping for sync, kept on this phone. */
interface SyncState {
    /** A random id for this phone, so it can ignore its own writes coming back from the cloud. */
    suspend fun deviceId(): String

    /** The account this phone last synced with; null after signing out. */
    suspend fun lastSyncedUid(): String?
    suspend fun setLastSyncedUid(uid: String?)

    /** True while a change on this phone hasn't reached the account yet (e.g. offline). */
    suspend fun hasUnsyncedChanges(): Boolean
    suspend fun setHasUnsyncedChanges(value: Boolean)
}

@Singleton
class DataStoreSyncState @Inject constructor(
    private val dataStore: DataStore<Preferences>,
) : SyncState {

    override suspend fun deviceId(): String {
        dataStore.data.first()[DEVICE_ID]?.let { return it }
        val id = UUID.randomUUID().toString()
        dataStore.edit { prefs -> if (prefs[DEVICE_ID] == null) prefs[DEVICE_ID] = id }
        return dataStore.data.first()[DEVICE_ID] ?: id
    }

    override suspend fun lastSyncedUid(): String? = dataStore.data.first()[LAST_UID]

    override suspend fun setLastSyncedUid(uid: String?) {
        dataStore.edit { prefs -> if (uid == null) prefs.remove(LAST_UID) else prefs[LAST_UID] = uid }
    }

    override suspend fun hasUnsyncedChanges(): Boolean = dataStore.data.first()[DIRTY] ?: false

    override suspend fun setHasUnsyncedChanges(value: Boolean) {
        dataStore.edit { prefs -> prefs[DIRTY] = value }
    }

    private companion object {
        val DEVICE_ID = stringPreferencesKey("sync_device_id")
        val LAST_UID = stringPreferencesKey("sync_last_uid")
        val DIRTY = booleanPreferencesKey("sync_has_unsynced_changes")
    }
}
