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

@Composable
fun ItemPhoto(
    item: CulturalItem,
    modifier: Modifier = Modifier,
    fallbackIconSize: Dp = ComponentSizes.ITEM_PHOTO_FALLBACK_ICON,
    content: @Composable BoxScope.() -> Unit = {},
) {
    var photoLoaded by remember(item.imageUrl) { mutableStateOf(false) }
    var artworkHidden by remember(item.imageUrl) { mutableStateOf(false) }
    LaunchedEffect(photoLoaded) {
        if (photoLoaded) {
            delay(Durations.PHOTO_FADE_IN_MILLIS)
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

