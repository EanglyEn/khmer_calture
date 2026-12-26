package com.eangly.khmer_calture.data.repository

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.stringPreferencesKey
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import java.io.IOException
import javax.inject.Inject
import javax.inject.Singleton

interface RecentlyViewedRepository {
    val recentIds: Flow<List<String>>

    suspend fun markViewed(itemId: String)

    companion object {
        const val MAX_RECENT = 10

        fun updated(current: List<String>, itemId: String): List<String> =
            (listOf(itemId) + current.filter { it != itemId }).take(MAX_RECENT)
    }
}

@Singleton
class DataStoreRecentlyViewedRepository @Inject constructor(
    private val dataStore: DataStore<Preferences>,
) : RecentlyViewedRepository {
    override val recentIds: Flow<List<String>> = dataStore.data
        .catch { error -> if (error is IOException) emit(emptyPreferences()) else throw error }
        .map { prefs -> decode(prefs[RECENT_IDS]) }

    override suspend fun markViewed(itemId: String) {
        dataStore.edit { prefs ->
            prefs[RECENT_IDS] = RecentlyViewedRepository.updated(decode(prefs[RECENT_IDS]), itemId).joinToString(",")
        }
    }

    private fun decode(stored: String?): List<String> =
        stored?.split(",")?.filter { it.isNotBlank() } ?: emptyList()

    private companion object {
        val RECENT_IDS = stringPreferencesKey("recent_item_ids")
    }
}
