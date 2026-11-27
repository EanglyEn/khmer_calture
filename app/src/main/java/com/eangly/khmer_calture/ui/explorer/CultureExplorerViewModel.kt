package com.eangly.khmer_calture.ui.explorer

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.eangly.khmer_calture.data.model.CulturalItem
import com.eangly.khmer_calture.data.model.CultureCategory
import com.eangly.khmer_calture.data.model.HistoricalPeriod
import com.eangly.khmer_calture.data.repository.KhmerCultureRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.update

class CultureExplorerViewModel(
    private val repository: KhmerCultureRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(ExplorerUiState(isLoading = true))
    val uiState: StateFlow<ExplorerUiState> = _uiState.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    private val _selectedCategory = MutableStateFlow<CultureCategory?>(null)
    private val _selectedEraFilter = MutableStateFlow<String?>(null)
    private val _selectedItem = MutableStateFlow<CulturalItem?>(null)

    init {
        val categories = repository.getCategories()
        _uiState.update { it.copy(categories = categories) }

        combine(
            repository.getAllItems(),
            repository.getFeaturedItems(),
            _searchQuery,
            _selectedCategory,
            _selectedEraFilter,
            _selectedItem
        ) { flows: Array<Any?> ->
            @Suppress("UNCHECKED_CAST")
            val allItems = flows[0] as List<CulturalItem>
            @Suppress("UNCHECKED_CAST")
            val featuredItems = flows[1] as List<CulturalItem>
            val query = flows[2] as String
            val category = flows[3] as CultureCategory?
            val era = flows[4] as String?
            val selectedItem = flows[5] as CulturalItem?

            val filtered = filterItems(allItems, query, category, era)
            ExplorerUiState(
                searchQuery = query,
                selectedCategory = category,
                selectedEraFilter = era,
                selectedItem = selectedItem ?: filtered.firstOrNull(),
                filteredItems = filtered,
                featuredItems = featuredItems,
                categories = categories,
                isLoading = false
            )
        }.onEach { newState ->
            _uiState.value = newState
        }.launchIn(viewModelScope)
    }

    fun setSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun selectCategory(category: CultureCategory?) {
        _selectedCategory.value = if (_selectedCategory.value == category) null else category
    }

    /** Shows exactly [category] (no toggling), e.g. when opening a category from the Categories tab. */
    fun showCategory(category: CultureCategory) {
        _selectedCategory.value = category
    }

    fun selectEraFilter(era: String?) {
        _selectedEraFilter.value = if (era == "All Eras" || _selectedEraFilter.value == era) null else era
    }

    fun selectItem(item: CulturalItem?) {
        _selectedItem.value = item
    }

    fun clearFilters() {
        _searchQuery.value = ""
        _selectedCategory.value = null
        _selectedEraFilter.value = null
    }

    private fun filterItems(
        items: List<CulturalItem>,
        query: String,
        category: CultureCategory?,
        era: String?
    ): List<CulturalItem> {
        val trimmedQuery = query.trim()
        return items.filter { item ->
            val matchesCategory = category == null || item.category == category
            val matchesEra = era == null || HistoricalPeriod.fromDisplayName(era)?.matches(item.historicalEra)
                ?: item.historicalEra.contains(era, ignoreCase = true)
            val matchesQuery = trimmedQuery.isEmpty() || (
                item.title.contains(trimmedQuery, ignoreCase = true) ||
                item.khmerTitle.contains(trimmedQuery, ignoreCase = true) ||
                item.shortDescription.contains(trimmedQuery, ignoreCase = true) ||
                item.description.contains(trimmedQuery, ignoreCase = true) ||
                item.significance.contains(trimmedQuery, ignoreCase = true) ||
                item.tags.any { it.contains(trimmedQuery, ignoreCase = true) } ||
                (item.location != null && (
                    item.location.name.contains(trimmedQuery, ignoreCase = true) ||
                    item.location.province.contains(trimmedQuery, ignoreCase = true)
                ))
            )
            matchesCategory && matchesEra && matchesQuery
        }
    }
}
