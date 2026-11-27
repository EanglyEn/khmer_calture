package com.eangly.khmer_calture.ui.festivals

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.eangly.khmer_calture.data.model.CategoryDetails
import com.eangly.khmer_calture.data.model.CulturalItem
import com.eangly.khmer_calture.data.model.CultureCategory
import com.eangly.khmer_calture.data.repository.KhmerCultureRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach

class FestivalsViewModel(
    private val repository: KhmerCultureRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(FestivalsUiState(isLoading = true))
    val uiState: StateFlow<FestivalsUiState> = _uiState.asStateFlow()

    private val _selectedFestival = MutableStateFlow<CulturalItem?>(null)
    private val _selectedFilterSeason = MutableStateFlow<String?>(null)

    init {
        combine(
            repository.getItemsByCategory(CultureCategory.FESTIVALS),
            _selectedFestival,
            _selectedFilterSeason
        ) { festivals, selected, season ->
            val filtered = if (season == null || season == "All Seasons") {
                festivals
            } else {
                festivals.filter { matchesSeason(it, season) }
            }

            FestivalsUiState(
                festivals = filtered,
                selectedFestival = selected ?: filtered.firstOrNull(),
                selectedFilterSeason = season,
                isLoading = false
            )
        }.onEach { newState ->
            _uiState.value = newState
        }.launchIn(viewModelScope)
    }

    fun selectFestival(festival: CulturalItem?) {
        _selectedFestival.value = festival
    }

    fun setFilterSeason(season: String?) {
        _selectedFilterSeason.value = if (season == "All Seasons") null else season
    }

    companion object {
        private val MONTHS = listOf(
            "january", "february", "march", "april", "may", "june",
            "july", "august", "september", "october", "november", "december"
        )
        private val DRY_SEASON_MONTHS = setOf(11, 12, 1, 2, 3, 4)
        private val MONSOON_MONTHS = 5..10

        /**
         * Matches a festival against a season chip using its date ([CategoryDetails.Festivals.seasonOrDate]),
         * e.g. "April 13–16 (Solar New Year)" or "November (Full Moon of Kadeuk lunar month)".
         */
        internal fun matchesSeason(item: CulturalItem, season: String): Boolean {
            val date = ((item.details as? CategoryDetails.Festivals)?.seasonOrDate ?: return false).lowercase()
            val months = MONTHS.indices.filter { Regex("""\b${MONTHS[it]}\b""").containsMatchIn(date) }.map { it + 1 }
            return when {
                season.startsWith("Dry", ignoreCase = true) -> months.any { it in DRY_SEASON_MONTHS }
                season.startsWith("Monsoon", ignoreCase = true) -> months.any { it in MONSOON_MONTHS }
                season.startsWith("Lunar", ignoreCase = true) -> "lunar" in date || "moon" in date
                else -> date.contains(season.lowercase())
            }
        }
    }
}
