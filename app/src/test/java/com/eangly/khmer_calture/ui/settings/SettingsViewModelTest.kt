package com.eangly.khmer_calture.ui.settings

import com.eangly.khmer_calture.data.model.ColorTheme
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
        val viewModel = SettingsViewModel(repository)
        testDispatcher.scheduler.advanceUntilIdle()
        assertEquals(ColorTheme.MEKONG_BLUE, viewModel.colorTheme.value)

        viewModel.setColorTheme(ColorTheme.EMERALD_GREEN)
        testDispatcher.scheduler.advanceUntilIdle()

        assertEquals(ColorTheme.EMERALD_GREEN, viewModel.colorTheme.value)
        assertEquals(ColorTheme.EMERALD_GREEN, repository.colorTheme.value)
    }
}
