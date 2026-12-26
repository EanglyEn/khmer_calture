package com.eangly.khmer_calture.data.repository

import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import com.eangly.khmer_calture.data.model.AppStyle
import com.eangly.khmer_calture.data.model.ColorTheme
import com.eangly.khmer_calture.data.model.TextSize
import com.eangly.khmer_calture.data.model.ThemeMode
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.TestScope
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder

@OptIn(ExperimentalCoroutinesApi::class)
class SettingsRepositoryTest {

    @get:Rule
    val folder = TemporaryFolder()

    @Test
    fun colorTheme_defaultsToKhmerGold_andIsSavedToDisk() = runTest {
        val scope = TestScope(UnconfinedTestDispatcher(testScheduler))
        val dataStore = PreferenceDataStoreFactory.create(
            scope = scope.backgroundScope,
            produceFile = { folder.newFile("settings.preferences_pb").also { it.delete() } },
        )
        val repository = DataStoreSettingsRepository(dataStore)

        assertEquals(ColorTheme.KHMER_GOLD, repository.colorTheme.first())

        repository.setColorTheme(ColorTheme.SILK_RED)
        assertEquals(ColorTheme.SILK_RED, repository.colorTheme.first())
    }

    @Test
    fun appStyle_defaultsToAngkorClassic_andIsSavedSeparatelyFromColor() = runTest {
        val scope = TestScope(UnconfinedTestDispatcher(testScheduler))
        val dataStore = PreferenceDataStoreFactory.create(
            scope = scope.backgroundScope,
            produceFile = { folder.newFile("style.preferences_pb").also { it.delete() } },
        )
        val repository = DataStoreSettingsRepository(dataStore)

        assertEquals(AppStyle.ANGKOR_CLASSIC, repository.appStyle.first())

        repository.setColorTheme(ColorTheme.MEKONG_BLUE)
        repository.setAppStyle(AppStyle.TEMPLE_STONE)
        assertEquals(AppStyle.TEMPLE_STONE, repository.appStyle.first())
        assertEquals(ColorTheme.MEKONG_BLUE, repository.colorTheme.first())
    }

    @Test
    fun unknownSavedStyle_fallsBackToDefault() {
        assertEquals(AppStyle.ANGKOR_CLASSIC, AppStyle.fromStored("NEON"))
        assertEquals(AppStyle.ANGKOR_CLASSIC, AppStyle.fromStored(null))
        assertEquals(AppStyle.ROYAL_SILK, AppStyle.fromStored("ROYAL_SILK"))
    }

    @Test
    fun unknownSavedValue_fallsBackToDefault() {
        assertEquals(ColorTheme.KHMER_GOLD, ColorTheme.fromStored("RAINBOW"))
        assertEquals(ColorTheme.KHMER_GOLD, ColorTheme.fromStored(null))
        assertEquals(ColorTheme.MEKONG_BLUE, ColorTheme.fromStored("MEKONG_BLUE"))
    }

    @Test
    fun unknownThemeModeAndTextSize_fallBackToDefaults() {
        assertEquals(ThemeMode.SYSTEM, ThemeMode.fromStored("SEPIA"))
        assertEquals(ThemeMode.DARK, ThemeMode.fromStored("DARK"))
        assertEquals(TextSize.NORMAL, TextSize.fromStored(null))
        assertEquals(TextSize.LARGE, TextSize.fromStored("LARGE"))
    }
}
