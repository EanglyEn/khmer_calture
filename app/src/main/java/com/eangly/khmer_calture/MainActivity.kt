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
import com.eangly.khmer_calture.ui.app.AppThemeViewModel
import com.eangly.khmer_calture.ui.app.ItemsGate
import com.eangly.khmer_calture.ui.app.KhmerCultureApp
import com.eangly.khmer_calture.ui.theme.KhmerCultureTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : AppCompatActivity() {
    private val themeViewModel: AppThemeViewModel by viewModels()

    private var itemToOpen by mutableStateOf<String?>(null)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        if (savedInstanceState == null) itemToOpen = intent.getStringExtra(EXTRA_ITEM_ID)
        setContent {
            val look by themeViewModel.look.collectAsStateWithLifecycle()
            look?.let { look ->
                val dark = when (look.themeMode) {
                    ThemeMode.SYSTEM -> isSystemInDarkTheme()
                    ThemeMode.LIGHT -> false
                    ThemeMode.DARK -> true
                }
                LaunchedEffect(dark) {
                    val style = SystemBarStyle.auto(Color.TRANSPARENT, Color.TRANSPARENT) { dark }
                    enableEdgeToEdge(statusBarStyle = style, navigationBarStyle = style)
                }
                val density = LocalDensity.current
                CompositionLocalProvider(
                    LocalDensity provides Density(density.density, density.fontScale * look.textSize.scale),
                ) {
                    KhmerCultureTheme(colorTheme = look.colorTheme, style = look.style, darkTheme = dark) {
                        ItemsGate {
                            KhmerCultureApp(
                                itemToOpen = itemToOpen,
                                onItemOpened = { itemToOpen = null },
                            )
                        }
                    }
                }
                LaunchedEffect(Unit) { window.setBackgroundDrawable(null) }
            }
        }
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        intent.getStringExtra(EXTRA_ITEM_ID)?.let { itemToOpen = it }
    }

    companion object {
        const val EXTRA_ITEM_ID = "com.eangly.khmer_calture.ITEM_ID"
    }
}
