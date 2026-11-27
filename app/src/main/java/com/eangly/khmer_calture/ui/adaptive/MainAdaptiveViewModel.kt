package com.eangly.khmer_calture.ui.adaptive

import androidx.lifecycle.ViewModel
import com.eangly.khmer_calture.data.model.CulturalItem
import com.eangly.khmer_calture.ui.navigation.KhmerCultureDestination
import com.eangly.khmer_calture.ui.navigation.TopLevelDestination
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class MainAdaptiveUiState(
    val currentDestination: KhmerCultureDestination = KhmerCultureDestination.Categories,
    val selectedItemForDetail: CulturalItem? = null,
    val isDetailPaneVisible: Boolean = false,
    val isExpandedWidth: Boolean = false,
    /** Where the user came from when they opened the current Detail screen; Back returns here. */
    val detailOrigin: KhmerCultureDestination = KhmerCultureDestination.Explorer()
) {
    /** The tab to highlight. A Detail screen belongs to the tab it was opened from. */
    val currentTopLevel: TopLevelDestination
        get() = TopLevelDestination.fromDestination(
            if (currentDestination is KhmerCultureDestination.Detail) detailOrigin else currentDestination
        )
}

class MainAdaptiveViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(MainAdaptiveUiState())
    val uiState: StateFlow<MainAdaptiveUiState> = _uiState.asStateFlow()

    fun navigateTo(destination: KhmerCultureDestination) {
        _uiState.update {
            val origin = if (
                destination is KhmerCultureDestination.Detail &&
                it.currentDestination !is KhmerCultureDestination.Detail
            ) it.currentDestination else it.detailOrigin
            it.copy(
                currentDestination = destination,
                isDetailPaneVisible = if (destination is KhmerCultureDestination.Detail) true else it.isExpandedWidth,
                detailOrigin = origin
            )
        }
    }

    /** Leaves the Detail screen and returns to where it was opened from. Returns false if not on Detail. */
    fun navigateBack(): Boolean {
        val state = _uiState.value
        if (state.currentDestination !is KhmerCultureDestination.Detail) return false
        navigateTo(state.detailOrigin)
        return true
    }

    fun selectItemForDetail(item: CulturalItem?) {
        _uiState.update {
            it.copy(
                selectedItemForDetail = item,
                isDetailPaneVisible = item != null
            )
        }
    }

    fun closeDetailPane() {
        _uiState.update {
            it.copy(
                isDetailPaneVisible = false,
                selectedItemForDetail = null
            )
        }
    }

    fun updateScreenSize(isExpanded: Boolean) {
        _uiState.update {
            it.copy(isExpandedWidth = isExpanded)
        }
    }
}
