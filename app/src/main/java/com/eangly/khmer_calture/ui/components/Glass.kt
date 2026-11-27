package com.eangly.khmer_calture.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import dev.chrisbanes.haze.HazeStyle
import dev.chrisbanes.haze.HazeTint

/**
 * Space the floating glass tab bar covers at the bottom of the screen. Scrolling lists add it to
 * their bottom padding, so their last item can scroll clear of the bar while content still shows
 * (blurred) behind it.
 */
val LocalBottomBarPadding = compositionLocalOf { 0.dp }

/** Bottom padding for a scrolling list: [extra] plus the space under the glass tab bar. */
@Composable
fun bottomListPadding(extra: Dp = 24.dp): Dp = extra + LocalBottomBarPadding.current

/**
 * Frosted-glass look for the tab bar and navigation rail: content behind is blurred and tinted with
 * the surface colour. On Android 11 and older (no real-time blur) Haze shows a stronger tint instead.
 */
@Composable
fun glassStyle(): HazeStyle {
    val surface = MaterialTheme.colorScheme.surface
    return HazeStyle(
        backgroundColor = surface,
        tint = HazeTint(surface.copy(alpha = 0.72f)),
        blurRadius = 24.dp,
        noiseFactor = 0.05f,
    )
}

/** Card colour that lets the patterned background show through very slightly. */
@Composable
fun glassCardColor(): Color = MaterialTheme.colorScheme.surfaceContainerLow.copy(alpha = 0.86f)

/** Hairline edge that keeps translucent cards crisp on the background. */
@Composable
fun glassCardBorder(): BorderStroke = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.45f))
