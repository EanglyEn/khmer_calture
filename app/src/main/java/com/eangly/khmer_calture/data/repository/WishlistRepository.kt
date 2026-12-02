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

/** The user's wishlist: cultural items they want to remember or visit, by item id. */
interface WishlistRepository {
    val wishlistIds: Flow<Set<String>>

    suspend fun toggleWishlist(itemId: String)

    /** Replaces the whole wishlist, e.g. with the copy saved to the user's account. */
    suspend fun replaceAll(itemIds: Set<String>)
}

/** Stores the wishlist in Preferences DataStore so it survives app restarts. */
@Singleton
class DataStoreWishlistRepository @Inject constructor(
    private val dataStore: DataStore<Preferences>,
) : WishlistRepository {

    override val wishlistIds: Flow<Set<String>> = dataStore.data
        .catch { error -> if (error is IOException) emit(emptyPreferences()) else throw error }
        .map { prefs -> prefs[WISHLIST_IDS] ?: emptySet() }

    override suspend fun toggleWishlist(itemId: String) {
        dataStore.edit { prefs ->
            val current = prefs[WISHLIST_IDS] ?: emptySet()
            prefs[WISHLIST_IDS] = if (itemId in current) current - itemId else current + itemId
        }
    }

    override suspend fun replaceAll(itemIds: Set<String>) {
        dataStore.edit { prefs -> prefs[WISHLIST_IDS] = itemIds }
    }

    private companion object {
        // The stored key keeps its original name so wishlists saved by earlier versions still load.
        val WISHLIST_IDS = stringSetPreferencesKey("favorite_item_ids")
    }
}
