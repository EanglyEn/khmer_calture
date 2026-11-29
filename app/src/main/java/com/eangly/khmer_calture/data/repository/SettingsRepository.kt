package com.eangly.khmer_calture.data.repository

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.stringPreferencesKey
import com.eangly.khmer_calture.data.model.AppStyle
import com.eangly.khmer_calture.data.model.ColorTheme
import com.eangly.khmer_calture.data.model.TextSize
import com.eangly.khmer_calture.data.model.ThemeMode
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import java.io.IOException
import javax.inject.Inject
import javax.inject.Singleton

/** App preferences the user changes in Settings. (Language is stored by Android itself.) */
interface SettingsRepository {
    val colorTheme: Flow<ColorTheme>
    val appStyle: Flow<AppStyle>
    val festivalReminders: Flow<Boolean>
    val themeMode: Flow<ThemeMode>
    val textSize: Flow<TextSize>

    suspend fun setColorTheme(theme: ColorTheme)
    suspend fun setAppStyle(style: AppStyle)
    suspend fun setFestivalReminders(enabled: Boolean)
    suspend fun setThemeMode(mode: ThemeMode)
    suspend fun setTextSize(size: TextSize)
}

/** Saves settings in the same Preferences DataStore as the wishlist. */
@Singleton
class DataStoreSettingsRepository @Inject constructor(
    private val dataStore: DataStore<Preferences>,
) : SettingsRepository {

    private val prefs: Flow<Preferences> = dataStore.data
        .catch { error -> if (error is IOException) emit(emptyPreferences()) else throw error }

    override val colorTheme: Flow<ColorTheme> = prefs.map { ColorTheme.fromStored(it[COLOR_THEME]) }

    override val appStyle: Flow<AppStyle> = prefs.map { AppStyle.fromStored(it[APP_STYLE]) }

    /** Off until the user turns reminders on in Settings. */
    override val festivalReminders: Flow<Boolean> = prefs.map { it[FESTIVAL_REMINDERS] ?: false }

    override val themeMode: Flow<ThemeMode> = prefs.map { ThemeMode.fromStored(it[THEME_MODE]) }

    override val textSize: Flow<TextSize> = prefs.map { TextSize.fromStored(it[TEXT_SIZE]) }

    override suspend fun setThemeMode(mode: ThemeMode) {
        dataStore.edit { prefs -> prefs[THEME_MODE] = mode.name }
    }

    override suspend fun setTextSize(size: TextSize) {
        dataStore.edit { prefs -> prefs[TEXT_SIZE] = size.name }
    }

    override suspend fun setColorTheme(theme: ColorTheme) {
        dataStore.edit { prefs -> prefs[COLOR_THEME] = theme.name }
    }

    override suspend fun setFestivalReminders(enabled: Boolean) {
        dataStore.edit { prefs -> prefs[FESTIVAL_REMINDERS] = enabled }
    }

    override suspend fun setAppStyle(style: AppStyle) {
        dataStore.edit { prefs -> prefs[APP_STYLE] = style.name }
    }

    private companion object {
        val COLOR_THEME = stringPreferencesKey("color_theme")
        val APP_STYLE = stringPreferencesKey("app_style")
        val FESTIVAL_REMINDERS = booleanPreferencesKey("festival_reminders")
        val THEME_MODE = stringPreferencesKey("theme_mode")
        val TEXT_SIZE = stringPreferencesKey("text_size")
    }
}
