package com.eangly.khmer_calture.ui.explorer

import com.eangly.khmer_calture.data.model.CulturalItem
import com.eangly.khmer_calture.data.model.CultureCategory
import com.eangly.khmer_calture.data.model.HistoricalPeriod

data class ExplorerUiState(
    val searchQuery: String = "",
    val selectedCategory: CultureCategory? = null,
    val selectedEraFilter: String? = null,
    val availableEras: List<String> = listOf("All Eras") + HistoricalPeriod.entries.map { it.displayName },
    val selectedItem: CulturalItem? = null,
    val filteredItems: List<CulturalItem> = emptyList(),
    val featuredItems: List<CulturalItem> = emptyList(),
    val categories: List<CultureCategory> = emptyList(),
    val isLoading: Boolean = false
)
