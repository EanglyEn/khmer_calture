package com.eangly.khmer_calture.ui.festivals

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.eangly.khmer_calture.data.model.CulturalItem
import com.eangly.khmer_calture.data.model.CultureCategory
import com.eangly.khmer_calture.data.model.FestivalCalendar
import com.eangly.khmer_calture.data.repository.CurrentDate
import com.eangly.khmer_calture.data.repository.KhmerCultureRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class FestivalsViewModel @Inject constructor(
    repository: KhmerCultureRepository,
    currentDate: CurrentDate,
) : ViewModel() {

    private val selectedFilterSeason = MutableStateFlow<String?>(null)

    val uiState: StateFlow<FestivalsUiState> = combine(
        repository.getItemsByCategory(CultureCategory.FESTIVALS),
        selectedFilterSeason,
    ) { festivals, season ->
        val month = currentDate.month()
        val filtered = if (season == null) festivals else festivals.filter { matchesSeason(it, season) }
        FestivalsUiState(
            festivals = FestivalCalendar.sortByUpcoming(filtered, month),
            nextFestival = FestivalCalendar.nextFestival(festivals, month),
            selectedFilterSeason = season,
            isLoading = false,
        )
    }.stateIn(viewModelScope, SharingStarted.Eagerly, FestivalsUiState(isLoading = true))

    fun setFilterSeason(season: String?) {
        selectedFilterSeason.value = if (season == FestivalsUiState.ALL_SEASONS) null else season
    }

    companion object {
        private val DRY_SEASON_MONTHS = setOf(11, 12, 1, 2, 3, 4)
        private val MONSOON_MONTHS = 5..10

        /** Matches a festival against a season chip using the months in its date. */
        internal fun matchesSeason(item: CulturalItem, season: String): Boolean {
            val months = FestivalCalendar.months(item)
            return when {
                season.startsWith("Dry", ignoreCase = true) -> months.any { it in DRY_SEASON_MONTHS }
                season.startsWith("Monsoon", ignoreCase = true) -> months.any { it in MONSOON_MONTHS }
                season.startsWith("Lunar", ignoreCase = true) -> FestivalCalendar.isLunar(item)
                else -> true
            }
        }
    }
}
