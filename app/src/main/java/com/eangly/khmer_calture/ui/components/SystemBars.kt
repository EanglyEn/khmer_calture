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

/**
 * How many screens currently want light status-bar icons. Screens overlap while navigating (Home's
 * photo header is still shown while a detail page with its own photo slides in, and the other way
 * round), so the icons only go back to the theme's colour when no screen wants light ones any more.
 * Only touched on the main thread.
 */
private var lightIconRequests = 0

/** Makes status-bar icons light while shown, for screens whose top is a dark photo. */
@Composable
fun LightStatusBarIcons() {
    val view = LocalView.current
    if (view.isInEditMode) return
    val window = (view.context as? Activity)?.window ?: return
    // When no screen needs light icons any more, they go back to what suits the app's current
    // colours (dark icons on a light theme, light icons on a dark one). The app's light/dark choice
    // can change while this screen is open, so it is read at that moment.
    val isLight = MaterialTheme.colorScheme.surface.luminance() > 0.5f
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
    // MainActivity sets the bar icons for the app's light/dark choice in a LaunchedEffect, both at
    // start-up and whenever that choice changes. Setting them here in a LaunchedEffect too (keyed on
    // the same choice) runs after the activity's, so the photo keeps light icons instead of the
    // activity's setting overwriting them a moment later.
    LaunchedEffect(view, isLight) {
        WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = false
    }
}
