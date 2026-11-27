package com.eangly.khmer_calture.ui.detail

import com.eangly.khmer_calture.data.model.CulturalItem

data class DetailUiState(
    val itemId: String? = null,
    val culturalItem: CulturalItem? = null,
    val isFavorite: Boolean = false,
    val isLoading: Boolean = false,
    val error: String? = null
)
