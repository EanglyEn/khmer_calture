package com.eangly.khmer_calture.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.eangly.khmer_calture.data.model.CulturalItem
import com.eangly.khmer_calture.data.model.CultureCategory
import com.eangly.khmer_calture.data.model.FestivalCalendar
import com.eangly.khmer_calture.data.repository.CurrentDate
import com.eangly.khmer_calture.data.repository.KhmerCultureRepository
import com.eangly.khmer_calture.data.repository.ProgressRepository
import com.eangly.khmer_calture.data.repository.RecentlyViewedRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

data class CategorySummary(
    val category: CultureCategory,
    val itemCount: Int,
    /** How many of this category's items the user marked as learned. */
    val learnedCount: Int = 0,
    /** Item whose photo represents the category (a featured one when available). */
    val cover: CulturalItem? = null,
)

/** One fun fact from [item]: [fact] in English, and its position so the screen can show the translation. */
data class FactOfTheDay(val item: CulturalItem, val fact: String, val index: Int)

data class HomeUiState(
    val isLoading: Boolean = true,
    /** Item whose photo fills the Home header (Angkor Wat). */
    val hero: CulturalItem? = null,
    val featured: List<CulturalItem> = emptyList(),
    val categories: List<CategorySummary> = emptyList(),
    val nextFestival: CulturalItem? = null,
    val factOfTheDay: FactOfTheDay? = null,
    val totalItems: Int = 0,
    /** Items the user opened lately, newest first (empty until they open one). */
    val recent: List<CulturalItem> = emptyList(),
)

@HiltViewModel
class HomeViewModel @Inject constructor(
    repository: KhmerCultureRepository,
    currentDate: CurrentDate,
    recentlyViewed: RecentlyViewedRepository,
    progress: ProgressRepository,
) : ViewModel() {

    val uiState: StateFlow<HomeUiState> = combine(
        repository.getAllItems(),
        recentlyViewed.recentIds,
        progress.learnedIds,
    ) { items, recentIds, learnedIds -> Triple(items, recentIds, learnedIds) }
        .map { (items, recentIds, learnedIds) ->
            val festivals = items.filter { it.category == CultureCategory.FESTIVALS }
            val withFacts = items.filter { it.funFacts.isNotEmpty() }
            val day = currentDate.dayOfYear()
            HomeUiState(
                isLoading = false,
                hero = items.firstOrNull { it.id == HERO_ITEM_ID } ?: items.firstOrNull { it.isFeatured },
                featured = items.filter { it.isFeatured },
                categories = CultureCategory.entries.map { category ->
                    val inCategory = items.filter { it.category == category }
                    CategorySummary(
                        category = category,
                        itemCount = inCategory.size,
                        learnedCount = inCategory.count { it.id in learnedIds },
                        cover = inCategory.firstOrNull { it.isFeatured } ?: inCategory.firstOrNull(),
                    )
                },
                nextFestival = FestivalCalendar.nextFestival(festivals, currentDate.month()),
                factOfTheDay = withFacts.getOrNull(day % withFacts.size.coerceAtLeast(1))?.let { item ->
                    val index = day % item.funFacts.size
                    FactOfTheDay(item, item.funFacts[index], index)
                },
                totalItems = items.size,
                recent = recentIds.mapNotNull { id -> items.firstOrNull { it.id == id } },
            )
        }
        .stateIn(viewModelScope, SharingStarted.Eagerly, HomeUiState())

    private companion object {
        const val HERO_ITEM_ID = "angkor_wat"
    }
}
