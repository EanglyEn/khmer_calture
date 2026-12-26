package com.eangly.khmer_calture.ui.components

import androidx.compose.ui.graphics.vector.ImageVector
import com.eangly.khmer_calture.data.model.CultureCategory
import com.eangly.khmer_calture.ui.icons.KhmerIcons
import com.eangly.khmer_calture.ui.theme.KhmerTheme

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
