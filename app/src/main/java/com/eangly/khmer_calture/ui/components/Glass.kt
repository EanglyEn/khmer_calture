package com.eangly.khmer_calture.ui.components

import android.app.ActivityManager
import android.content.Context
import android.os.Build
import androidx.compose.foundation.BorderStroke
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CardElevation
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.eangly.khmer_calture.ui.theme.CardLook
import com.eangly.khmer_calture.ui.theme.KhmerTheme
import com.eangly.khmer_calture.ui.theme.style
import dev.chrisbanes.haze.HazeStyle
import dev.chrisbanes.haze.HazeTint

val LocalBottomBarPadding = compositionLocalOf { 0.dp }

@Composable
fun bottomListPadding(extra: Dp = Spacing.LIST_BOTTOM_EXTRA): Dp = extra + LocalBottomBarPadding.current

fun deviceCanBlur(context: Context): Boolean {
    if (Build.VERSION.SDK_INT < Build.VERSION_CODES.S) return false
    if (Build.VERSION.MEDIA_PERFORMANCE_CLASS >= Build.VERSION_CODES.S) return true
    val activityManager = context.getSystemService(ActivityManager::class.java) ?: return false
    if (activityManager.isLowRamDevice) return false
    val memory = ActivityManager.MemoryInfo().also { activityManager.getMemoryInfo(it) }
    return memory.totalMem >= Thresholds.BLUR_MIN_MEMORY_BYTES
}

@Composable
fun barColor(): Color = when (KhmerTheme.style.cardLook) {
    CardLook.OUTLINED, CardLook.FLAT -> MaterialTheme.colorScheme.surface
    CardLook.GLASS, CardLook.RAISED -> MaterialTheme.colorScheme.surfaceContainer
    CardLook.LIQUID -> MaterialTheme.colorScheme.surfaceContainer.copy(alpha = Alphas.LIQUID_BAR)
}

@Composable
fun glassStyle(): HazeStyle {
    val surface = MaterialTheme.colorScheme.surface
    return HazeStyle(
        backgroundColor = surface,
        tint = HazeTint(surface.copy(alpha = Alphas.GLASS_TINT)),
        blurRadius = ComponentSizes.GLASS_BLUR_RADIUS,
        noiseFactor = ComponentSizes.GLASS_NOISE_FACTOR,
    )
}

@Composable
fun glassHighlight(): BorderStroke = BorderStroke(
    ComponentSizes.BORDER_THIN,
    Brush.verticalGradient(listOf(Color.White.copy(alpha = Alphas.GLASS_HIGHLIGHT_TOP), Color.White.copy(alpha = Alphas.GLASS_HIGHLIGHT_BOTTOM))),
)

@Composable
fun cardColor(): Color {
    val scheme = MaterialTheme.colorScheme
    return when (KhmerTheme.style.cardLook) {
        CardLook.GLASS -> scheme.surfaceContainerLow.copy(alpha = Alphas.GLASS_CARD)
        CardLook.RAISED -> scheme.surfaceContainerLowest
        CardLook.OUTLINED -> scheme.surface
        CardLook.FLAT -> scheme.surfaceContainer
        CardLook.LIQUID -> scheme.surfaceContainerLowest.copy(alpha = Alphas.LIQUID_CARD)
    }
}

@Composable
fun cardBorder(): BorderStroke {
    val scheme = MaterialTheme.colorScheme
    return when (KhmerTheme.style.cardLook) {
        CardLook.GLASS -> BorderStroke(ComponentSizes.BORDER_THIN, scheme.outlineVariant.copy(alpha = Alphas.GLASS_CARD_BORDER))
        CardLook.OUTLINED -> BorderStroke(ComponentSizes.BORDER_OUTLINED, scheme.outline.copy(alpha = Alphas.OUTLINED_CARD_BORDER))
        CardLook.LIQUID -> glassHighlight()
        CardLook.RAISED, CardLook.FLAT -> BorderStroke(0.dp, Color.Transparent)
    }
}

@Composable
fun cardElevation(): CardElevation =
    CardDefaults.cardElevation(defaultElevation = if (KhmerTheme.style.cardLook == CardLook.RAISED) ComponentSizes.RAISED_CARD_ELEVATION else 0.dp)
