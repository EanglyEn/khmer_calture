package com.eangly.khmer_calture.data.repository

import com.eangly.khmer_calture.data.model.CulturalItem
import com.eangly.khmer_calture.data.model.CultureCategory
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Serves the built-in sample data. Hilt keeps a single instance for the whole app
 * (see [com.eangly.khmer_calture.di.RepositoryModule]).
 */
@Singleton
class OfflineKhmerCultureRepository(
    private val initialItems: List<CulturalItem>,
) : KhmerCultureRepository {

    @Inject
    constructor() : this(KhmerCultureSampleData.items)

    override fun getAllItems(): Flow<List<CulturalItem>> = flow {
        emit(initialItems)
    }

    override suspend fun getItemById(id: String): CulturalItem? {
        return initialItems.firstOrNull { it.id.equals(id, ignoreCase = true) }
    }

    override fun getItemsByCategory(category: CultureCategory): Flow<List<CulturalItem>> = flow {
        val filtered = initialItems.filter { it.category == category }
        emit(filtered)
    }

    override fun searchItems(query: String): Flow<List<CulturalItem>> = flow {
        val trimmedQuery = query.trim()
        if (trimmedQuery.isEmpty()) {
            emit(initialItems)
            return@flow
        }

        val results = initialItems.filter { item ->
            item.title.contains(trimmedQuery, ignoreCase = true) ||
                    item.khmerTitle.contains(trimmedQuery, ignoreCase = true) ||
                    item.shortDescription.contains(trimmedQuery, ignoreCase = true) ||
                    item.description.contains(trimmedQuery, ignoreCase = true) ||
                    item.significance.contains(trimmedQuery, ignoreCase = true) ||
                    item.historicalEra.contains(trimmedQuery, ignoreCase = true) ||
                    item.tags.any { tag -> tag.contains(trimmedQuery, ignoreCase = true) } ||
                    (item.location != null && (
                            item.location.name.contains(trimmedQuery, ignoreCase = true) ||
                                    item.location.province.contains(trimmedQuery, ignoreCase = true)
                            ))
        }
        emit(results)
    }

    override fun getFeaturedItems(): Flow<List<CulturalItem>> = flow {
        val featured = initialItems.filter { it.isFeatured }
        emit(featured)
    }

    override fun getCategories(): List<CultureCategory> {
        return CultureCategory.entries
    }
}
