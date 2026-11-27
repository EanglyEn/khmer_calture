package com.eangly.khmer_calture.ui.detail

import com.eangly.khmer_calture.data.repository.OfflineKhmerCultureRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class CulturalDetailViewModelTest {

    private val testDispatcher = StandardTestDispatcher()
    private lateinit var repository: OfflineKhmerCultureRepository
    private lateinit var viewModel: CulturalDetailViewModel

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
        repository = OfflineKhmerCultureRepository()
        viewModel = CulturalDetailViewModel(repository)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun loadItem_validId_loadsCulturalItem() = runTest {
        viewModel.loadItem("angkor_wat")
        testDispatcher.scheduler.advanceUntilIdle()

        val state = viewModel.uiState.value
        assertFalse(state.isLoading)
        assertNull(state.error)
        assertEquals("angkor_wat", state.itemId)
        assertNotNull(state.culturalItem)
        assertEquals("Angkor Wat", state.culturalItem?.title)
    }

    @Test
    fun loadItem_invalidId_setsError() = runTest {
        viewModel.loadItem("invalid_id_999")
        testDispatcher.scheduler.advanceUntilIdle()

        val state = viewModel.uiState.value
        assertFalse(state.isLoading)
        assertNull(state.culturalItem)
        assertNotNull(state.error)
        assertTrue(state.error?.contains("Item not found") == true)
    }

    @Test
    fun setItemDirectly_updatesStateWithItem() = runTest {
        val sampleItem = repository.getItemById("apsara_dance")
        assertNotNull(sampleItem)

        viewModel.setItemDirectly(sampleItem)
        val state = viewModel.uiState.value
        assertEquals("apsara_dance", state.itemId)
        assertEquals(sampleItem, state.culturalItem)
    }

    @Test
    fun toggleFavorite_togglesFavoriteStateForCurrentItem() = runTest {
        val sampleItem = repository.getItemById("angkor_wat")
        viewModel.setItemDirectly(sampleItem)

        assertFalse(viewModel.uiState.value.isFavorite)

        viewModel.toggleFavorite()
        assertTrue(viewModel.uiState.value.isFavorite)

        viewModel.toggleFavorite()
        assertFalse(viewModel.uiState.value.isFavorite)
    }
}
