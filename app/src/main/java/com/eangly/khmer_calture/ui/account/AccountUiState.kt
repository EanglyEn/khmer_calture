package com.eangly.khmer_calture.ui.account

import androidx.annotation.StringRes
import com.eangly.khmer_calture.data.account.AppUser

data class AccountUiState(
    val isAvailable: Boolean = false,
    val user: AppUser? = null,
    val isBusy: Boolean = false,
    @param:StringRes val messageRes: Int? = null,
)
