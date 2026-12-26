package com.eangly.khmer_calture.ui.app

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.eangly.khmer_calture.data.repository.SettingsRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class AppThemeViewModel @Inject constructor(
    settingsRepository: SettingsRepository,
) : ViewModel() {
    val look: StateFlow<AppLook?> = combine(
        settingsRepository.colorTheme,
        settingsRepository.appStyle,
        settingsRepository.themeMode,
        settingsRepository.textSize,
        ::AppLook,
    ).stateIn(viewModelScope, SharingStarted.Eagerly, null)
}
