package com.eangly.khmer_calture.ui.adaptive

import com.eangly.khmer_calture.data.repository.OfflineKhmerCultureRepository
import com.eangly.khmer_calture.ui.navigation.KhmerCultureDestination
import com.eangly.khmer_calture.ui.navigation.TopLevelDestination
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class MainAdaptiveViewModelTest {

    private lateinit var viewModel: MainAdaptiveViewModel
    private lateinit var repository: OfflineKhmerCultureRepository

    @Before
    fun setUp() {
        viewModel = MainAdaptiveViewModel()
        repository = OfflineKhmerCultureRepository()
    }

    @Test
    fun initialState_defaultsToCategoriesScreen() {
        val state = viewModel.uiState.value
        assertEquals(KhmerCultureDestination.Categories, state.currentDestination)
        assertFalse(state.isDetailPaneVisible)
        assertFalse(state.isExpandedWidth)
        assertNull(state.selectedItemForDetail)
    }

    @Test
    fun navigateTo_updatesCurrentDestination() {
        viewModel.navigateTo(KhmerCultureDestination.Explorer())
        assertEquals(KhmerCultureDestination.Explorer(), viewModel.uiState.value.currentDestination)

        viewModel.navigateTo(KhmerCultureDestination.Festivals)
        assertEquals(KhmerCultureDestination.Festivals, viewModel.uiState.value.currentDestination)
    }

    @Test
    fun selectItemForDetail_updatesSelectedItemAndDetailPaneVisibility() = runTest {
        val item = repository.getAllItems().first().first()
        viewModel.selectItemForDetail(item)

        val state = viewModel.uiState.value
        assertEquals(item, state.selectedItemForDetail)
        assertTrue(state.isDetailPaneVisible)
    }

    @Test
    fun closeDetailPane_resetsDetailState() = runTest {
        val item = repository.getAllItems().first().first()
        viewModel.selectItemForDetail(item)
        assertTrue(viewModel.uiState.value.isDetailPaneVisible)

        viewModel.closeDetailPane()
        assertFalse(viewModel.uiState.value.isDetailPaneVisible)
        assertNull(viewModel.uiState.value.selectedItemForDetail)
    }

    @Test
    fun navigateBack_fromDetailOpenedInFestivals_returnsToFestivals() {
        viewModel.navigateTo(KhmerCultureDestination.Festivals)
        viewModel.navigateTo(KhmerCultureDestination.Detail("pchum_ben"))

        assertEquals(TopLevelDestination.FESTIVALS, viewModel.uiState.value.currentTopLevel)

        assertTrue(viewModel.navigateBack())
        assertEquals(KhmerCultureDestination.Festivals, viewModel.uiState.value.currentDestination)
    }

    @Test
    fun navigateBack_fromDetailOpenedInExplorer_returnsToExplorer() {
        viewModel.navigateTo(KhmerCultureDestination.Explorer(categoryKey = "DANCE"))
        viewModel.navigateTo(KhmerCultureDestination.Detail("apsara_dance"))

        assertEquals(TopLevelDestination.EXPLORER, viewModel.uiState.value.currentTopLevel)

        assertTrue(viewModel.navigateBack())
        assertEquals(
            KhmerCultureDestination.Explorer(categoryKey = "DANCE"),
            viewModel.uiState.value.currentDestination
        )
    }

    @Test
    fun navigateBack_whenNotOnDetail_doesNothing() {
        viewModel.navigateTo(KhmerCultureDestination.Festivals)
        assertFalse(viewModel.navigateBack())
        assertEquals(KhmerCultureDestination.Festivals, viewModel.uiState.value.currentDestination)
    }

    @Test
    fun updateScreenSize_updatesExpandedWidth() {
        viewModel.updateScreenSize(true)
        assertTrue(viewModel.uiState.value.isExpandedWidth)

        viewModel.updateScreenSize(false)
        assertFalse(viewModel.uiState.value.isExpandedWidth)
    }
}
