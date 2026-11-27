package com.eangly.khmer_calture.ui.player

import androidx.lifecycle.ViewModel
import com.eangly.khmer_calture.data.model.CulturalItem
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class AudioPlayerViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(AudioPlayerUiState())
    val uiState: StateFlow<AudioPlayerUiState> = _uiState.asStateFlow()

    fun setPlaylist(items: List<CulturalItem>, initialIndex: Int = 0) {
        if (items.isEmpty()) return
        val validIndex = initialIndex.coerceIn(0, items.lastIndex)
        _uiState.update {
            it.copy(
                playlist = items,
                currentTrackIndex = validIndex,
                currentItem = items[validIndex],
                playbackPositionMs = 0L,
                isPlaying = true
            )
        }
    }

    fun playItem(item: CulturalItem) {
        val existingIndex = _uiState.value.playlist.indexOfFirst { it.id == item.id }
        if (existingIndex >= 0) {
            _uiState.update {
                it.copy(
                    currentTrackIndex = existingIndex,
                    currentItem = item,
                    playbackPositionMs = 0L,
                    isPlaying = true
                )
            }
        } else {
            val updatedPlaylist = _uiState.value.playlist + item
            _uiState.update {
                it.copy(
                    playlist = updatedPlaylist,
                    currentTrackIndex = updatedPlaylist.lastIndex,
                    currentItem = item,
                    playbackPositionMs = 0L,
                    isPlaying = true
                )
            }
        }
    }

    fun togglePlayPause() {
        if (_uiState.value.currentItem == null && _uiState.value.playlist.isNotEmpty()) {
            val first = _uiState.value.playlist.first()
            _uiState.update { it.copy(currentItem = first, isPlaying = true) }
        } else {
            _uiState.update { it.copy(isPlaying = !it.isPlaying) }
        }
    }

    fun seekTo(positionMs: Long) {
        _uiState.update {
            it.copy(playbackPositionMs = positionMs.coerceIn(0L, it.durationMs))
        }
    }

    fun setVolume(volume: Float) {
        _uiState.update {
            it.copy(volume = volume.coerceIn(0.0f, 1.0f))
        }
    }

    fun setSpeed(speed: Float) {
        _uiState.update {
            it.copy(speed = speed.coerceIn(0.5f, 2.0f))
        }
    }

    fun nextTrack() {
        val state = _uiState.value
        if (state.playlist.isEmpty()) return
        val nextIdx = (state.currentTrackIndex + 1) % state.playlist.size
        _uiState.update {
            it.copy(
                currentTrackIndex = nextIdx,
                currentItem = state.playlist[nextIdx],
                playbackPositionMs = 0L,
                isPlaying = true
            )
        }
    }

    fun previousTrack() {
        val state = _uiState.value
        if (state.playlist.isEmpty()) return
        val prevIdx = if (state.currentTrackIndex - 1 < 0) state.playlist.lastIndex else state.currentTrackIndex - 1
        _uiState.update {
            it.copy(
                currentTrackIndex = prevIdx,
                currentItem = state.playlist[prevIdx],
                playbackPositionMs = 0L,
                isPlaying = true
            )
        }
    }
}
