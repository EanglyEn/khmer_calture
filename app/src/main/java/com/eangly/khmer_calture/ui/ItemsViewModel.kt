package com.eangly.khmer_calture.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.eangly.khmer_calture.data.model.CulturalItem
import com.eangly.khmer_calture.data.repository.KhmerCultureRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

/** All items, for screens that just list or plot them (About's photo credits, the map). */
@HiltViewModel
class ItemsViewModel @Inject constructor(
    repository: KhmerCultureRepository,
) : ViewModel() {

    val items: StateFlow<List<CulturalItem>> = repository.getAllItems()
        .stateIn(viewModelScope, SharingStarted.Eagerly, emptyList())
}
