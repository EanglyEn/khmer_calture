package com.eangly.khmer_calture.ui.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.eangly.khmer_calture.data.model.AppStyle
import com.eangly.khmer_calture.data.model.ColorTheme
import com.eangly.khmer_calture.data.model.TextSize
import com.eangly.khmer_calture.data.model.ThemeMode
import com.eangly.khmer_calture.data.repository.SettingsRepository
import com.eangly.khmer_calture.reminders.FestivalReminders
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SettingsViewModel @Inject constructor(
    private val settingsRepository: SettingsRepository,
    private val festivalReminders: FestivalReminders,
) : ViewModel() {

    val colorTheme: StateFlow<ColorTheme> = settingsRepository.colorTheme
        .stateIn(viewModelScope, SharingStarted.Eagerly, ColorTheme.Default)

    val appStyle: StateFlow<AppStyle> = settingsRepository.appStyle
        .stateIn(viewModelScope, SharingStarted.Eagerly, AppStyle.Default)

    val festivalRemindersOn: StateFlow<Boolean> = settingsRepository.festivalReminders
        .stateIn(viewModelScope, SharingStarted.Eagerly, false)

    val themeMode: StateFlow<ThemeMode> = settingsRepository.themeMode
        .stateIn(viewModelScope, SharingStarted.Eagerly, ThemeMode.Default)

    val textSize: StateFlow<TextSize> = settingsRepository.textSize
        .stateIn(viewModelScope, SharingStarted.Eagerly, TextSize.Default)

    fun setColorTheme(theme: ColorTheme) {
        viewModelScope.launch { settingsRepository.setColorTheme(theme) }
    }

    fun setThemeMode(mode: ThemeMode) {
        viewModelScope.launch { settingsRepository.setThemeMode(mode) }
    }

    fun setTextSize(size: TextSize) {
        viewModelScope.launch { settingsRepository.setTextSize(size) }
    }

    fun setAppStyle(style: AppStyle) {
        viewModelScope.launch { settingsRepository.setAppStyle(style) }
    }

    /**
     * Saves the choice and schedules or cancels the reminders. The screen asks for notification
     * permission (Android 13+) before turning them on.
     */
    fun setFestivalReminders(enabled: Boolean) {
        viewModelScope.launch {
            settingsRepository.setFestivalReminders(enabled)
            if (enabled) festivalReminders.scheduleAll() else festivalReminders.cancelAll()
        }
    }
}
