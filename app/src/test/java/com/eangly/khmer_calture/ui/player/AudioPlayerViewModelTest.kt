package com.eangly.khmer_calture.ui.player

import com.eangly.khmer_calture.data.repository.OfflineKhmerCultureRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class AudioPlayerViewModelTest {

    private val testDispatcher = StandardTestDispatcher()
    private lateinit var repository: OfflineKhmerCultureRepository
    private lateinit var viewModel: AudioPlayerViewModel

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
        repository = OfflineKhmerCultureRepository()
        viewModel = AudioPlayerViewModel()
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun playItem_setsCurrentItemAndStartsPlaying() = runTest {
        val sampleItems = repository.getAllItems().first()
        val item = sampleItems.first()

        viewModel.playItem(item)

        val state = viewModel.uiState.value
        assertEquals(item, state.currentItem)
        assertTrue(state.isPlaying)
        assertEquals(1, state.playlist.size)
    }

    @Test
    fun setPlaylist_initializesPlaylistAndStartsTrack() = runTest {
        val sampleItems = repository.getAllItems().first().take(3)

        viewModel.setPlaylist(sampleItems, initialIndex = 1)

        val state = viewModel.uiState.value
        assertEquals(3, state.playlist.size)
        assertEquals(1, state.currentTrackIndex)
        assertEquals(sampleItems[1], state.currentItem)
        assertTrue(state.isPlaying)
    }

    @Test
    fun togglePlayPause_togglesPlayState() = runTest {
        val sampleItems = repository.getAllItems().first()
        viewModel.playItem(sampleItems.first())

        assertTrue(viewModel.uiState.value.isPlaying)

        viewModel.togglePlayPause()
        assertFalse(viewModel.uiState.value.isPlaying)

        viewModel.togglePlayPause()
        assertTrue(viewModel.uiState.value.isPlaying)
    }

    @Test
    fun seekTo_boundsPositionWithinDuration() = runTest {
        viewModel.seekTo(50000L)
        assertEquals(50000L, viewModel.uiState.value.playbackPositionMs)

        viewModel.seekTo(-1000L)
        assertEquals(0L, viewModel.uiState.value.playbackPositionMs)

        viewModel.seekTo(999999L)
        assertEquals(viewModel.uiState.value.durationMs, viewModel.uiState.value.playbackPositionMs)
    }

    @Test
    fun volumeAndSpeed_clampValuesToValidRanges() = runTest {
        viewModel.setVolume(0.8f)
        assertEquals(0.8f, viewModel.uiState.value.volume, 0.001f)

        viewModel.setVolume(1.5f)
        assertEquals(1.0f, viewModel.uiState.value.volume, 0.001f)

        viewModel.setSpeed(1.25f)
        assertEquals(1.25f, viewModel.uiState.value.speed, 0.001f)
    }

    @Test
    fun nextAndPreviousTrack_cyclesThroughPlaylist() = runTest {
        val sampleItems = repository.getAllItems().first().take(3)
        viewModel.setPlaylist(sampleItems, initialIndex = 0)

        viewModel.nextTrack()
        assertEquals(1, viewModel.uiState.value.currentTrackIndex)
        assertEquals(sampleItems[1], viewModel.uiState.value.currentItem)

        viewModel.nextTrack()
        assertEquals(2, viewModel.uiState.value.currentTrackIndex)

        viewModel.nextTrack()
        assertEquals(0, viewModel.uiState.value.currentTrackIndex) // Wraps around

        viewModel.previousTrack()
        assertEquals(2, viewModel.uiState.value.currentTrackIndex) // Wraps backward
    }
}
