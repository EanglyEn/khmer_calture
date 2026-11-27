package com.eangly.khmer_calture.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.platform.LocalContext
import com.eangly.khmer_calture.data.model.ColorTheme

private val DarkColorScheme = darkColorScheme(
    primary = KhmerGoldPrimaryDark,
    onPrimary = KhmerGoldOnPrimaryDark,
    primaryContainer = KhmerGoldContainerDark,
    onPrimaryContainer = KhmerGoldOnContainerDark,
    secondary = TempleBronzeSecondaryDark,
    onSecondary = TempleBronzeOnSecondaryDark,
    secondaryContainer = TempleBronzeContainerDark,
    onSecondaryContainer = TempleBronzeOnContainerDark,
    tertiary = SilkRedTertiaryDark,
    onTertiary = SilkRedOnTertiaryDark,
    tertiaryContainer = SilkRedContainerDark,
    onTertiaryContainer = SilkRedOnContainerDark,
    background = TeakBackgroundDark,
    onBackground = TeakOnBackgroundDark,
    surface = TeakSurfaceDark,
    onSurface = TeakOnSurfaceDark,
    surfaceVariant = TeakSurfaceVariantDark,
    onSurfaceVariant = TeakOnSurfaceVariantDark,
    surfaceTint = KhmerGoldPrimaryDark,
    surfaceDim = TeakSurfaceDimDark,
    surfaceBright = TeakSurfaceBrightDark,
    surfaceContainerLowest = TeakSurfaceContainerLowestDark,
    surfaceContainerLow = TeakSurfaceContainerLowDark,
    surfaceContainer = TeakSurfaceContainerDark,
    surfaceContainerHigh = TeakSurfaceContainerHighDark,
    surfaceContainerHighest = TeakSurfaceContainerHighestDark,
    outline = TeakOutlineDark,
    outlineVariant = TeakOutlineVariantDark,
    inverseSurface = TeakInverseSurfaceDark,
    inverseOnSurface = TeakInverseOnSurfaceDark,
    inversePrimary = KhmerGoldPrimaryLight,
)

private val LightColorScheme = lightColorScheme(
    primary = KhmerGoldPrimaryLight,
    onPrimary = KhmerGoldOnPrimaryLight,
    primaryContainer = KhmerGoldContainerLight,
    onPrimaryContainer = KhmerGoldOnContainerLight,
    secondary = TempleBronzeSecondaryLight,
    onSecondary = TempleBronzeOnSecondaryLight,
    secondaryContainer = TempleBronzeContainerLight,
    onSecondaryContainer = TempleBronzeOnContainerLight,
    tertiary = SilkRedTertiaryLight,
    onTertiary = SilkRedOnTertiaryLight,
    tertiaryContainer = SilkRedContainerLight,
    onTertiaryContainer = SilkRedOnContainerLight,
    background = TeakBackgroundLight,
    onBackground = TeakOnBackgroundLight,
    surface = TeakSurfaceLight,
    onSurface = TeakOnSurfaceLight,
    surfaceVariant = TeakSurfaceVariantLight,
    onSurfaceVariant = TeakOnSurfaceVariantLight,
    surfaceTint = KhmerGoldPrimaryLight,
    surfaceDim = TeakSurfaceDimLight,
    surfaceBright = TeakSurfaceBrightLight,
    surfaceContainerLowest = TeakSurfaceContainerLowestLight,
    surfaceContainerLow = TeakSurfaceContainerLowLight,
    surfaceContainer = TeakSurfaceContainerLight,
    surfaceContainerHigh = TeakSurfaceContainerHighLight,
    surfaceContainerHighest = TeakSurfaceContainerHighestLight,
    outline = TeakOutlineLight,
    outlineVariant = TeakOutlineVariantLight,
    inverseSurface = TeakInverseSurfaceLight,
    inverseOnSurface = TeakInverseOnSurfaceLight,
    inversePrimary = KhmerGoldPrimaryDark,
)

@Composable
fun KhmerCultureTheme(
    colorTheme: ColorTheme = ColorTheme.Default,
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Off by default: wallpaper-based colours would replace the app's chosen colour theme.
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> DarkColorScheme.withAccent(colorTheme, dark = true)
        else -> LightColorScheme.withAccent(colorTheme, dark = false)
    }

    CompositionLocalProvider(LocalArtworkColors provides artworkColorsFor(colorTheme)) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = Typography,
            content = content
        )
    }
}
