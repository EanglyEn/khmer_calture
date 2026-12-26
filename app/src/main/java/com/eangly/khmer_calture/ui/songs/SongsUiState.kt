package com.eangly.khmer_calture.ui.songs

import androidx.annotation.StringRes
import com.eangly.khmer_calture.data.music.Song

data class SongsUiState(
    val isAvailable: Boolean = false,
    val query: String = "",
    val searchedQuery: String? = null,
    val isSearching: Boolean = false,
    val songs: List<Song> = emptyList(),
    @param:StringRes val messageRes: Int? = null,
    val playing: Song? = null,
)
