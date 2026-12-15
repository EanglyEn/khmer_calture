package com.eangly.khmer_calture.ui.home

import com.eangly.khmer_calture.data.model.CultureCategory
import com.eangly.khmer_calture.data.repository.KhmerCultureSampleData
import com.eangly.khmer_calture.data.repository.OfflineKhmerCultureRepository
import com.eangly.khmer_calture.testing.FakeProgressRepository
import com.eangly.khmer_calture.testing.FakeRecentlyViewedRepository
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
        val viewModel = HomeViewModel(OfflineKhmerCultureRepository(KhmerCultureSampleData.items), FixedCurrentDate(month = 1), FakeRecentlyViewedRepository(), FakeProgressRepository())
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
        val inOctober = HomeViewModel(OfflineKhmerCultureRepository(KhmerCultureSampleData.items), FixedCurrentDate(month = 10), FakeRecentlyViewedRepository(), FakeProgressRepository())
        val inDecember = HomeViewModel(OfflineKhmerCultureRepository(KhmerCultureSampleData.items), FixedCurrentDate(month = 12), FakeRecentlyViewedRepository(), FakeProgressRepository())
        testDispatcher.scheduler.advanceUntilIdle()

        assertEquals("pchum_ben", inOctober.uiState.value.nextFestival?.id)
        // Nothing left in December, so it wraps around to April's New Year.
        assertEquals("khmer_new_year", inDecember.uiState.value.nextFestival?.id)
    }

    @Test
    fun factOfTheDay_isAFactFromItsItem() = runTest {
        val viewModel = HomeViewModel(OfflineKhmerCultureRepository(KhmerCultureSampleData.items), FixedCurrentDate(month = 5, dayOfYear = 123), FakeRecentlyViewedRepository(), FakeProgressRepository())
        testDispatcher.scheduler.advanceUntilIdle()

        val fact = checkNotNull(viewModel.uiState.value.factOfTheDay)
        assertTrue(fact.fact in fact.item.funFacts)
    }

    @Test
    fun recentlyViewed_showsOpenedItemsNewestFirst_andSkipsUnknownIds() = runTest {
        val recent = FakeRecentlyViewedRepository(initial = listOf("fish_amok", "removed_item", "angkor_wat"))
        val viewModel = HomeViewModel(OfflineKhmerCultureRepository(KhmerCultureSampleData.items), FixedCurrentDate(month = 1), recent, FakeProgressRepository())
        testDispatcher.scheduler.advanceUntilIdle()

        assertEquals(listOf("fish_amok", "angkor_wat"), viewModel.uiState.value.recent.map { it.id })
    }
}
