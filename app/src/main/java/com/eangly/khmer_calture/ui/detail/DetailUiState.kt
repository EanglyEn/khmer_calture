package com.eangly.khmer_calture.ui.detail

import com.eangly.khmer_calture.data.model.CulturalItem

data class DetailUiState(
    val isLoading: Boolean = true,
    val item: CulturalItem? = null,
    val isInWishlist: Boolean = false,
    val isLearned: Boolean = false,
    val related: List<CulturalItem> = emptyList(),
    val notFound: Boolean = false,
)
