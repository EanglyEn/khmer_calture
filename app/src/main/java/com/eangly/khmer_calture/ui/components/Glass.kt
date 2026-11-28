package com.eangly.khmer_calture.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.material3.MaterialTheme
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
fun barColor(): Color = MaterialTheme.colorScheme.surfaceContainer

/** Card colour that lets the patterned background show through very slightly. */
@Composable
fun glassCardColor(): Color = MaterialTheme.colorScheme.surfaceContainerLow.copy(alpha = 0.86f)

/** Hairline edge that keeps translucent cards crisp on the background. */
@Composable
fun glassCardBorder(): BorderStroke = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.45f))
