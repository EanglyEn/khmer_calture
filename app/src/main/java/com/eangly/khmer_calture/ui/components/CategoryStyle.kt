package com.eangly.khmer_calture.ui.components

import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import com.eangly.khmer_calture.data.model.CultureCategory
import com.eangly.khmer_calture.ui.icons.KhmerIcons

/**
 * Colour and icon for each category, used for artwork, tiles, chips and badges. Text on it is white.
 * Icons are the app's own Khmer-themed set (temple prang, Apsara dancer, clay jar, krama, lotus,
 * rice bowl, roneat xylophone) rather than generic Material symbols.
 */
data class CategoryStyle(val icon: ImageVector, val start: Color, val end: Color) {
    val brush: Brush get() = Brush.linearGradient(listOf(start, end))
}

/**
 * One calm palette for every category (Khmer gold fading to temple bronze), so screens don't turn
 * into a rainbow; categories are told apart by their icons instead.
 */
private val KhmerGold = Color(0xFFB8862B)
private val TempleBronze = Color(0xFF5A3A14)

val CultureCategory.style: CategoryStyle
    get() = CategoryStyle(
        icon = when (this) {
            CultureCategory.ARCHITECTURE -> KhmerIcons.Prang
            CultureCategory.DANCE -> KhmerIcons.Apsara
            CultureCategory.FINE_ARTS -> KhmerIcons.ClayJar
            CultureCategory.CLOTHING -> KhmerIcons.Krama
            CultureCategory.FESTIVALS -> KhmerIcons.Lotus
            CultureCategory.CUISINE -> KhmerIcons.RiceBowl
            CultureCategory.INSTRUMENTS -> KhmerIcons.Roneat
        },
        start = KhmerGold,
        end = TempleBronze,
    )
