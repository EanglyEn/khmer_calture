package com.eangly.khmer_calture.ui.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.eangly.khmer_calture.data.model.CulturalItem
import com.eangly.khmer_calture.data.repository.KhmerCultureRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class CulturalDetailViewModel(
    private val repository: KhmerCultureRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(DetailUiState())
    val uiState: StateFlow<DetailUiState> = _uiState.asStateFlow()

    private val favorites = mutableSetOf<String>()

    fun loadItem(itemId: String) {
        _uiState.update { it.copy(itemId = itemId, isLoading = true, error = null) }
        viewModelScope.launch {
            val item = repository.getItemById(itemId)
            if (item != null) {
                _uiState.update {
                    it.copy(
                        culturalItem = item,
                        isFavorite = favorites.contains(item.id),
                        isLoading = false,
                        error = null
                    )
                }
            } else {
                _uiState.update {
                    it.copy(
                        culturalItem = null,
                        isLoading = false,
                        error = "Item not found with id: $itemId"
                    )
                }
            }
        }
    }

    fun setItemDirectly(item: CulturalItem?) {
        if (item == null) {
            _uiState.update { DetailUiState() }
        } else {
            _uiState.update {
                it.copy(
                    itemId = item.id,
                    culturalItem = item,
                    isFavorite = favorites.contains(item.id),
                    isLoading = false,
                    error = null
                )
            }
        }
    }

    fun toggleFavorite() {
        val currentItem = _uiState.value.culturalItem ?: return
        val id = currentItem.id
        if (favorites.contains(id)) {
            favorites.remove(id)
        } else {
            favorites.add(id)
        }
        _uiState.update { it.copy(isFavorite = favorites.contains(id)) }
    }
}
