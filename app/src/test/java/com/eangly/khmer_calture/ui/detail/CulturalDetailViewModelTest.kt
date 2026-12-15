package com.eangly.khmer_calture.ui.detail

import com.eangly.khmer_calture.data.repository.KhmerCultureSampleData
import com.eangly.khmer_calture.data.repository.OfflineKhmerCultureRepository
import com.eangly.khmer_calture.testing.FakeProgressRepository
import com.eangly.khmer_calture.testing.FakeRecentlyViewedRepository
import com.eangly.khmer_calture.testing.FakeWishlistRepository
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
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class CulturalDetailViewModelTest {

    private val testDispatcher = StandardTestDispatcher()
    private val repository = OfflineKhmerCultureRepository(KhmerCultureSampleData.items)
    private lateinit var wishlist: FakeWishlistRepository
    private val recent = FakeRecentlyViewedRepository()
    private val progress = FakeProgressRepository()

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
        wishlist = FakeWishlistRepository()
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    private fun viewModelFor(itemId: String) = CulturalDetailViewModel(itemId, repository, wishlist, recent, progress)

    @Test
    fun validId_loadsItemAndRelatedItemsFromSameCategory() = runTest {
        val viewModel = viewModelFor("angkor_wat")
        testDispatcher.scheduler.advanceUntilIdle()

        val state = viewModel.uiState.value
        assertFalse(state.isLoading)
        assertFalse(state.notFound)
        assertEquals("Angkor Wat", state.item?.title)
        assertTrue(state.related.isNotEmpty())
        assertTrue(state.related.all { it.category == state.item?.category })
        assertTrue(state.related.none { it.id == "angkor_wat" })
    }

    @Test
    fun unknownId_reportsNotFound() = runTest {
        val viewModel = viewModelFor("invalid_id_999")
        testDispatcher.scheduler.advanceUntilIdle()

        val state = viewModel.uiState.value
        assertFalse(state.isLoading)
        assertTrue(state.notFound)
        assertNull(state.item)
    }

    @Test
    fun toggleWishlist_addsAndRemovesThroughRepository() = runTest {
        val viewModel = viewModelFor("angkor_wat")
        testDispatcher.scheduler.advanceUntilIdle()
        assertFalse(viewModel.uiState.value.isInWishlist)

        viewModel.toggleWishlist()
        testDispatcher.scheduler.advanceUntilIdle()
        assertTrue(viewModel.uiState.value.isInWishlist)
        assertTrue("angkor_wat" in wishlist.wishlistIds.value)

        viewModel.toggleWishlist()
        testDispatcher.scheduler.advanceUntilIdle()
        assertFalse(viewModel.uiState.value.isInWishlist)
    }

    @Test
    fun itemAlreadyInWishlist_showsAsInWishlist() = runTest {
        wishlist = FakeWishlistRepository(initial = setOf("fish_amok"))
        val viewModel = viewModelFor("fish_amok")
        testDispatcher.scheduler.advanceUntilIdle()

        assertTrue(viewModel.uiState.value.isInWishlist)
    }

    @Test
    fun openingAnItem_putsItFirstInRecentlyViewed() = runTest {
        viewModelFor("bayon_temple")
        viewModelFor("angkor_wat")
        testDispatcher.scheduler.advanceUntilIdle()

        assertEquals(listOf("angkor_wat", "bayon_temple"), recent.recentIds.value)
    }

    @Test
    fun unknownItem_isNotRemembered() = runTest {
        viewModelFor("no_such_item")
        testDispatcher.scheduler.advanceUntilIdle()

        assertTrue(recent.recentIds.value.isEmpty())
    }

    @Test
    fun markingAsLearned_togglesAndIsShown() = runTest {
        val viewModel = viewModelFor("angkor_wat")
        testDispatcher.scheduler.advanceUntilIdle()
        assertFalse(viewModel.uiState.value.isLearned)

        viewModel.toggleLearned()
        testDispatcher.scheduler.advanceUntilIdle()
        assertTrue(viewModel.uiState.value.isLearned)
        assertTrue("angkor_wat" in progress.learnedIds.value)

        viewModel.toggleLearned()
        testDispatcher.scheduler.advanceUntilIdle()
        assertFalse(viewModel.uiState.value.isLearned)
    }
}
