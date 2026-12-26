package com.eangly.khmer_calture.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.LocationOn
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.eangly.khmer_calture.data.model.CulturalItem
import com.eangly.khmer_calture.ui.language.localTitle
import com.eangly.khmer_calture.ui.language.localShortDescription
import com.eangly.khmer_calture.ui.language.otherTitle
import com.eangly.khmer_calture.ui.language.shortNameRes

@Composable
fun ItemRow(
    item: CulturalItem,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    selected: Boolean = false,
    trailing: @Composable (() -> Unit)? = null,
) {
    Card(
        onClick = onClick,
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(
            containerColor = if (selected) MaterialTheme.colorScheme.primaryContainer
            else cardColor(),
        ),
        border = cardBorder(),
        elevation = cardElevation(),
        modifier = modifier.fillMaxWidth(),
    ) {
        Row(modifier = Modifier.padding(Spacing.L), verticalAlignment = Alignment.CenterVertically) {
            ItemPhoto(
                item = item,
                fallbackIconSize = ComponentSizes.ITEM_ROW_FALLBACK_ICON,
                modifier = Modifier.size(ComponentSizes.ITEM_ROW_PHOTO).clip(MaterialTheme.shapes.medium),
            )
            Spacer(Modifier.width(Spacing.ITEM_ROW_GAP))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    item.localTitle(),
                    style = MaterialTheme.typography.titleMedium,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                Text(
                    item.otherTitle(),
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                Spacer(Modifier.height(Spacing.XS))
                Text(
                    item.localShortDescription(),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )
                item.location?.let { location ->
                    Spacer(Modifier.height(Spacing.S))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            Icons.Rounded.LocationOn,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.secondary,
                            modifier = Modifier.size(ComponentSizes.LOCATION_ICON),
                        )
                        Spacer(Modifier.width(Spacing.XXS))
                        Text(
                            location.province,
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.secondary,
                            maxLines = 1,
                        )
                    }
                }
            }
            if (trailing != null) trailing()
        }
    }
}

@Composable
fun FeaturedCard(
    item: CulturalItem,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Card(
        onClick = onClick,
        shape = MaterialTheme.shapes.extraLarge,
        colors = CardDefaults.cardColors(containerColor = Color.Transparent),
        modifier = modifier,
    ) {
        ItemPhoto(
            item = item,
            fallbackIconSize = ComponentSizes.FEATURED_FALLBACK_ICON,
            modifier = Modifier.fillMaxSize(),
        ) {
            Column(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .fillMaxWidth()
                    .background(Brush.verticalGradient(listOf(Color.Transparent, Color.Black.copy(alpha = Alphas.FEATURED_SCRIM))))
                    .padding(start = Spacing.XL, end = Spacing.XL, top = Spacing.FEATURED_TEXT_TOP, bottom = Spacing.XL),
                verticalArrangement = Arrangement.spacedBy(Spacing.XXS),
            ) {
                Text(
                    stringResource(item.category.shortNameRes).uppercase(),
                    style = MaterialTheme.typography.labelSmall,
                    color = Color.White.copy(alpha = Alphas.FEATURED_CATEGORY),
                )
                Text(
                    item.localTitle(),
                    style = MaterialTheme.typography.titleLarge,
                    color = Color.White,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                Text(
                    item.otherTitle(),
                    style = MaterialTheme.typography.labelLarge,
                    color = Color.White.copy(alpha = Alphas.FEATURED_SUBTITLE),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }
        }
    }
}

@Composable
fun CompactItemCard(
    item: CulturalItem,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Card(
        onClick = onClick,
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(containerColor = cardColor()),
        border = cardBorder(),
        elevation = cardElevation(),
        modifier = modifier.width(ComponentSizes.COMPACT_CARD_WIDTH),
    ) {
        ItemPhoto(
            item = item,
            fallbackIconSize = ComponentSizes.COMPACT_CARD_FALLBACK_ICON,
            modifier = Modifier.fillMaxWidth().height(ComponentSizes.COMPACT_CARD_PHOTO_HEIGHT),
        )
        Column(Modifier.padding(Spacing.L)) {
            Text(item.localTitle(), style = MaterialTheme.typography.titleSmall, maxLines = 1, overflow = TextOverflow.Ellipsis)
            Text(
                item.otherTitle(),
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.primary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}
