package com.eangly.khmer_calture.ui.components

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.eangly.khmer_calture.ui.theme.KhmerTheme
import com.eangly.khmer_calture.ui.theme.style

/** How rounded a [SkeletonBox] is, following the current style's corners. */
enum class SkeletonCorner { SMALL, MEDIUM, LARGE, ROUND }

/**
 * Gently pulses everything inside, for placeholder shapes shown while content loads. One
 * animation drives all the [SkeletonBox]es inside, so they pulse together.
 */
@Composable
fun SkeletonPulse(modifier: Modifier = Modifier, content: @Composable BoxScope.() -> Unit) {
    val alpha by rememberInfiniteTransition(label = "skeleton").animateFloat(
        initialValue = 0.45f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(900, easing = FastOutSlowInEasing), RepeatMode.Reverse),
        label = "skeletonAlpha",
    )
    Box(modifier.graphicsLayer { this.alpha = alpha }, content = content)
}

/** A placeholder shape in the theme's muted surface colour. Size it with [modifier]. */
@Composable
fun SkeletonBox(modifier: Modifier = Modifier, corner: SkeletonCorner = SkeletonCorner.MEDIUM) {
    val style = KhmerTheme.style
    val shape = when (corner) {
        SkeletonCorner.SMALL -> RoundedCornerShape(style.cornerSmall)
        SkeletonCorner.MEDIUM -> RoundedCornerShape(style.cornerMedium)
        SkeletonCorner.LARGE -> RoundedCornerShape(style.cornerLarge)
        SkeletonCorner.ROUND -> RoundedCornerShape(percent = 50)
    }
    Box(modifier.background(MaterialTheme.colorScheme.surfaceContainerHighest, shape))
}

/** A line of text: short and fully rounded. Set its width with [modifier]. */
@Composable
fun SkeletonLine(modifier: Modifier = Modifier, height: Dp = 14.dp) {
    SkeletonBox(modifier.height(height), SkeletonCorner.ROUND)
}
