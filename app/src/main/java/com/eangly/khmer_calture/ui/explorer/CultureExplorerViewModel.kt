package com.eangly.khmer_calture.ui.explorer

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.eangly.khmer_calture.data.model.CulturalItem
import com.eangly.khmer_calture.data.model.CultureCategory
import com.eangly.khmer_calture.data.model.HistoricalPeriod
import com.eangly.khmer_calture.data.repository.KhmerCultureRepository
import dagger.assisted.Assisted
import dagger.assisted.AssistedFactory
import dagger.assisted.AssistedInject
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.update

/**
 * Search and filters for the Explore tab. [initialCategory] and [initialQuery] come from the
 * navigation route (e.g. tapping a category on Home), passed in by Hilt's assisted injection.
 */
@HiltViewModel(assistedFactory = CultureExplorerViewModel.Factory::class)
class CultureExplorerViewModel @AssistedInject constructor(
    private val repository: KhmerCultureRepository,
    @Assisted initialCategory: CultureCategory?,
    @Assisted initialQuery: String,
) : ViewModel() {

    @AssistedFactory
    interface Factory {
        fun create(initialCategory: CultureCategory?, initialQuery: String): CultureExplorerViewModel
    }

    private val _uiState = MutableStateFlow(ExplorerUiState(isLoading = true))
    val uiState: StateFlow<ExplorerUiState> = _uiState.asStateFlow()

    private val _searchQuery = MutableStateFlow(initialQuery)
    private val _selectedCategory = MutableStateFlow(initialCategory)
    private val _selectedEraFilter = MutableStateFlow<String?>(null)

    init {
        val categories = repository.getCategories()
        _uiState.update { it.copy(categories = categories) }

        combine(
            repository.getAllItems(),
            _searchQuery,
            _selectedCategory,
            _selectedEraFilter,
        ) { allItems, query, category, era ->
            ExplorerUiState(
                searchQuery = query,
                selectedCategory = category,
                selectedEraFilter = era,
                filteredItems = filterItems(allItems, query, category, era),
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
        _selectedEraFilter.value = if (era == ExplorerUiState.ALL_ERAS || _selectedEraFilter.value == era) null else era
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
                // Khmer descriptions too, so a search typed in Khmer finds more than titles.
                item.khmer?.shortDescription?.contains(trimmedQuery) == true ||
                item.khmer?.description?.contains(trimmedQuery) == true ||
                item.historicalEra.contains(trimmedQuery, ignoreCase = true) ||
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
