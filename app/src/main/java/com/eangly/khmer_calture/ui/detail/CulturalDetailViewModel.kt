package com.eangly.khmer_calture.ui.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.eangly.khmer_calture.data.model.CulturalItem
import com.eangly.khmer_calture.data.repository.WishlistRepository
import com.eangly.khmer_calture.data.repository.KhmerCultureRepository
import com.eangly.khmer_calture.data.repository.RecentlyViewedRepository
import dagger.assisted.Assisted
import dagger.assisted.AssistedFactory
import dagger.assisted.AssistedInject
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class DetailUiState(
    val isLoading: Boolean = true,
    val item: CulturalItem? = null,
    val isInWishlist: Boolean = false,
    /** Other items in the same category, for "More like this". */
    val related: List<CulturalItem> = emptyList(),
    val notFound: Boolean = false,
)

/** One item's detail page. [itemId] comes from the navigation route via assisted injection. */
@HiltViewModel(assistedFactory = CulturalDetailViewModel.Factory::class)
class CulturalDetailViewModel @AssistedInject constructor(
    @Assisted private val itemId: String,
    private val repository: KhmerCultureRepository,
    private val wishlistRepository: WishlistRepository,
    private val recentlyViewed: RecentlyViewedRepository,
) : ViewModel() {

    @AssistedFactory
    interface Factory {
        fun create(itemId: String): CulturalDetailViewModel
    }

    val uiState: StateFlow<DetailUiState> = combine(
        repository.getAllItems(),
        wishlistRepository.wishlistIds,
    ) { items, wishlistIds ->
        val item = items.firstOrNull { it.id.equals(itemId, ignoreCase = true) }
            ?: return@combine DetailUiState(isLoading = false, notFound = true)
        DetailUiState(
            isLoading = false,
            item = item,
            isInWishlist = item.id in wishlistIds,
            related = items
                .filter { it.category == item.category && it.id != item.id }
                .sortedByDescending { it.isFeatured }
                .take(MAX_RELATED),
        )
    }.stateIn(viewModelScope, SharingStarted.Eagerly, DetailUiState())

    init {
        // Remember this page for Home's "Recently viewed" row (only real items, by their exact id).
        viewModelScope.launch {
            repository.getItemById(itemId)?.let { recentlyViewed.markViewed(it.id) }
        }
    }

    fun toggleWishlist() {
        val id = uiState.value.item?.id ?: return
        viewModelScope.launch { wishlistRepository.toggleWishlist(id) }
    }

    private companion object {
        const val MAX_RELATED = 6
    }
}
