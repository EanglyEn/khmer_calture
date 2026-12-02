package com.eangly.khmer_calture.data.music

/** A song (a YouTube video) found by search. */
data class Song(
    val videoId: String,
    val title: String,
    val channel: String,
    val thumbnailUrl: String?,
)

sealed interface SongSearchResult {
    data class Success(val songs: List<Song>) : SongSearchResult

    /** No YouTube API key in this build. */
    data object NotConfigured : SongSearchResult

    /** The day's YouTube search quota is used up (it resets at midnight Pacific Time). */
    data object QuotaExceeded : SongSearchResult

    data class Failed(val reason: String?) : SongSearchResult
}

/** Finds songs to play. */
interface MusicRepository {
    /** False when this build has no YouTube API key. */
    val isAvailable: Boolean

    suspend fun search(query: String): SongSearchResult
}
