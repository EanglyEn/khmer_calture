package com.eangly.khmer_calture.data.sync

import com.eangly.khmer_calture.data.account.AppUser
import com.eangly.khmer_calture.testing.FakeAuthRepository
import com.eangly.khmer_calture.testing.FakeCloudStore
import com.eangly.khmer_calture.testing.FakeProgressRepository
import com.eangly.khmer_calture.testing.FakeSyncState
import com.eangly.khmer_calture.testing.FakeWishlistRepository
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.TestScope
import kotlinx.coroutines.test.advanceTimeBy
import kotlinx.coroutines.test.runCurrent
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class SyncTest {

    private val phone = UserData(wishlist = setOf("angkor_wat"), learned = setOf("fish_amok"), bestQuizScore = 6)
    private val account = UserData(wishlist = setOf("bayon_temple"), learned = setOf("fish_amok"), bestQuizScore = 9)

    // --- The rules ---------------------------------------------------------------------------

    @Test
    fun firstSignInOnAPhone_keepsEverythingFromBothSides() {
        val start = SyncRules.startingData(phone, account, firstTimeHere = true, unsyncedHere = false)
        assertEquals(setOf("angkor_wat", "bayon_temple"), start.wishlist)
        assertEquals(setOf("fish_amok"), start.learned)
        assertEquals(9, start.bestQuizScore)
    }

    @Test
    fun laterStarts_useTheAccountCopy_soRemovalsOnOtherPhonesStick() {
        assertEquals(account, SyncRules.startingData(phone, account, firstTimeHere = false, unsyncedHere = false))
    }

    @Test
    fun changesThatNeverReachedTheAccount_areKept() {
        assertEquals(phone, SyncRules.startingData(phone, account, firstTimeHere = false, unsyncedHere = true))
    }

    @Test
    fun noAccountCopyYet_startsFromThePhone() {
        assertEquals(phone, SyncRules.startingData(phone, null, firstTimeHere = true, unsyncedHere = false))
    }

    // --- The whole flow, with fakes ---------------------------------------------------------------

    /**
     * Lets sync run. It lives in backgroundScope, which advanceUntilIdle() doesn't drive, so step
     * the clock past the 1 s wait before changes are sent.
     */
    private fun TestScope.settle() {
        runCurrent()
        advanceTimeBy(2_000)
        runCurrent()
    }

    private val dara = AppUser("uid-1", "Dara", "dara@example.com", null)

    @Test
    fun signingIn_combinesPhoneAndAccount_thenKeepsThemInStep() = runTest {
        val wishlist = FakeWishlistRepository(setOf("angkor_wat"))
        val progress = FakeProgressRepository()
        val cloud = FakeCloudStore().apply { write("uid-1", account, "other-phone") }
        val auth = FakeAuthRepository()
        SyncManager(auth, cloud, wishlist, progress, FakeSyncState()).start(backgroundScope)

        auth.user.value = dara
        settle()
        // Both wishlists are on the phone and in the account.
        assertEquals(setOf("angkor_wat", "bayon_temple"), wishlist.wishlistIds.value)
        assertEquals(setOf("angkor_wat", "bayon_temple"), cloud.read("uid-1")?.data?.wishlist)
        assertEquals(9, progress.bestQuizScore.value)

        // A change on this phone goes up.
        wishlist.toggleWishlist("fish_amok")
        settle()
        assertTrue("fish_amok" in cloud.read("uid-1")!!.data.wishlist)

        // A change from another phone comes down.
        cloud.write("uid-1", UserData(wishlist = setOf("kralan"), bestQuizScore = 10), "other-phone")
        settle()
        assertEquals(setOf("kralan"), wishlist.wishlistIds.first())
        assertEquals(10, progress.bestQuizScore.value)
    }

    @Test
    fun signedOut_nothingIsSent() = runTest {
        val cloud = FakeCloudStore()
        val wishlist = FakeWishlistRepository()
        SyncManager(FakeAuthRepository(), cloud, wishlist, FakeProgressRepository(), FakeSyncState()).start(backgroundScope)

        wishlist.toggleWishlist("angkor_wat")
        settle()

        assertEquals(0, cloud.writes)
    }

    @Test
    fun withoutFirebaseConfigured_syncNeverStarts() = runTest {
        val cloud = FakeCloudStore()
        val auth = FakeAuthRepository(isAvailable = false, signedIn = dara)
        SyncManager(auth, cloud, FakeWishlistRepository(setOf("angkor_wat")), FakeProgressRepository(), FakeSyncState())
            .start(backgroundScope)
        settle()

        assertEquals(0, cloud.writes)
    }
}
