package com.eangly.khmer_calture.ui.components

import android.content.res.Configuration
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Search
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.eangly.khmer_calture.data.model.CultureCategory
import com.eangly.khmer_calture.ui.preview.PreviewData
import com.eangly.khmer_calture.ui.preview.PreviewSurface

@Preview(name = "Light", showBackground = true)
@Preview(name = "Dark", showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun AppLogoPreview() = PreviewSurface {
    Box(Modifier.padding(Spacing.XL)) { AppLogo(size = 96.dp) }
}

@Preview(name = "Light", showBackground = true)
@Preview(name = "Dark", showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun SectionHeaderPreview() = PreviewSurface {
    SectionHeader(
        title = "Temples",
        subtitle = "ប្រាសាទ",
        actionLabel = "See all",
        onAction = {},
        modifier = Modifier.padding(Spacing.XL),
    )
}

@Preview(name = "Light", showBackground = true)
@Preview(name = "Dark", showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun EmptyStatePreview() = PreviewSurface {
    EmptyState(
        icon = Icons.Rounded.Search,
        title = "No results",
        message = "Try a different word or browse a category.",
        actionLabel = "Clear search",
        onAction = {},
    )
}

@Preview(name = "Light", showBackground = true)
@Preview(name = "Dark", showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun CategoryArtworkPreview() = PreviewSurface {
    Row(Modifier.padding(Spacing.XL), horizontalArrangement = Arrangement.spacedBy(Spacing.L)) {
        CultureCategory.entries.take(3).forEach { category ->
            CategoryArtwork(category = category, modifier = Modifier.size(120.dp))
        }
    }
}

@Preview(name = "Light", showBackground = true)
@Preview(name = "Dark", showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun ItemRowPreview() = PreviewSurface {
    Column(Modifier.padding(Spacing.XL), verticalArrangement = Arrangement.spacedBy(Spacing.L)) {
        ItemRow(item = PreviewData.item, onClick = {})
        ItemRow(item = PreviewData.items.last(), onClick = {}, selected = true)
    }
}

@Preview(name = "Light", showBackground = true)
@Preview(name = "Dark", showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun FeaturedCardPreview() = PreviewSurface {
    FeaturedCard(
        item = PreviewData.item,
        onClick = {},
        modifier = Modifier.padding(Spacing.XL).fillMaxWidth().height(220.dp),
    )
}

@Preview(name = "Light", showBackground = true)
@Preview(name = "Dark", showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun CompactItemCardPreview() = PreviewSurface {
    Row(Modifier.padding(Spacing.XL), horizontalArrangement = Arrangement.spacedBy(Spacing.L)) {
        PreviewData.items.forEach { CompactItemCard(item = it, onClick = {}) }
    }
}

@Preview(name = "Light", showBackground = true)
@Preview(name = "Dark", showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun ScreenTopBarPreview() = PreviewSurface {
    ScreenTopBar(title = "Phrasebook", subtitle = "សៀវភៅឃ្លា", onBack = {})
}

@Preview(name = "Light", showBackground = true)
@Preview(name = "Dark", showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun SkeletonPreview() = PreviewSurface {
    SkeletonPulse(Modifier.padding(Spacing.XL)) {
        Column(verticalArrangement = Arrangement.spacedBy(Spacing.M)) {
            SkeletonBox(Modifier.fillMaxWidth().height(140.dp), SkeletonCorner.LARGE)
            SkeletonLine(Modifier.width(200.dp))
            SkeletonLine(Modifier.width(140.dp))
        }
    }
}

@Preview(name = "Light", showBackground = true)
@Preview(name = "Dark", showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun KhmerBackgroundPreview() = PreviewSurface {
    Box(Modifier.size(width = 320.dp, height = 480.dp)) { KhmerBackground() }
}
