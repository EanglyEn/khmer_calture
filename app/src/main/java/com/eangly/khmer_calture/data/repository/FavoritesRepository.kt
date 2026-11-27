package com.eangly.khmer_calture.data.repository

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.stringSetPreferencesKey
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import java.io.IOException
import javax.inject.Inject
import javax.inject.Singleton

/** The user's saved (favourite) cultural items, by item id. */
interface FavoritesRepository {
    val favoriteIds: Flow<Set<String>>

    suspend fun toggleFavorite(itemId: String)
}

/** Stores favourites in Preferences DataStore so they survive app restarts. */
@Singleton
class DataStoreFavoritesRepository @Inject constructor(
    private val dataStore: DataStore<Preferences>,
) : FavoritesRepository {

    override val favoriteIds: Flow<Set<String>> = dataStore.data
        .catch { error -> if (error is IOException) emit(emptyPreferences()) else throw error }
        .map { prefs -> prefs[FAVORITE_IDS] ?: emptySet() }

    override suspend fun toggleFavorite(itemId: String) {
        dataStore.edit { prefs ->
            val current = prefs[FAVORITE_IDS] ?: emptySet()
            prefs[FAVORITE_IDS] = if (itemId in current) current - itemId else current + itemId
        }
    }

    private companion object {
        val FAVORITE_IDS = stringSetPreferencesKey("favorite_item_ids")
    }
}
