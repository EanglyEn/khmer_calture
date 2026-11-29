package com.eangly.khmer_calture.ui.settings

import com.eangly.khmer_calture.data.model.AppStyle
import com.eangly.khmer_calture.data.model.ColorTheme
import com.eangly.khmer_calture.data.model.TextSize
import com.eangly.khmer_calture.data.model.ThemeMode
import com.eangly.khmer_calture.testing.FakeFestivalReminders
import com.eangly.khmer_calture.testing.FakeSettingsRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class SettingsViewModelTest {

    private val testDispatcher = StandardTestDispatcher()

    @Before
    fun setUp() = Dispatchers.setMain(testDispatcher)

    @After
    fun tearDown() = Dispatchers.resetMain()

    @Test
    fun startsWithSavedTheme_andSavesNewChoice() = runTest {
        val repository = FakeSettingsRepository(initial = ColorTheme.MEKONG_BLUE)
        val viewModel = SettingsViewModel(repository, FakeFestivalReminders())
        testDispatcher.scheduler.advanceUntilIdle()
        assertEquals(ColorTheme.MEKONG_BLUE, viewModel.colorTheme.value)

        viewModel.setColorTheme(ColorTheme.EMERALD_GREEN)
        testDispatcher.scheduler.advanceUntilIdle()

        assertEquals(ColorTheme.EMERALD_GREEN, viewModel.colorTheme.value)
        assertEquals(ColorTheme.EMERALD_GREEN, repository.colorTheme.value)
    }

    @Test
    fun startsWithSavedStyle_andSavesNewChoice_withoutChangingColor() = runTest {
        val repository = FakeSettingsRepository(initial = ColorTheme.SILK_RED, initialStyle = AppStyle.ROYAL_SILK)
        val viewModel = SettingsViewModel(repository, FakeFestivalReminders())
        testDispatcher.scheduler.advanceUntilIdle()
        assertEquals(AppStyle.ROYAL_SILK, viewModel.appStyle.value)

        viewModel.setAppStyle(AppStyle.MODERN_MINIMAL)
        testDispatcher.scheduler.advanceUntilIdle()

        assertEquals(AppStyle.MODERN_MINIMAL, viewModel.appStyle.value)
        assertEquals(AppStyle.MODERN_MINIMAL, repository.appStyle.value)
        assertEquals(ColorTheme.SILK_RED, viewModel.colorTheme.value)
    }

    @Test
    fun festivalReminders_startOff_andTurningThemOnSchedulesAndOffCancels() = runTest {
        val repository = FakeSettingsRepository()
        val reminders = FakeFestivalReminders()
        val viewModel = SettingsViewModel(repository, reminders)
        testDispatcher.scheduler.advanceUntilIdle()
        assertEquals(false, viewModel.festivalRemindersOn.value)

        viewModel.setFestivalReminders(true)
        testDispatcher.scheduler.advanceUntilIdle()
        assertEquals(true, viewModel.festivalRemindersOn.value)
        assertEquals(true, reminders.scheduled)

        viewModel.setFestivalReminders(false)
        testDispatcher.scheduler.advanceUntilIdle()
        assertEquals(false, repository.festivalReminders.value)
        assertEquals(false, reminders.scheduled)
    }

    @Test
    fun lightDarkAndTextSize_areSaved() = runTest {
        val repository = FakeSettingsRepository()
        val viewModel = SettingsViewModel(repository, FakeFestivalReminders())
        testDispatcher.scheduler.advanceUntilIdle()
        assertEquals(ThemeMode.SYSTEM, viewModel.themeMode.value)
        assertEquals(TextSize.NORMAL, viewModel.textSize.value)

        viewModel.setThemeMode(ThemeMode.DARK)
        viewModel.setTextSize(TextSize.LARGEST)
        testDispatcher.scheduler.advanceUntilIdle()

        assertEquals(ThemeMode.DARK, repository.themeMode.value)
        assertEquals(TextSize.LARGEST, viewModel.textSize.value)
    }
}
