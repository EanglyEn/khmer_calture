package com.eangly.khmer_calture.ui.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Castle
import androidx.compose.material.icons.rounded.Celebration
import androidx.compose.material.icons.rounded.Checkroom
import androidx.compose.material.icons.rounded.MusicNote
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material.icons.rounded.Restaurant
import androidx.compose.material.icons.rounded.TheaterComedy
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import com.eangly.khmer_calture.data.model.CultureCategory

/** Colour and icon for each category, used for artwork, tiles and badges. Text on it is white. */
data class CategoryStyle(val icon: ImageVector, val start: Color, val end: Color) {
    val brush: Brush get() = Brush.linearGradient(listOf(start, end))
}

val CultureCategory.style: CategoryStyle
    get() = when (this) {
        CultureCategory.ARCHITECTURE -> CategoryStyle(Icons.Rounded.Castle, Color(0xFFB7811E), Color(0xFF6B3F0E))
        CultureCategory.DANCE -> CategoryStyle(Icons.Rounded.TheaterComedy, Color(0xFFB3404F), Color(0xFF651424))
        CultureCategory.FINE_ARTS -> CategoryStyle(Icons.Rounded.Palette, Color(0xFF2F8277), Color(0xFF14453F))
        CultureCategory.CLOTHING -> CategoryStyle(Icons.Rounded.Checkroom, Color(0xFF8A4A9C), Color(0xFF451D57))
        CultureCategory.FESTIVALS -> CategoryStyle(Icons.Rounded.Celebration, Color(0xFFD8731E), Color(0xFF8E340B))
        CultureCategory.CUISINE -> CategoryStyle(Icons.Rounded.Restaurant, Color(0xFF5E8F2C), Color(0xFF2B4F12))
        CultureCategory.INSTRUMENTS -> CategoryStyle(Icons.Rounded.MusicNote, Color(0xFF4562A3), Color(0xFF1E2C5A))
    }

/** Short label for chips, e.g. "Architecture" instead of "Architectural Wonders". */
val CultureCategory.shortName: String
    get() = when (this) {
        CultureCategory.ARCHITECTURE -> "Temples"
        CultureCategory.DANCE -> "Dance"
        CultureCategory.FINE_ARTS -> "Arts & Crafts"
        CultureCategory.CLOTHING -> "Clothing"
        CultureCategory.FESTIVALS -> "Festivals"
        CultureCategory.CUISINE -> "Food"
        CultureCategory.INSTRUMENTS -> "Music"
    }
