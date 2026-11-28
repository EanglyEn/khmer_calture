package com.eangly.khmer_calture.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CardElevation
import androidx.compose.material3.MaterialTheme
import com.eangly.khmer_calture.ui.theme.CardLook
import com.eangly.khmer_calture.ui.theme.KhmerTheme
import com.eangly.khmer_calture.ui.theme.style
import androidx.compose.runtime.Composable
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * Space the tab bar covers at the bottom of the screen. Screens draw underneath it, so scrolling
 * lists add it to their bottom padding to let their last item scroll clear of the bar.
 */
val LocalBottomBarPadding = compositionLocalOf { 0.dp }

/** Bottom padding for a scrolling list: [extra] plus the space under the tab bar. */
@Composable
fun bottomListPadding(extra: Dp = 24.dp): Dp = extra + LocalBottomBarPadding.current

/**
 * Solid background of the tab bar and navigation rail (Material's default bar colour). A live blur
 * used to sit here, but recalculating it on every frame made scrolling stutter on mid-range phones.
 */
@Composable
fun barColor(): Color = when (KhmerTheme.style.cardLook) {
    // Outlined and flat styles keep the bar as calm as the page; the others use a tinted bar.
    CardLook.OUTLINED, CardLook.FLAT -> MaterialTheme.colorScheme.surface
    CardLook.GLASS, CardLook.RAISED -> MaterialTheme.colorScheme.surfaceContainer
}

/** Card colour for the current style (see [CardLook]). */
@Composable
fun cardColor(): Color {
    val scheme = MaterialTheme.colorScheme
    return when (KhmerTheme.style.cardLook) {
        // Lets the patterned background show through very slightly.
        CardLook.GLASS -> scheme.surfaceContainerLow.copy(alpha = 0.86f)
        CardLook.RAISED -> scheme.surfaceContainerLowest
        CardLook.OUTLINED -> scheme.surface
        CardLook.FLAT -> scheme.surfaceContainer
    }
}

/** Card edge for the current style; a zero-width, invisible stroke when the style has none. */
@Composable
fun cardBorder(): BorderStroke {
    val scheme = MaterialTheme.colorScheme
    return when (KhmerTheme.style.cardLook) {
        CardLook.GLASS -> BorderStroke(1.dp, scheme.outlineVariant.copy(alpha = 0.45f))
        CardLook.OUTLINED -> BorderStroke(1.5.dp, scheme.outline.copy(alpha = 0.55f))
        CardLook.RAISED, CardLook.FLAT -> BorderStroke(0.dp, Color.Transparent)
    }
}

/** Card shadow for the current style: only raised cards have one. */
@Composable
fun cardElevation(): CardElevation =
    CardDefaults.cardElevation(defaultElevation = if (KhmerTheme.style.cardLook == CardLook.RAISED) 3.dp else 0.dp)
