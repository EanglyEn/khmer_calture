package com.eangly.khmer_calture.ui.share

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import com.eangly.khmer_calture.data.model.CulturalItem
import com.eangly.khmer_calture.ui.preview.PreviewData
import com.eangly.khmer_calture.ui.preview.PreviewSurface

private const val PREVIEW_PHOTO = "photos/angkor_wat.webp"

@Composable
private fun ShareCardImage(item: CulturalItem, khmer: Boolean) {
    val context = LocalContext.current
    val accent = MaterialTheme.colorScheme.primary.toArgb()
    val card = remember(item, khmer, accent) {
        ShareCard.draw(context, item, previewPhoto(context), khmer, accent).asImageBitmap()
    }
    Image(
        bitmap = card,
        contentDescription = item.title,
        contentScale = ContentScale.FillWidth,
        modifier = Modifier.fillMaxWidth(),
    )
}

private fun previewPhoto(context: Context): Bitmap? =
    runCatching { context.assets.open(PREVIEW_PHOTO).use(BitmapFactory::decodeStream) }.getOrNull()

@Preview(name = "English", widthDp = 360, heightDp = 450)
@Composable
private fun ShareCardEnglishPreview() = PreviewSurface {
    ShareCardImage(PreviewData.item, khmer = false)
}

@Preview(name = "Khmer", widthDp = 360, heightDp = 450, locale = "km")
@Composable
private fun ShareCardKhmerPreview() = PreviewSurface {
    ShareCardImage(PreviewData.item, khmer = true)
}
