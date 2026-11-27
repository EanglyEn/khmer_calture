package com.eangly.khmer_calture.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.eangly.khmer_calture.data.model.ColorTheme
import com.eangly.khmer_calture.data.repository.SettingsRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

/** The colour theme for the whole app; null until the saved choice has been read. */
@HiltViewModel
class AppThemeViewModel @Inject constructor(
    settingsRepository: SettingsRepository,
) : ViewModel() {

    val colorTheme: StateFlow<ColorTheme?> = settingsRepository.colorTheme
        .stateIn(viewModelScope, SharingStarted.Eagerly, null)
}
