package com.eangly.khmer_calture.ui.account

import com.eangly.khmer_calture.R
import com.eangly.khmer_calture.testing.FakeAuthRepository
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
class AccountViewModelTest {

    private val dispatcher = StandardTestDispatcher()

    @Before
    fun setUp() = Dispatchers.setMain(dispatcher)

    @After
    fun tearDown() = Dispatchers.resetMain()

    @Test
    fun googleToken_signsIn_andSignOutSignsOut() = runTest {
        val auth = FakeAuthRepository()
        val viewModel = AccountViewModel(auth)

        viewModel.onGoogleToken(GoogleTokenResult.Success("abc"))
        dispatcher.scheduler.advanceUntilIdle()
        assertEquals("Dara", viewModel.uiState.value.user?.name)
        assertFalse(viewModel.uiState.value.isBusy)

        viewModel.signOut()
        dispatcher.scheduler.advanceUntilIdle()
        assertNull(viewModel.uiState.value.user)
    }

    @Test
    fun cancelledPicker_doesNothing_failedPickerShowsAMessage() = runTest {
        val viewModel = AccountViewModel(FakeAuthRepository())

        viewModel.onGoogleToken(GoogleTokenResult.Cancelled)
        dispatcher.scheduler.advanceUntilIdle()
        assertNull(viewModel.uiState.value.messageRes)

        viewModel.onGoogleToken(GoogleTokenResult.Failed("no network"))
        dispatcher.scheduler.advanceUntilIdle()
        assertEquals(R.string.sign_in_failed, viewModel.uiState.value.messageRes)
    }

    @Test
    fun rejectedToken_showsAnError_andStaysSignedOut() = runTest {
        val viewModel = AccountViewModel(FakeAuthRepository())

        viewModel.onGoogleToken(GoogleTokenResult.Success("bad"))
        dispatcher.scheduler.advanceUntilIdle()

        assertNull(viewModel.uiState.value.user)
        assertEquals(R.string.account_error, viewModel.uiState.value.messageRes)
    }

    @Test
    fun deletingTheAccount_needsAFreshGoogleConfirmation() = runTest {
        val auth = FakeAuthRepository().apply { signInWithGoogle("abc") }
        val viewModel = AccountViewModel(auth)

        viewModel.onDeleteConfirmed(GoogleTokenResult.Cancelled)
        dispatcher.scheduler.advanceUntilIdle()
        assertFalse(auth.deleted)

        viewModel.onDeleteConfirmed(GoogleTokenResult.Success("abc"))
        dispatcher.scheduler.advanceUntilIdle()
        assertTrue(auth.deleted)
        assertNull(viewModel.uiState.value.user)
        assertEquals(R.string.account_deleted, viewModel.uiState.value.messageRes)
    }

    @Test
    fun withoutFirebase_theSectionSaysSignInIsNotSetUp() {
        assertFalse(AccountViewModel(FakeAuthRepository(isAvailable = false)).uiState.value.isAvailable)
    }
}
