package com.eangly.khmer_calture

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.eangly.khmer_calture.ui.AppThemeViewModel
import com.eangly.khmer_calture.ui.KhmerCultureApp
import com.eangly.khmer_calture.ui.theme.KhmerCultureTheme
import dagger.hilt.android.AndroidEntryPoint

/** Hilt injects ViewModels (and through them, the singleton repositories) into this activity's screens. */
@AndroidEntryPoint
class MainActivity : AppCompatActivity() {

    private val themeViewModel: AppThemeViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val look by themeViewModel.look.collectAsStateWithLifecycle()
            // Wait the few milliseconds it takes to read the saved theme, so the app never
            // flashes the default colours or style first.
            look?.let { look ->
                KhmerCultureTheme(colorTheme = look.colorTheme, style = look.style) {
                    KhmerCultureApp()
                }
                // The app paints its own full-screen background from here on, so the window's
                // background underneath would only cost the graphics chip a hidden extra layer.
                LaunchedEffect(Unit) { window.setBackgroundDrawable(null) }
            }
        }
    }
}
