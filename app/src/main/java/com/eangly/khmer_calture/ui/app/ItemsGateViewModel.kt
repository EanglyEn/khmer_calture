package com.eangly.khmer_calture.ui.app

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.eangly.khmer_calture.data.repository.KhmerCultureRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

enum class ItemsLoad { LOADING, READY, FAILED }

@HiltViewModel
class ItemsGateViewModel @Inject constructor(
    private val repository: KhmerCultureRepository,
) : ViewModel() {
    private val _state = MutableStateFlow(ItemsLoad.LOADING)
    val state: StateFlow<ItemsLoad> = _state.asStateFlow()

    init {
        retry()
    }

    fun retry() {
        _state.value = ItemsLoad.LOADING
        viewModelScope.launch {
            _state.value = if (repository.load()) ItemsLoad.READY else ItemsLoad.FAILED
        }
    }
}
