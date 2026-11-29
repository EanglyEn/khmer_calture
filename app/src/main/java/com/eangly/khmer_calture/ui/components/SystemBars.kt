package com.eangly.khmer_calture.ui.components

import android.app.Activity
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

/** Makes status-bar icons light while shown, for screens whose top is a dark photo. */
@Composable
fun LightStatusBarIcons() {
    val view = LocalView.current
    if (view.isInEditMode) return
    // When the photo scrolls away, the icons go back to what suits the app's current colours
    // (dark icons on a light theme, light icons on a dark one). The app's light/dark choice can
    // change while this screen is open, so it is read at that moment, not when the photo appeared.
    val themeIsLight by rememberUpdatedState(MaterialTheme.colorScheme.surface.luminance() > 0.5f)
    DisposableEffect(view) {
        val window = (view.context as? Activity)?.window ?: return@DisposableEffect onDispose { }
        val controller = WindowCompat.getInsetsController(window, view)
        controller.isAppearanceLightStatusBars = false
        onDispose { controller.isAppearanceLightStatusBars = themeIsLight }
    }
}
