package com.eangly.khmer_calture.ui.detail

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
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class CulturalDetailViewModelTest {

    private val testDispatcher = StandardTestDispatcher()
    private val repository = OfflineKhmerCultureRepository()
    private lateinit var favorites: FakeFavoritesRepository

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
        favorites = FakeFavoritesRepository()
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    private fun viewModelFor(itemId: String) = CulturalDetailViewModel(itemId, repository, favorites)

    @Test
    fun validId_loadsItemAndRelatedItemsFromSameCategory() = runTest {
        val viewModel = viewModelFor("angkor_wat")
        testDispatcher.scheduler.advanceUntilIdle()

        val state = viewModel.uiState.value
        assertFalse(state.isLoading)
        assertFalse(state.notFound)
        assertEquals("Angkor Wat", state.item?.title)
        assertTrue(state.related.isNotEmpty())
        assertTrue(state.related.all { it.category == state.item?.category })
        assertTrue(state.related.none { it.id == "angkor_wat" })
    }

    @Test
    fun unknownId_reportsNotFound() = runTest {
        val viewModel = viewModelFor("invalid_id_999")
        testDispatcher.scheduler.advanceUntilIdle()

        val state = viewModel.uiState.value
        assertFalse(state.isLoading)
        assertTrue(state.notFound)
        assertNull(state.item)
    }

    @Test
    fun toggleFavorite_savesAndUnsavesThroughRepository() = runTest {
        val viewModel = viewModelFor("angkor_wat")
        testDispatcher.scheduler.advanceUntilIdle()
        assertFalse(viewModel.uiState.value.isFavorite)

        viewModel.toggleFavorite()
        testDispatcher.scheduler.advanceUntilIdle()
        assertTrue(viewModel.uiState.value.isFavorite)
        assertTrue("angkor_wat" in favorites.favoriteIds.value)

        viewModel.toggleFavorite()
        testDispatcher.scheduler.advanceUntilIdle()
        assertFalse(viewModel.uiState.value.isFavorite)
    }

    @Test
    fun favoriteSavedElsewhere_showsAsFavorite() = runTest {
        favorites = FakeFavoritesRepository(initial = setOf("fish_amok"))
        val viewModel = viewModelFor("fish_amok")
        testDispatcher.scheduler.advanceUntilIdle()

        assertTrue(viewModel.uiState.value.isFavorite)
    }
}
