package com.eangly.khmer_calture.ui.components

import android.app.Activity
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private var lightIconRequests = 0

@Composable
fun LightStatusBarIcons() {
    val view = LocalView.current
    if (view.isInEditMode) return
    val window = (view.context as? Activity)?.window ?: return
    val isLight = MaterialTheme.colorScheme.surface.luminance() > Thresholds.LIGHT_SURFACE_LUMINANCE
    val themeIsLight by rememberUpdatedState(isLight)

    DisposableEffect(view) {
        lightIconRequests++
        onDispose {
            lightIconRequests--
            if (lightIconRequests == 0) {
                WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = themeIsLight
            }
        }
    }
    LaunchedEffect(view, isLight) {
        WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = false
    }
}
