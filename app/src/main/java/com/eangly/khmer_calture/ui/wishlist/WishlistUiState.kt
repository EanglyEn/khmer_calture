package com.eangly.khmer_calture.ui.wishlist

import com.eangly.khmer_calture.data.model.CulturalItem

data class WishlistUiState(
    val isLoading: Boolean = true,
    val items: List<CulturalItem> = emptyList(),
)
