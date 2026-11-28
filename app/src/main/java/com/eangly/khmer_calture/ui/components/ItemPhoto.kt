package com.eangly.khmer_calture.ui.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import kotlinx.coroutines.delay
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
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
 * category's colour artwork shows instead, so there's never an empty grey box.
 * [content] draws on top of the photo (titles, scrims, buttons).
 */
@Composable
fun ItemPhoto(
    item: CulturalItem,
    modifier: Modifier = Modifier,
    fallbackIconSize: Dp = 120.dp,
    content: @Composable BoxScope.() -> Unit = {},
) {
    // Once the photo is showing, stop drawing the artwork hidden underneath it: on mid-range
    // phones every hidden layer costs graphics time on each frame while scrolling.
    var photoLoaded by remember(item.imageUrl) { mutableStateOf(false) }
    var artworkHidden by remember(item.imageUrl) { mutableStateOf(false) }
    // Wait for the photo's fade-in to finish before removing the artwork, so nothing flashes.
    LaunchedEffect(photoLoaded) {
        if (photoLoaded) {
            delay(PhotoFadeInMillis)
            artworkHidden = true
        } else {
            artworkHidden = false
        }
    }
    Box(modifier.clipToBounds()) {
        if (!artworkHidden) {
            CategoryArtwork(
                category = item.category,
                watermarkSize = fallbackIconSize,
                modifier = Modifier.fillMaxSize(),
            )
        }
        AsyncImage(
            model = item.imageUrl,
            contentDescription = item.localTitle(),
            contentScale = ContentScale.Crop,
            onSuccess = { photoLoaded = true },
            onError = { photoLoaded = false },
            modifier = Modifier.fillMaxSize(),
        )
        content()
    }
}

/** A little longer than Coil's default crossfade (200 ms), which the app's image loader turns on. */
private const val PhotoFadeInMillis = 250L
