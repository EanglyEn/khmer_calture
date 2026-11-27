package com.eangly.khmer_calture.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.eangly.khmer_calture.data.repository.KhmerCultureRepository
import com.eangly.khmer_calture.ui.adaptive.MainAdaptiveViewModel
import com.eangly.khmer_calture.ui.detail.CulturalDetailViewModel
import com.eangly.khmer_calture.ui.explorer.CultureExplorerViewModel
import com.eangly.khmer_calture.ui.festivals.FestivalsViewModel
import com.eangly.khmer_calture.ui.player.AudioPlayerViewModel

class KhmerCultureViewModelFactory(
    private val repository: KhmerCultureRepository
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return when {
            modelClass.isAssignableFrom(CultureExplorerViewModel::class.java) -> {
                CultureExplorerViewModel(repository) as T
            }
            modelClass.isAssignableFrom(CulturalDetailViewModel::class.java) -> {
                CulturalDetailViewModel(repository) as T
            }
            modelClass.isAssignableFrom(FestivalsViewModel::class.java) -> {
                FestivalsViewModel(repository) as T
            }
            modelClass.isAssignableFrom(AudioPlayerViewModel::class.java) -> {
                AudioPlayerViewModel() as T
            }
            modelClass.isAssignableFrom(MainAdaptiveViewModel::class.java) -> {
                MainAdaptiveViewModel() as T
            }
            else -> throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
        }
    }
}
