package com.eangly.khmer_calture.ui.songs

import com.eangly.khmer_calture.R
import com.eangly.khmer_calture.data.music.MusicRepository
import com.eangly.khmer_calture.data.music.Song
import com.eangly.khmer_calture.data.music.SongSearchResult
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class SongsViewModelTest {

    private val dispatcher = StandardTestDispatcher()

    @Before
    fun setUp() = Dispatchers.setMain(dispatcher)

    @After
    fun tearDown() = Dispatchers.resetMain()

    private val song = Song("abc123", "Champa Battambang", "Khmer Oldies", null)

    private class FakeMusic(
        override val isAvailable: Boolean = true,
        var result: SongSearchResult = SongSearchResult.Success(emptyList()),
    ) : MusicRepository {
        val searches = mutableListOf<String>()
        override suspend fun search(query: String): SongSearchResult {
            searches += query
            return result
        }
    }

    @Test
    fun typingDoesNotSearch_onlySubmittingDoes() = runTest {
        val music = FakeMusic(result = SongSearchResult.Success(listOf(song)))
        val viewModel = SongsViewModel(music, initialQuery = "")

        viewModel.setQuery("Sinn")
        viewModel.setQuery("Sinn Sisamouth")
        dispatcher.scheduler.advanceUntilIdle()
        assertEquals(emptyList<String>(), music.searches)

        viewModel.search()
        dispatcher.scheduler.advanceUntilIdle()
        assertEquals(listOf("Sinn Sisamouth"), music.searches)
        assertEquals(listOf(song), viewModel.uiState.value.songs)
        assertFalse(viewModel.uiState.value.isSearching)
    }

    @Test
    fun openingWithAQuery_searchesRightAway() = runTest {
        val music = FakeMusic(result = SongSearchResult.Success(listOf(song)))
        val viewModel = SongsViewModel(music, initialQuery = "Roneat Ek Khmer")
        dispatcher.scheduler.advanceUntilIdle()

        assertEquals(listOf("Roneat Ek Khmer"), music.searches)
        assertEquals("Roneat Ek Khmer", viewModel.uiState.value.searchedQuery)
    }

    @Test
    fun suggestion_fillsTheFieldAndSearches() = runTest {
        val music = FakeMusic()
        val viewModel = SongsViewModel(music, initialQuery = "")

        viewModel.searchFor("Pinpeat music")
        dispatcher.scheduler.advanceUntilIdle()

        assertEquals("Pinpeat music", viewModel.uiState.value.query)
        assertEquals(listOf("Pinpeat music"), music.searches)
        assertEquals(R.string.songs_no_results, viewModel.uiState.value.messageRes)
    }

    @Test
    fun blankQuery_doesNotSearch() = runTest {
        val music = FakeMusic()
        val viewModel = SongsViewModel(music, initialQuery = "")
        viewModel.setQuery("   ")
        viewModel.search()
        dispatcher.scheduler.advanceUntilIdle()
        assertEquals(emptyList<String>(), music.searches)
    }

    @Test
    fun quotaAndErrors_showAMessage() = runTest {
        val music = FakeMusic(result = SongSearchResult.QuotaExceeded)
        val viewModel = SongsViewModel(music, initialQuery = "song")
        dispatcher.scheduler.advanceUntilIdle()
        assertEquals(R.string.songs_quota_exceeded, viewModel.uiState.value.messageRes)

        music.result = SongSearchResult.Failed("offline")
        viewModel.search()
        dispatcher.scheduler.advanceUntilIdle()
        assertEquals(R.string.songs_search_failed, viewModel.uiState.value.messageRes)
    }

    @Test
    fun withoutAnApiKey_theScreenSaysSearchIsNotSetUp() = runTest {
        val viewModel = SongsViewModel(FakeMusic(isAvailable = false, result = SongSearchResult.NotConfigured), initialQuery = "")
        assertFalse(viewModel.uiState.value.isAvailable)
    }

    @Test
    fun playingAndClosing() = runTest {
        val viewModel = SongsViewModel(FakeMusic(), initialQuery = "")
        viewModel.play(song)
        assertEquals(song, viewModel.uiState.value.playing)
        viewModel.closePlayer()
        assertNull(viewModel.uiState.value.playing)
    }
}
