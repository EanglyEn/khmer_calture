package com.eangly.khmer_calture.ui.account

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.eangly.khmer_calture.R
import com.eangly.khmer_calture.data.account.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AccountViewModel @Inject constructor(
    private val auth: AuthRepository,
) : ViewModel() {
    private val busy = MutableStateFlow(false)
    private val message = MutableStateFlow<Int?>(null)

    val uiState: StateFlow<AccountUiState> = combine(auth.currentUser, busy, message) { user, isBusy, msg ->
        AccountUiState(isAvailable = auth.isAvailable, user = user, isBusy = isBusy, messageRes = msg)
    }.stateIn(viewModelScope, SharingStarted.Eagerly, AccountUiState(isAvailable = auth.isAvailable, user = auth.currentUser.value))

    fun onGoogleToken(result: GoogleTokenResult) = run {
        when (result) {
            is GoogleTokenResult.Success -> auth.signInWithGoogle(result.idToken)
            GoogleTokenResult.Cancelled -> Unit
            is GoogleTokenResult.Failed -> message.value = R.string.sign_in_failed
        }
    }

    fun signOut() = run { auth.signOut() }

    fun onDeleteConfirmed(result: GoogleTokenResult) = run {
        when (result) {
            is GoogleTokenResult.Success -> {
                auth.deleteAccount(result.idToken)
                message.value = R.string.account_deleted
            }
            GoogleTokenResult.Cancelled -> Unit
            is GoogleTokenResult.Failed -> message.value = R.string.account_delete_failed
        }
    }

    fun messageShown() {
        message.value = null
    }

    private fun run(block: suspend () -> Unit) {
        viewModelScope.launch {
            busy.value = true
            message.value = null
            try {
                block()
            } catch (e: Exception) {
                message.value = R.string.account_error
            } finally {
                busy.value = false
            }
        }
    }
}
