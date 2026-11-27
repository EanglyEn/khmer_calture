package com.eangly.khmer_calture.ui.saved

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.eangly.khmer_calture.data.model.CulturalItem
import com.eangly.khmer_calture.data.repository.FavoritesRepository
import com.eangly.khmer_calture.data.repository.KhmerCultureRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

data class SavedUiState(
    val isLoading: Boolean = true,
    val items: List<CulturalItem> = emptyList(),
)

@HiltViewModel
class SavedViewModel @Inject constructor(
    repository: KhmerCultureRepository,
    private val favoritesRepository: FavoritesRepository,
) : ViewModel() {

    val uiState: StateFlow<SavedUiState> = combine(
        repository.getAllItems(),
        favoritesRepository.favoriteIds,
    ) { items, favoriteIds ->
        SavedUiState(isLoading = false, items = items.filter { it.id in favoriteIds }.sortedBy { it.title })
    }.stateIn(viewModelScope, SharingStarted.Eagerly, SavedUiState())

    fun remove(itemId: String) {
        viewModelScope.launch { favoritesRepository.toggleFavorite(itemId) }
    }
}
