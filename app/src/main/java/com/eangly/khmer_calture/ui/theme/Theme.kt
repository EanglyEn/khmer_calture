package com.eangly.khmer_calture.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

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
    onSurfaceVariant = TeakOnSurfaceVariantDark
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
    onSurfaceVariant = TeakOnSurfaceVariantLight
)

@Composable
fun KhmerCultureTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}

@Composable
fun Khmer_caltureTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit
) {
    KhmerCultureTheme(
        darkTheme = darkTheme,
        dynamicColor = dynamicColor,
        content = content
    )
}
