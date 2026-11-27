package com.eangly.khmer_calture.ui.festivals

import com.eangly.khmer_calture.data.model.CulturalItem

data class FestivalsUiState(
    val festivals: List<CulturalItem> = emptyList(),
    val selectedFestival: CulturalItem? = null,
    val selectedFilterSeason: String? = null,
    val availableSeasons: List<String> = listOf("All Seasons", "Dry Season (Nov-Apr)", "Monsoon (May-Oct)", "Lunar Calendar"),
    val isLoading: Boolean = false
)
