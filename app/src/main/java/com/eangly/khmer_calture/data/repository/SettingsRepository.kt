package com.eangly.khmer_calture.data.repository

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.stringPreferencesKey
import com.eangly.khmer_calture.data.model.ColorTheme
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import java.io.IOException
import javax.inject.Inject
import javax.inject.Singleton

/** App preferences the user changes in Settings. (Language is stored by Android itself.) */
interface SettingsRepository {
    val colorTheme: Flow<ColorTheme>

    suspend fun setColorTheme(theme: ColorTheme)
}

/** Saves settings in the same Preferences DataStore as the wishlist. */
@Singleton
class DataStoreSettingsRepository @Inject constructor(
    private val dataStore: DataStore<Preferences>,
) : SettingsRepository {

    override val colorTheme: Flow<ColorTheme> = dataStore.data
        .catch { error -> if (error is IOException) emit(emptyPreferences()) else throw error }
        .map { prefs -> ColorTheme.fromStored(prefs[COLOR_THEME]) }

    override suspend fun setColorTheme(theme: ColorTheme) {
        dataStore.edit { prefs -> prefs[COLOR_THEME] = theme.name }
    }

    private companion object {
        val COLOR_THEME = stringPreferencesKey("color_theme")
    }
}
