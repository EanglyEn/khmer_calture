package com.eangly.khmer_calture.ui.festivals

import com.eangly.khmer_calture.data.model.CulturalItem

data class FestivalsUiState(
    /** Filtered festivals, soonest first. */
    val festivals: List<CulturalItem> = emptyList(),
    /** The next festival from today, regardless of the filter. */
    val nextFestival: CulturalItem? = null,
    val selectedFilterSeason: String? = null,
    val availableSeasons: List<String> = listOf(ALL_SEASONS, "Dry Season (Nov-Apr)", "Monsoon (May-Oct)", "Lunar Calendar"),
    val isLoading: Boolean = false,
) {
    companion object {
        const val ALL_SEASONS = "All Seasons"
    }
}
