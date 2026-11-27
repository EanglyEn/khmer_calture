package com.eangly.khmer_calture.data.repository

import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import com.eangly.khmer_calture.data.model.ColorTheme
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.TestScope
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder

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
    fun unknownSavedValue_fallsBackToDefault() {
        assertEquals(ColorTheme.KHMER_GOLD, ColorTheme.fromStored("RAINBOW"))
        assertEquals(ColorTheme.KHMER_GOLD, ColorTheme.fromStored(null))
        assertEquals(ColorTheme.MEKONG_BLUE, ColorTheme.fromStored("MEKONG_BLUE"))
    }
}
