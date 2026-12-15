package com.eangly.khmer_calture.ui.wishlist

import com.eangly.khmer_calture.data.repository.KhmerCultureSampleData
import com.eangly.khmer_calture.data.repository.OfflineKhmerCultureRepository
import com.eangly.khmer_calture.testing.FakeWishlistRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class WishlistViewModelTest {

    private val testDispatcher = StandardTestDispatcher()

    @Before
    fun setUp() = Dispatchers.setMain(testDispatcher)

    @After
    fun tearDown() = Dispatchers.resetMain()

    @Test
    fun showsOnlyWishlistItems_sortedByTitle() = runTest {
        val wishlist = FakeWishlistRepository(initial = setOf("fish_amok", "angkor_wat"))
        val viewModel = WishlistViewModel(OfflineKhmerCultureRepository(KhmerCultureSampleData.items), wishlist)
        testDispatcher.scheduler.advanceUntilIdle()

        assertEquals(listOf("angkor_wat", "fish_amok"), viewModel.uiState.value.items.map { it.id })
    }

    @Test
    fun remove_takesItemOffTheList() = runTest {
        val wishlist = FakeWishlistRepository(initial = setOf("angkor_wat"))
        val viewModel = WishlistViewModel(OfflineKhmerCultureRepository(KhmerCultureSampleData.items), wishlist)
        testDispatcher.scheduler.advanceUntilIdle()

        viewModel.remove("angkor_wat")
        testDispatcher.scheduler.advanceUntilIdle()

        assertTrue(viewModel.uiState.value.items.isEmpty())
    }
}
