package com.eangly.khmer_calture.ui.components

import androidx.compose.ui.graphics.vector.ImageVector
import com.eangly.khmer_calture.data.model.CultureCategory
import com.eangly.khmer_calture.ui.icons.KhmerIcons
import com.eangly.khmer_calture.ui.theme.KhmerTheme

/**
 * Icon for each category, from the app's own Khmer-themed set (temple prang, Apsara dancer, clay
 * jar, krama, lotus, rice bowl, roneat xylophone, Bokator fighter, palm-leaf manuscript, spirit
 * house). Colours come from the chosen colour theme
 * ([KhmerTheme.artwork]), the same for every category, so categories are told apart by icon.
 */
data class CategoryStyle(val icon: ImageVector)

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
            CultureCategory.MARTIAL_ARTS -> KhmerIcons.Fighter
            CultureCategory.LITERATURE -> KhmerIcons.PalmLeaf
            CultureCategory.BELIEFS -> KhmerIcons.SpiritHouse
        },
    )
