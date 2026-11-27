package com.eangly.khmer_calture.ui.theme

import androidx.compose.material3.ColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import com.eangly.khmer_calture.data.model.ColorTheme

/**
 * Accent colours for one colour theme, in light and dark variants. Backgrounds and text stay the
 * warm Khmer neutrals for every theme; only the accent changes, so the app stays one calm colour.
 */
@Immutable
private data class Accent(
    val primary: Color,
    val onPrimary: Color,
    val primaryContainer: Color,
    val onPrimaryContainer: Color,
    val secondary: Color,
    val onSecondary: Color,
    val secondaryContainer: Color,
    val onSecondaryContainer: Color,
)

private data class ThemeAccents(val light: Accent, val dark: Accent, val artwork: ArtworkColors)

private val accents = mapOf(
    ColorTheme.KHMER_GOLD to ThemeAccents(
        light = Accent(
            KhmerGoldPrimaryLight, KhmerGoldOnPrimaryLight, KhmerGoldContainerLight, KhmerGoldOnContainerLight,
            TempleBronzeSecondaryLight, TempleBronzeOnSecondaryLight, TempleBronzeContainerLight, TempleBronzeOnContainerLight,
        ),
        dark = Accent(
            KhmerGoldPrimaryDark, KhmerGoldOnPrimaryDark, KhmerGoldContainerDark, KhmerGoldOnContainerDark,
            TempleBronzeSecondaryDark, TempleBronzeOnSecondaryDark, TempleBronzeContainerDark, TempleBronzeOnContainerDark,
        ),
        artwork = ArtworkColors(Color(0xFFB8862B), Color(0xFF5A3A14)),
    ),
    ColorTheme.SILK_RED to ThemeAccents(
        light = Accent(
            Color(0xFFA23B3B), Color(0xFFFFFFFF), Color(0xFFFFDAD7), Color(0xFF410006),
            Color(0xFF775654), Color(0xFFFFFFFF), Color(0xFFFFDAD7), Color(0xFF2C1513),
        ),
        dark = Accent(
            Color(0xFFFFB3AE), Color(0xFF5F1415), Color(0xFF812829), Color(0xFFFFDAD7),
            Color(0xFFE7BDB9), Color(0xFF442927), Color(0xFF5D3F3D), Color(0xFFFFDAD7),
        ),
        artwork = ArtworkColors(Color(0xFFAA3A44), Color(0xFF5A1720)),
    ),
    ColorTheme.MEKONG_BLUE to ThemeAccents(
        light = Accent(
            Color(0xFF2D6197), Color(0xFFFFFFFF), Color(0xFFD2E4FF), Color(0xFF001C37),
            Color(0xFF535F70), Color(0xFFFFFFFF), Color(0xFFD7E3F7), Color(0xFF101C2B),
        ),
        dark = Accent(
            Color(0xFFA0CAFF), Color(0xFF003259), Color(0xFF07497D), Color(0xFFD2E4FF),
            Color(0xFFBBC7DB), Color(0xFF253140), Color(0xFF3C4858), Color(0xFFD7E3F7),
        ),
        artwork = ArtworkColors(Color(0xFF3A6EA5), Color(0xFF1B3558)),
    ),
    ColorTheme.EMERALD_GREEN to ThemeAccents(
        light = Accent(
            Color(0xFF1E6B4D), Color(0xFFFFFFFF), Color(0xFFA8F2CC), Color(0xFF002114),
            Color(0xFF4D6357), Color(0xFFFFFFFF), Color(0xFFCFE9D9), Color(0xFF0A1F15),
        ),
        dark = Accent(
            Color(0xFF8CD5B1), Color(0xFF003825), Color(0xFF005138), Color(0xFFA8F2CC),
            Color(0xFFB3CCBE), Color(0xFF1F352A), Color(0xFF354B40), Color(0xFFCFE9D9),
        ),
        artwork = ArtworkColors(Color(0xFF2F8A66), Color(0xFF14432F)),
    ),
)

/** Applies [theme]'s accent to a base (warm neutral) colour scheme. */
internal fun ColorScheme.withAccent(theme: ColorTheme, dark: Boolean): ColorScheme {
    val a = accents.getValue(theme).let { if (dark) it.dark else it.light }
    val other = accents.getValue(theme).let { if (dark) it.light else it.dark }
    return copy(
        primary = a.primary,
        onPrimary = a.onPrimary,
        primaryContainer = a.primaryContainer,
        onPrimaryContainer = a.onPrimaryContainer,
        inversePrimary = other.primary,
        secondary = a.secondary,
        onSecondary = a.onSecondary,
        secondaryContainer = a.secondaryContainer,
        onSecondaryContainer = a.onSecondaryContainer,
        surfaceTint = a.primary,
    )
}

/** Colours for category artwork, tiles and date badges (white text sits on them). */
@Immutable
data class ArtworkColors(val start: Color, val end: Color) {
    val brush: Brush get() = Brush.linearGradient(listOf(start, end))
}

internal fun artworkColorsFor(theme: ColorTheme): ArtworkColors = accents.getValue(theme).artwork

/** The swatch shown for [theme] in Settings. */
fun swatchColor(theme: ColorTheme): Color = accents.getValue(theme).light.primary

internal val LocalArtworkColors = staticCompositionLocalOf { artworkColorsFor(ColorTheme.Default) }

/** Theme values beyond Material's colour scheme. */
object KhmerTheme {
    val artwork: ArtworkColors
        @Composable @ReadOnlyComposable get() = LocalArtworkColors.current
}
