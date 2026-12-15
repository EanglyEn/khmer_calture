package com.eangly.khmer_calture.ui.festivals

import com.eangly.khmer_calture.data.repository.KhmerCultureSampleData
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
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class FestivalsViewModelTest {

    private val testDispatcher = StandardTestDispatcher()
    private lateinit var repository: OfflineKhmerCultureRepository
    private lateinit var viewModel: FestivalsViewModel

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
        repository = OfflineKhmerCultureRepository(KhmerCultureSampleData.items)
        // Pretend it is March, so April's Khmer New Year is the next festival.
        viewModel = FestivalsViewModel(repository, FixedCurrentDate(month = 3))
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun initialState_loadsFestivals() = runTest {
        testDispatcher.scheduler.advanceUntilIdle()

        val state = viewModel.uiState.value
        assertFalse(state.isLoading)
        assertTrue(state.festivals.isNotEmpty())
        assertNull(state.selectedFilterSeason)
    }

    @Test
    fun festivals_areSortedSoonestFirst() = runTest {
        testDispatcher.scheduler.advanceUntilIdle()

        val state = viewModel.uiState.value
        assertEquals("khmer_new_year", state.nextFestival?.id)
        // March: April New Year, May Ploughing, Sep/Oct Pchum Ben, November Water Festival.
        assertEquals(
            listOf("khmer_new_year", "royal_ploughing_ceremony", "pchum_ben", "water_festival"),
            state.festivals.map { it.id },
        )
    }

    @Test
    fun setFilterSeason_filtersFestivals() = runTest {
        testDispatcher.scheduler.advanceUntilIdle()

        viewModel.setFilterSeason("Dry Season (Nov-Apr)")
        testDispatcher.scheduler.advanceUntilIdle()

        val state = viewModel.uiState.value
        assertEquals("Dry Season (Nov-Apr)", state.selectedFilterSeason)
        assertEquals(setOf("khmer_new_year", "water_festival"), state.festivals.map { it.id }.toSet())
    }

    @Test
    fun setFilterSeason_monsoonAndLunarMatchFestivalDates() = runTest {
        testDispatcher.scheduler.advanceUntilIdle()

        viewModel.setFilterSeason("Monsoon (May-Oct)")
        testDispatcher.scheduler.advanceUntilIdle()
        assertEquals(
            setOf("pchum_ben", "royal_ploughing_ceremony"),
            viewModel.uiState.value.festivals.map { it.id }.toSet()
        )

        viewModel.setFilterSeason("Lunar Calendar")
        testDispatcher.scheduler.advanceUntilIdle()
        assertEquals(
            setOf("pchum_ben", "water_festival", "royal_ploughing_ceremony"),
            viewModel.uiState.value.festivals.map { it.id }.toSet()
        )
    }
}
