package com.eangly.khmer_calture

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.eangly.khmer_calture.ui.KhmerCultureApp
import com.eangly.khmer_calture.ui.theme.KhmerCultureTheme
import dagger.hilt.android.AndroidEntryPoint

/** Hilt injects ViewModels (and through them, the singleton repositories) into this activity's screens. */
@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            KhmerCultureTheme {
                KhmerCultureApp()
            }
        }
    }
}
