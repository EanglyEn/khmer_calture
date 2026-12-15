package com.eangly.khmer_calture.ui.explorer

import com.eangly.khmer_calture.data.model.CultureCategory
import com.eangly.khmer_calture.data.repository.KhmerCultureSampleData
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
class CultureExplorerViewModelTest {

    private val testDispatcher = StandardTestDispatcher()
    private lateinit var repository: OfflineKhmerCultureRepository
    private lateinit var viewModel: CultureExplorerViewModel

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
        repository = OfflineKhmerCultureRepository(KhmerCultureSampleData.items)
        viewModel = CultureExplorerViewModel(repository, initialCategory = null, initialQuery = "")
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun initialState_loadsCategoriesAndFilteredItems() = runTest {
        testDispatcher.scheduler.advanceUntilIdle()
        val state = viewModel.uiState.value

        assertFalse(state.isLoading)
        assertEquals(CultureCategory.entries.size, state.categories.size)
        assertTrue(state.filteredItems.isNotEmpty())
        assertFalse(state.hasActiveFilters)
    }

    @Test
    fun initialArguments_fromNavigation_areApplied() = runTest {
        val opened = CultureExplorerViewModel(repository, initialCategory = CultureCategory.CUISINE, initialQuery = "fish")
        testDispatcher.scheduler.advanceUntilIdle()

        val state = opened.uiState.value
        assertEquals(CultureCategory.CUISINE, state.selectedCategory)
        assertEquals("fish", state.searchQuery)
        assertTrue(state.filteredItems.any { it.id == "fish_amok" })
        assertTrue(state.filteredItems.all { it.category == CultureCategory.CUISINE })
    }

    @Test
    fun setSearchQuery_filtersItemsByTitleOrKhmerTitle() = runTest {
        testDispatcher.scheduler.advanceUntilIdle()

        viewModel.setSearchQuery("Angkor Wat")
        testDispatcher.scheduler.advanceUntilIdle()

        val state = viewModel.uiState.value
        assertEquals("Angkor Wat", state.searchQuery)
        assertTrue(state.filteredItems.any { it.id == "angkor_wat" })

        viewModel.setSearchQuery("អាម៉ុកត្រី")
        testDispatcher.scheduler.advanceUntilIdle()
        val khmerState = viewModel.uiState.value
        assertTrue(khmerState.filteredItems.any { it.id == "fish_amok" })
    }

    @Test
    fun selectCategory_filtersItemsToSpecificCategory() = runTest {
        testDispatcher.scheduler.advanceUntilIdle()

        viewModel.selectCategory(CultureCategory.DANCE)
        testDispatcher.scheduler.advanceUntilIdle()

        val state = viewModel.uiState.value
        assertEquals(CultureCategory.DANCE, state.selectedCategory)
        assertTrue(state.filteredItems.all { it.category == CultureCategory.DANCE })

        // Toggle category off
        viewModel.selectCategory(CultureCategory.DANCE)
        testDispatcher.scheduler.advanceUntilIdle()
        val resetState = viewModel.uiState.value
        assertNull(resetState.selectedCategory)
    }

    @Test
    fun selectEraFilter_filtersItemsByEra() = runTest {
        testDispatcher.scheduler.advanceUntilIdle()

        viewModel.selectEraFilter("Angkorian Era")
        testDispatcher.scheduler.advanceUntilIdle()

        val state = viewModel.uiState.value
        assertEquals("Angkorian Era", state.selectedEraFilter)
        val ids = state.filteredItems.map { it.id }
        // Angkorian temples whose era text doesn't literally say "Angkorian" are included...
        assertTrue("angkor_wat" in ids)
        assertTrue("bayon_temple" in ids)
        // ...and purely Pre-Angkorian items are not (a substring match on "Angkorian Era" used to include them).
        assertFalse("sbek_thom" in ids)
        assertFalse("sambor_prei_kuk" in ids)
    }

    @Test
    fun selectEraFilter_everyEraChipHasResults() = runTest {
        testDispatcher.scheduler.advanceUntilIdle()

        viewModel.uiState.value.availableEras.filter { it != "All Eras" }.forEach { era ->
            viewModel.selectEraFilter(era)
            testDispatcher.scheduler.advanceUntilIdle()
            assertTrue("No items for $era", viewModel.uiState.value.filteredItems.isNotEmpty())
            viewModel.selectEraFilter(null)
            testDispatcher.scheduler.advanceUntilIdle()
        }
    }

    @Test
    fun showCategory_keepsCategorySelectedWhenRepeated() = runTest {
        testDispatcher.scheduler.advanceUntilIdle()

        viewModel.showCategory(CultureCategory.CUISINE)
        viewModel.showCategory(CultureCategory.CUISINE)
        testDispatcher.scheduler.advanceUntilIdle()

        val state = viewModel.uiState.value
        assertEquals(CultureCategory.CUISINE, state.selectedCategory)
        assertTrue(state.filteredItems.all { it.category == CultureCategory.CUISINE })
    }

    @Test
    fun clearFilters_resetsSearchQueryCategoryAndEra() = runTest {
        testDispatcher.scheduler.advanceUntilIdle()

        viewModel.setSearchQuery("Angkor")
        viewModel.selectCategory(CultureCategory.ARCHITECTURE)
        viewModel.selectEraFilter("Angkorian Era")
        testDispatcher.scheduler.advanceUntilIdle()

        viewModel.clearFilters()
        testDispatcher.scheduler.advanceUntilIdle()

        val state = viewModel.uiState.value
        assertEquals("", state.searchQuery)
        assertNull(state.selectedCategory)
        assertNull(state.selectedEraFilter)
        assertTrue(state.filteredItems.size >= 30)
    }
}
