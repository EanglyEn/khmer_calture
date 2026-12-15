package com.eangly.khmer_calture.data.repository

import com.eangly.khmer_calture.data.model.CulturalItem
import com.eangly.khmer_calture.data.model.CultureCategory
import kotlinx.coroutines.flow.Flow

interface KhmerCultureRepository {
    /**
     * Loads the items if they aren't loaded yet. Returns false when they couldn't be loaded
     * (e.g. the API can't be reached); call again to retry.
     */
    suspend fun load(): Boolean

    /**
     * Retrieves all Khmer cultural items.
     */
    fun getAllItems(): Flow<List<CulturalItem>>

    /**
     * Retrieves a specific item by its unique ID.
     */
    suspend fun getItemById(id: String): CulturalItem?

    /**
     * Retrieves items filtered by category.
     */
    fun getItemsByCategory(category: CultureCategory): Flow<List<CulturalItem>>

    /**
     * Searches items matching title, khmer title, description, significance, tags, or location.
     */
    fun searchItems(query: String): Flow<List<CulturalItem>>

    /**
     * Retrieves featured cultural items for home screen or spotlight.
     */
    fun getFeaturedItems(): Flow<List<CulturalItem>>

    /**
     * Returns all available cultural categories.
     */
    fun getCategories(): List<CultureCategory>
}
