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

/**
 * Space the tab bar covers at the bottom of the screen. Screens draw underneath it, so scrolling
 * lists add it to their bottom padding to let their last item scroll clear of the bar.
 */
val LocalBottomBarPadding = compositionLocalOf { 0.dp }

/** Bottom padding for a scrolling list: [extra] plus the space under the tab bar. */
@Composable
fun bottomListPadding(extra: Dp = 24.dp): Dp = extra + LocalBottomBarPadding.current

/**
 * True on phones that can blur the screen behind the floating tab bar on every frame: Android 12+
 * (real-time blur) and either a declared media performance class (flagships) or at least 4 GB of
 * memory and not flagged as a low-RAM device. Measured on a Snapdragon 680 phone with 6 GB, the
 * blurred floating bar kept late frames at about 8% while scrolling, close to the other styles.
 * Older and low-memory phones get nearly solid glass without blur instead.
 */
fun deviceCanBlur(context: Context): Boolean {
    if (Build.VERSION.SDK_INT < Build.VERSION_CODES.S) return false
    if (Build.VERSION.MEDIA_PERFORMANCE_CLASS >= Build.VERSION_CODES.S) return true
    val activityManager = context.getSystemService(ActivityManager::class.java) ?: return false
    if (activityManager.isLowRamDevice) return false
    val memory = ActivityManager.MemoryInfo().also { activityManager.getMemoryInfo(it) }
    return memory.totalMem >= 4L * 1024 * 1024 * 1024 * 95 / 100 // "4 GB" phones report a bit less
}

/**
 * Background of the tab bar and navigation rail when it isn't blurred. Glass styles get a
 * see-through tint (content shows faintly behind, at no extra cost); the others a solid bar.
 */
@Composable
fun barColor(): Color = when (KhmerTheme.style.cardLook) {
    // Outlined and flat styles keep the bar as calm as the page; the others use a tinted bar.
    CardLook.OUTLINED, CardLook.FLAT -> MaterialTheme.colorScheme.surface
    CardLook.GLASS, CardLook.RAISED -> MaterialTheme.colorScheme.surfaceContainer
    // Without blur, content behind would clash with the tab labels, so it barely shows through.
    CardLook.LIQUID -> MaterialTheme.colorScheme.surfaceContainer.copy(alpha = 0.97f)
}

/** Frosted glass for the tab bar on phones that can blur: content behind is blurred and tinted. */
@Composable
fun glassStyle(): HazeStyle {
    val surface = MaterialTheme.colorScheme.surface
    return HazeStyle(
        backgroundColor = surface,
        tint = HazeTint(surface.copy(alpha = 0.55f)),
        blurRadius = 24.dp,
        noiseFactor = 0.04f,
    )
}

/** Light catching the top edge of a pane of glass. */
@Composable
fun glassHighlight(): BorderStroke = BorderStroke(
    1.dp,
    Brush.verticalGradient(listOf(Color.White.copy(alpha = 0.6f), Color.White.copy(alpha = 0.06f))),
)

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
        // Clearly see-through: the background art shows behind every card.
        CardLook.LIQUID -> scheme.surfaceContainerLowest.copy(alpha = 0.55f)
    }
}

/** Card edge for the current style; a zero-width, invisible stroke when the style has none. */
@Composable
fun cardBorder(): BorderStroke {
    val scheme = MaterialTheme.colorScheme
    return when (KhmerTheme.style.cardLook) {
        CardLook.GLASS -> BorderStroke(1.dp, scheme.outlineVariant.copy(alpha = 0.45f))
        CardLook.OUTLINED -> BorderStroke(1.5.dp, scheme.outline.copy(alpha = 0.55f))
        CardLook.LIQUID -> glassHighlight()
        CardLook.RAISED, CardLook.FLAT -> BorderStroke(0.dp, Color.Transparent)
    }
}

/** Card shadow for the current style: only raised cards have one. */
@Composable
fun cardElevation(): CardElevation =
    CardDefaults.cardElevation(defaultElevation = if (KhmerTheme.style.cardLook == CardLook.RAISED) 3.dp else 0.dp)
