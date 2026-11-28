package com.eangly.khmer_calture.ui.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.eangly.khmer_calture.data.model.AppStyle
import com.eangly.khmer_calture.data.model.ColorTheme
import com.eangly.khmer_calture.data.repository.SettingsRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SettingsViewModel @Inject constructor(
    private val settingsRepository: SettingsRepository,
) : ViewModel() {

    val colorTheme: StateFlow<ColorTheme> = settingsRepository.colorTheme
        .stateIn(viewModelScope, SharingStarted.Eagerly, ColorTheme.Default)

    val appStyle: StateFlow<AppStyle> = settingsRepository.appStyle
        .stateIn(viewModelScope, SharingStarted.Eagerly, AppStyle.Default)

    fun setColorTheme(theme: ColorTheme) {
        viewModelScope.launch { settingsRepository.setColorTheme(theme) }
    }

    fun setAppStyle(style: AppStyle) {
        viewModelScope.launch { settingsRepository.setAppStyle(style) }
    }
}
