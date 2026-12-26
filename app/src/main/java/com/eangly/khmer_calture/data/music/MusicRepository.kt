package com.eangly.khmer_calture.data.music

data class Song(
    val videoId: String,
    val title: String,
    val channel: String,
    val thumbnailUrl: String?,
)

sealed interface SongSearchResult {
    data class Success(val songs: List<Song>) : SongSearchResult

    data object NotConfigured : SongSearchResult

    data object QuotaExceeded : SongSearchResult

    data class Failed(val reason: String?) : SongSearchResult
}

interface MusicRepository {
    val isAvailable: Boolean

    suspend fun search(query: String): SongSearchResult
}
