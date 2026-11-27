package com.eangly.khmer_calture

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.ViewModelProvider
import com.eangly.khmer_calture.data.repository.OfflineKhmerCultureRepository
import com.eangly.khmer_calture.ui.KhmerCultureViewModelFactory
import com.eangly.khmer_calture.ui.adaptive.KhmerCultureAdaptiveApp
import com.eangly.khmer_calture.ui.adaptive.MainAdaptiveViewModel
import com.eangly.khmer_calture.ui.detail.CulturalDetailViewModel
import com.eangly.khmer_calture.ui.explorer.CultureExplorerViewModel
import com.eangly.khmer_calture.ui.festivals.FestivalsViewModel
import com.eangly.khmer_calture.ui.player.AudioPlayerViewModel
import com.eangly.khmer_calture.ui.theme.KhmerCultureTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val repository = OfflineKhmerCultureRepository()
        val factory = KhmerCultureViewModelFactory(repository)

        val explorerViewModel = ViewModelProvider(this, factory)[CultureExplorerViewModel::class.java]
        val detailViewModel = ViewModelProvider(this, factory)[CulturalDetailViewModel::class.java]
        val festivalsViewModel = ViewModelProvider(this, factory)[FestivalsViewModel::class.java]
        val playerViewModel = ViewModelProvider(this, factory)[AudioPlayerViewModel::class.java]
        val adaptiveViewModel = ViewModelProvider(this, factory)[MainAdaptiveViewModel::class.java]

        setContent {
            KhmerCultureTheme {
                KhmerCultureAdaptiveApp(
                    explorerViewModel = explorerViewModel,
                    detailViewModel = detailViewModel,
                    festivalsViewModel = festivalsViewModel,
                    playerViewModel = playerViewModel,
                    adaptiveViewModel = adaptiveViewModel
                )
            }
        }
    }
}
