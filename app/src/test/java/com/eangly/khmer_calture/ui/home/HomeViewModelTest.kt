package com.eangly.khmer_calture.ui.home

import com.eangly.khmer_calture.data.model.CultureCategory
import com.eangly.khmer_calture.data.repository.OfflineKhmerCultureRepository
import com.eangly.khmer_calture.testing.FixedCurrentDate
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class HomeViewModelTest {

    private val testDispatcher = StandardTestDispatcher()

    @Before
    fun setUp() = Dispatchers.setMain(testDispatcher)

    @After
    fun tearDown() = Dispatchers.resetMain()

    @Test
    fun loadsFeaturedItemsAndEveryCategoryWithCounts() = runTest {
        val viewModel = HomeViewModel(OfflineKhmerCultureRepository(), FixedCurrentDate(month = 1))
        testDispatcher.scheduler.advanceUntilIdle()

        val state = viewModel.uiState.value
        assertFalse(state.isLoading)
        assertEquals("angkor_wat", state.hero?.id)
        assertTrue(state.featured.isNotEmpty())
        assertTrue(state.featured.all { it.isFeatured })
        assertEquals(CultureCategory.entries.size, state.categories.size)
        assertEquals(state.totalItems, state.categories.sumOf { it.itemCount })
        // Every category tile has a photo from its own category.
        state.categories.forEach { summary ->
            assertEquals(summary.category, summary.cover?.category)
        }
    }

    @Test
    fun nextFestival_followsTodaysMonth() = runTest {
        val inOctober = HomeViewModel(OfflineKhmerCultureRepository(), FixedCurrentDate(month = 10))
        val inDecember = HomeViewModel(OfflineKhmerCultureRepository(), FixedCurrentDate(month = 12))
        testDispatcher.scheduler.advanceUntilIdle()

        assertEquals("pchum_ben", inOctober.uiState.value.nextFestival?.id)
        // Nothing left in December, so it wraps around to April's New Year.
        assertEquals("khmer_new_year", inDecember.uiState.value.nextFestival?.id)
    }

    @Test
    fun factOfTheDay_isAFactFromItsItem() = runTest {
        val viewModel = HomeViewModel(OfflineKhmerCultureRepository(), FixedCurrentDate(month = 5, dayOfYear = 123))
        testDispatcher.scheduler.advanceUntilIdle()

        val fact = checkNotNull(viewModel.uiState.value.factOfTheDay)
        assertTrue(fact.fact in fact.item.funFacts)
    }
}
