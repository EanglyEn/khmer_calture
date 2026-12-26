package com.eangly.khmer_calture.data.repository

import com.eangly.khmer_calture.data.model.CulturalItem
import com.eangly.khmer_calture.data.model.CultureCategory
import kotlinx.coroutines.flow.Flow

interface KhmerCultureRepository {
    suspend fun load(): Boolean

    fun getAllItems(): Flow<List<CulturalItem>>

    suspend fun getItemById(id: String): CulturalItem?

    fun getItemsByCategory(category: CultureCategory): Flow<List<CulturalItem>>

    fun searchItems(query: String): Flow<List<CulturalItem>>

    fun getFeaturedItems(): Flow<List<CulturalItem>>

    fun getCategories(): List<CultureCategory>
}
