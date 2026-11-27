package com.eangly.khmer_calture.testing

import com.eangly.khmer_calture.data.repository.CurrentDate
import com.eangly.khmer_calture.data.repository.FavoritesRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

/** In-memory favourites, standing in for the DataStore-backed singleton. */
class FakeFavoritesRepository(initial: Set<String> = emptySet()) : FavoritesRepository {
    private val ids = MutableStateFlow(initial)
    override val favoriteIds: StateFlow<Set<String>> = ids

    override suspend fun toggleFavorite(itemId: String) {
        ids.value = if (itemId in ids.value) ids.value - itemId else ids.value + itemId
    }
}

/** A fixed "today", so date-dependent results are predictable. */
class FixedCurrentDate(private val month: Int, private val dayOfYear: Int = 1) : CurrentDate {
    override fun month(): Int = month
    override fun dayOfYear(): Int = dayOfYear
}
