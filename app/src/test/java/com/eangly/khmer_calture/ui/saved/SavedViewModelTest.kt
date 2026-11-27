package com.eangly.khmer_calture.ui.saved

import com.eangly.khmer_calture.data.repository.OfflineKhmerCultureRepository
import com.eangly.khmer_calture.testing.FakeFavoritesRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class SavedViewModelTest {

    private val testDispatcher = StandardTestDispatcher()

    @Before
    fun setUp() = Dispatchers.setMain(testDispatcher)

    @After
    fun tearDown() = Dispatchers.resetMain()

    @Test
    fun showsOnlySavedItems_sortedByTitle() = runTest {
        val favorites = FakeFavoritesRepository(initial = setOf("fish_amok", "angkor_wat"))
        val viewModel = SavedViewModel(OfflineKhmerCultureRepository(), favorites)
        testDispatcher.scheduler.advanceUntilIdle()

        assertEquals(listOf("angkor_wat", "fish_amok"), viewModel.uiState.value.items.map { it.id })
    }

    @Test
    fun remove_takesItemOffTheList() = runTest {
        val favorites = FakeFavoritesRepository(initial = setOf("angkor_wat"))
        val viewModel = SavedViewModel(OfflineKhmerCultureRepository(), favorites)
        testDispatcher.scheduler.advanceUntilIdle()

        viewModel.remove("angkor_wat")
        testDispatcher.scheduler.advanceUntilIdle()

        assertTrue(viewModel.uiState.value.items.isEmpty())
    }
}
