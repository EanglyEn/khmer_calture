package com.eangly.khmer_calture.ui.player

import com.eangly.khmer_calture.data.model.CulturalItem

data class AudioPlayerUiState(
    val currentItem: CulturalItem? = null,
    val isPlaying: Boolean = false,
    val playbackPositionMs: Long = 0L,
    val durationMs: Long = 180000L,
    val volume: Float = 1.0f,
    val speed: Float = 1.0f,
    val playlist: List<CulturalItem> = emptyList(),
    val currentTrackIndex: Int = 0
)
