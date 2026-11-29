package com.eangly.khmer_calture.ui.festivals

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.EventBusy
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.eangly.khmer_calture.R
import com.eangly.khmer_calture.data.model.CategoryDetails
import com.eangly.khmer_calture.data.model.CulturalItem
import com.eangly.khmer_calture.ui.components.EmptyState
import com.eangly.khmer_calture.ui.components.bottomListPadding
import com.eangly.khmer_calture.ui.components.cardBorder
import com.eangly.khmer_calture.ui.components.cardColor
import com.eangly.khmer_calture.ui.components.cardElevation
import com.eangly.khmer_calture.ui.home.DateBadge
import com.eangly.khmer_calture.ui.language.localTitle
import com.eangly.khmer_calture.ui.language.localShortDescription
import com.eangly.khmer_calture.ui.language.otherTitle
import com.eangly.khmer_calture.ui.language.seasonLabelRes

@Composable
fun FestivalsScreen(
    uiState: FestivalsUiState,
    onSeasonSelect: (String?) -> Unit,
    onFestivalClick: (CulturalItem) -> Unit,
    modifier: Modifier = Modifier,
    selectedItemId: String? = null,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .windowInsetsPadding(WindowInsets.safeDrawing.only(WindowInsetsSides.Top)),
    ) {
        Column(Modifier.padding(start = 20.dp, end = 20.dp, top = 16.dp)) {
            Text(stringResource(R.string.festivals_title), style = MaterialTheme.typography.headlineMedium)
            Text(stringResource(R.string.festivals_subtitle), style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.primary)
            Spacer(Modifier.height(4.dp))
            Text(
                stringResource(R.string.festivals_intro),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }

        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            items(uiState.availableSeasons) { season ->
                val isAll = season == FestivalsUiState.ALL_SEASONS
                FilterChip(
                    selected = if (isAll) uiState.selectedFilterSeason == null else uiState.selectedFilterSeason == season,
                    onClick = { onSeasonSelect(season) },
                    label = { Text(stringResource(seasonLabelRes(season))) },
                )
            }
        }

        if (!uiState.isLoading && uiState.festivals.isEmpty()) {
            EmptyState(
                icon = Icons.Rounded.EventBusy,
                title = stringResource(R.string.no_festivals_title),
                message = stringResource(R.string.no_festivals_message),
                actionLabel = stringResource(R.string.show_all),
                onAction = { onSeasonSelect(FestivalsUiState.ALL_SEASONS) },
            )
        } else {
            LazyColumn(
                contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = bottomListPadding()),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxSize(),
            ) {
                items(uiState.festivals, key = { it.id }) { festival ->
                    FestivalCard(
                        item = festival,
                        isNext = festival.id == uiState.nextFestival?.id,
                        isSelected = festival.id == selectedItemId,
                        onClick = { onFestivalClick(festival) },
                        modifier = Modifier.animateItem(),
                    )
                }
            }
        }
    }
}

@Composable
private fun FestivalCard(
    item: CulturalItem,
    isNext: Boolean,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val details = item.details as? CategoryDetails.Festivals
    Card(
        onClick = onClick,
        shape = MaterialTheme.shapes.extraLarge,
        colors = CardDefaults.cardColors(
            containerColor = when {
                isSelected -> MaterialTheme.colorScheme.primaryContainer
                else -> cardColor()
            }
        ),
        border = if (isNext) BorderStroke(1.5.dp, MaterialTheme.colorScheme.primary) else cardBorder(),
        elevation = cardElevation(),
        modifier = modifier.fillMaxWidth(),
    ) {
        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.Top) {
            DateBadge(item)
            Spacer(Modifier.width(16.dp))
            Column(Modifier.weight(1f)) {
                if (isNext) {
                    Text(
                        stringResource(R.string.coming_up_next),
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.padding(bottom = 2.dp),
                    )
                }
                Text(item.localTitle(), style = MaterialTheme.typography.titleMedium)
                Text(item.otherTitle(), style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
                Spacer(Modifier.height(6.dp))
                Text(
                    item.localShortDescription(),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 3,
                    overflow = TextOverflow.Ellipsis,
                )
                if (details != null) {
                    Spacer(Modifier.height(10.dp))
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .clip(CircleShape)
                            .background(MaterialTheme.colorScheme.surfaceContainerHighest)
                            .padding(horizontal = 10.dp, vertical = 4.dp),
                    ) {
                        Icon(Icons.Rounded.Schedule, null, modifier = Modifier.size(14.dp))
                        Spacer(Modifier.width(4.dp))
                        Text(
                            pluralStringResource(R.plurals.day_count, details.durationDays, details.durationDays),
                            style = MaterialTheme.typography.labelMedium,
                        )
                    }
                }
            }
        }
    }
}
