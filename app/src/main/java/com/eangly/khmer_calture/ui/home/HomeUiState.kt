package com.eangly.khmer_calture.ui.home

import com.eangly.khmer_calture.data.model.CulturalItem
import com.eangly.khmer_calture.data.model.CultureCategory

data class CategorySummary(
    val category: CultureCategory,
    val itemCount: Int,
    val learnedCount: Int = 0,
    val cover: CulturalItem? = null,
)

data class FactOfTheDay(val item: CulturalItem, val fact: String, val index: Int)

data class HomeUiState(
    val isLoading: Boolean = true,
    val hero: CulturalItem? = null,
    val featured: List<CulturalItem> = emptyList(),
    val categories: List<CategorySummary> = emptyList(),
    val nextFestival: CulturalItem? = null,
    val factOfTheDay: FactOfTheDay? = null,
    val totalItems: Int = 0,
    val recent: List<CulturalItem> = emptyList(),
)
