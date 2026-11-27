package com.eangly.khmer_calture.ui.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.eangly.khmer_calture.data.model.CulturalItem
import com.eangly.khmer_calture.ui.language.localTitle

/**
 * The item's real photo. While it loads, or if it can't (e.g. offline and not cached yet), the
 * category's colour artwork shows underneath, so there's never an empty grey box.
 * [content] draws on top of the photo (titles, scrims, buttons).
 */
@Composable
fun ItemPhoto(
    item: CulturalItem,
    modifier: Modifier = Modifier,
    fallbackIconSize: Dp = 120.dp,
    content: @Composable BoxScope.() -> Unit = {},
) {
    Box(modifier.clipToBounds()) {
        CategoryArtwork(
            category = item.category,
            watermarkSize = fallbackIconSize,
            modifier = Modifier.fillMaxSize(),
        )
        AsyncImage(
            model = item.imageUrl,
            contentDescription = item.localTitle(),
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize(),
        )
        content()
    }
}
