package com.eangly.khmer_calture.ui.songs

import androidx.annotation.StringRes
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.eangly.khmer_calture.R
import com.eangly.khmer_calture.data.music.MusicRepository
import com.eangly.khmer_calture.data.music.Song
import com.eangly.khmer_calture.data.music.SongSearchResult
import dagger.assisted.Assisted
import dagger.assisted.AssistedFactory
import dagger.assisted.AssistedInject
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class SongsUiState(
    /** False when this build has no YouTube API key. */
    val isAvailable: Boolean = false,
    /** What is typed in the search field. */
    val query: String = "",
    /** The words of the last search that ran, or null before the first search. */
    val searchedQuery: String? = null,
    val isSearching: Boolean = false,
    val songs: List<Song> = emptyList(),
    @StringRes val messageRes: Int? = null,
    /** The song in the player, or null when the player is closed. */
    val playing: Song? = null,
)

/**
 * Song search and playback. Searches only run when the user submits or taps a suggestion (never
 * while typing), because every YouTube search uses part of a small daily quota.
 */
@HiltViewModel(assistedFactory = SongsViewModel.Factory::class)
class SongsViewModel @AssistedInject constructor(
    private val music: MusicRepository,
    @Assisted initialQuery: String,
) : ViewModel() {

    @AssistedFactory
    interface Factory {
        fun create(initialQuery: String): SongsViewModel
    }

    private val state = MutableStateFlow(SongsUiState(isAvailable = music.isAvailable, query = initialQuery))
    val uiState: StateFlow<SongsUiState> = state.asStateFlow()

    private var searchJob: Job? = null

    init {
        if (initialQuery.isNotBlank()) search()
    }

    fun setQuery(query: String) {
        state.update { it.copy(query = query) }
    }

    /** Searches for a suggestion chip's words. */
    fun searchFor(query: String) {
        setQuery(query)
        search()
    }

    fun search() {
        val query = state.value.query.trim()
        if (query.isEmpty()) return
        searchJob?.cancel()
        searchJob = viewModelScope.launch {
            state.update { it.copy(isSearching = true, messageRes = null, searchedQuery = query) }
            when (val result = music.search(query)) {
                is SongSearchResult.Success -> state.update {
                    it.copy(
                        isSearching = false,
                        songs = result.songs,
                        messageRes = if (result.songs.isEmpty()) R.string.songs_no_results else null,
                    )
                }
                SongSearchResult.NotConfigured -> state.update {
                    it.copy(isSearching = false, songs = emptyList(), messageRes = R.string.songs_not_set_up)
                }
                SongSearchResult.QuotaExceeded -> state.update {
                    it.copy(isSearching = false, messageRes = R.string.songs_quota_exceeded)
                }
                is SongSearchResult.Failed -> state.update {
                    it.copy(isSearching = false, messageRes = R.string.songs_search_failed)
                }
            }
        }
    }

    fun play(song: Song) {
        state.update { it.copy(playing = song) }
    }

    fun closePlayer() {
        state.update { it.copy(playing = null) }
    }

    companion object {
        /** One-tap searches, so people can start without typing (and repeat taps cost no quota). */
        val suggestions = listOf(
            "ចម្រៀងខ្មែរ",
            "Pinpeat music",
            "Mahori music",
            "Chapei Dang Veng",
            "Khmer wedding music",
            "Smot Khmer",
            "Sinn Sisamouth",
            "Ros Sereysothea",
            "Pen Ran",
        )
    }
}
