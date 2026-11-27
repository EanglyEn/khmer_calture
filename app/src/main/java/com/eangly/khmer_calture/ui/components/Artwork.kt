package com.eangly.khmer_calture.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.layout
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.eangly.khmer_calture.data.model.CultureCategory
import com.eangly.khmer_calture.ui.theme.KhmerTheme

/**
 * Placeholder artwork until real photos are added: the category's colour gradient with a large,
 * faded icon bleeding off the corner and a small solid icon. [content] draws on top (e.g. titles).
 */
@Composable
fun CategoryArtwork(
    category: CultureCategory,
    modifier: Modifier = Modifier,
    watermarkSize: Dp = 140.dp,
    showBadgeIcon: Boolean = true,
    content: @Composable BoxScope.() -> Unit = {},
) {
    val style = category.style
    Box(modifier = modifier.clipToBounds().background(KhmerTheme.artwork.brush)) {
        Icon(
            imageVector = style.icon,
            contentDescription = null,
            tint = Color.White.copy(alpha = 0.16f),
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .size(watermarkSize)
                .layout { measurable, constraints ->
                    // Push the watermark ~25% past the bottom-right edge.
                    val placeable = measurable.measure(constraints)
                    layout(placeable.width, placeable.height) {
                        placeable.place(placeable.width / 4, placeable.height / 4)
                    }
                }
                .rotate(-12f)
        )
        if (showBadgeIcon) {
            Icon(
                imageVector = style.icon,
                contentDescription = null,
                tint = Color.White.copy(alpha = 0.92f),
                modifier = Modifier
                    .align(Alignment.Center)
                    .size(watermarkSize * 0.32f)
            )
        }
        content()
    }
}
