package com.eangly.khmer_calture

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import androidx.activity.SystemBarStyle
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Density
import com.eangly.khmer_calture.data.model.ThemeMode
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.eangly.khmer_calture.ui.AppThemeViewModel
import com.eangly.khmer_calture.ui.ItemsGate
import com.eangly.khmer_calture.ui.KhmerCultureApp
import com.eangly.khmer_calture.ui.theme.KhmerCultureTheme
import dagger.hilt.android.AndroidEntryPoint

/** Hilt injects ViewModels (and through them, the singleton repositories) into this activity's screens. */
@AndroidEntryPoint
class MainActivity : AppCompatActivity() {

    private val themeViewModel: AppThemeViewModel by viewModels()

    /** An item to open, from a tapped festival reminder; cleared once it is shown. */
    private var itemToOpen by mutableStateOf<String?>(null)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        // Only on a fresh start: after rotation the screen history already has the item.
        if (savedInstanceState == null) itemToOpen = intent.getStringExtra(EXTRA_ITEM_ID)
        setContent {
            val look by themeViewModel.look.collectAsStateWithLifecycle()
            // Wait the few milliseconds it takes to read the saved theme, so the app never
            // flashes the default colours or style first.
            look?.let { look ->
                val dark = when (look.themeMode) {
                    ThemeMode.SYSTEM -> isSystemInDarkTheme()
                    ThemeMode.LIGHT -> false
                    ThemeMode.DARK -> true
                }
                // Status and navigation bar icons follow the app's light/dark choice, not the phone's.
                LaunchedEffect(dark) {
                    val style = SystemBarStyle.auto(Color.TRANSPARENT, Color.TRANSPARENT) { dark }
                    enableEdgeToEdge(statusBarStyle = style, navigationBarStyle = style)
                }
                // The app's text size multiplies the phone's own font size setting.
                val density = LocalDensity.current
                CompositionLocalProvider(
                    LocalDensity provides Density(density.density, density.fontScale * look.textSize.scale),
                ) {
                    KhmerCultureTheme(colorTheme = look.colorTheme, style = look.style, darkTheme = dark) {
                        // The items come from the API: wait for them before showing any screen.
                        ItemsGate {
                            KhmerCultureApp(
                                itemToOpen = itemToOpen,
                                onItemOpened = { itemToOpen = null },
                            )
                        }
                    }
                }
                // The app paints its own full-screen background from here on, so the window's
                // background underneath would only cost the graphics chip a hidden extra layer.
                LaunchedEffect(Unit) { window.setBackgroundDrawable(null) }
            }
        }
    }

    /** A reminder tapped while the app is already open. */
    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        intent.getStringExtra(EXTRA_ITEM_ID)?.let { itemToOpen = it }
    }

    companion object {
        /** Id of a cultural item to open on launch (set by festival reminder notifications). */
        const val EXTRA_ITEM_ID = "com.eangly.khmer_calture.ITEM_ID"
    }
}
