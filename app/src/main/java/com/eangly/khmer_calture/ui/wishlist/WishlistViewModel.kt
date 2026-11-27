package com.eangly.khmer_calture.ui.wishlist

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.eangly.khmer_calture.data.model.CulturalItem
import com.eangly.khmer_calture.data.repository.WishlistRepository
import com.eangly.khmer_calture.data.repository.KhmerCultureRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

data class WishlistUiState(
    val isLoading: Boolean = true,
    val items: List<CulturalItem> = emptyList(),
)

@HiltViewModel
class WishlistViewModel @Inject constructor(
    repository: KhmerCultureRepository,
    private val wishlistRepository: WishlistRepository,
) : ViewModel() {

    val uiState: StateFlow<WishlistUiState> = combine(
        repository.getAllItems(),
        wishlistRepository.wishlistIds,
    ) { items, wishlistIds ->
        WishlistUiState(isLoading = false, items = items.filter { it.id in wishlistIds }.sortedBy { it.title })
    }.stateIn(viewModelScope, SharingStarted.Eagerly, WishlistUiState())

    fun remove(itemId: String) {
        viewModelScope.launch { wishlistRepository.toggleWishlist(itemId) }
    }
}
