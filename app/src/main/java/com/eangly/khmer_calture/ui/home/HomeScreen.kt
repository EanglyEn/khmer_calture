package com.eangly.khmer_calture.ui.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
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
import androidx.compose.material.icons.rounded.ChevronRight
import androidx.compose.material.icons.rounded.DarkMode
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringArrayResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.eangly.khmer_calture.R
import com.eangly.khmer_calture.data.model.CulturalItem
import com.eangly.khmer_calture.data.model.CultureCategory
import com.eangly.khmer_calture.data.model.FestivalCalendar
import com.eangly.khmer_calture.ui.components.AppLogo
import com.eangly.khmer_calture.ui.components.CategoryArtwork
import com.eangly.khmer_calture.ui.components.FeaturedCard
import com.eangly.khmer_calture.ui.components.ItemPhoto
import com.eangly.khmer_calture.ui.components.SectionHeader
import com.eangly.khmer_calture.ui.components.StatusBarScrim
import com.eangly.khmer_calture.ui.components.style
import com.eangly.khmer_calture.ui.language.LanguagePickerButton
import com.eangly.khmer_calture.ui.language.localName
import com.eangly.khmer_calture.ui.language.localTitle
import com.eangly.khmer_calture.ui.language.otherTitle

@Composable
fun HomeScreen(
    uiState: HomeUiState,
    onSearchClick: () -> Unit,
    onCategoryClick: (CultureCategory) -> Unit,
    onItemClick: (CulturalItem) -> Unit,
    onSeeAllFestivals: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Box(modifier.fillMaxSize()) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.surface),
            contentPadding = PaddingValues(bottom = 24.dp),
        ) {
            item { HomeHeader(totalItems = uiState.totalItems, onSearchClick = onSearchClick) }

            if (uiState.featured.isNotEmpty()) {
                item {
                    SectionHeader(
                        title = stringResource(R.string.featured),
                        subtitle = stringResource(R.string.featured_subtitle),
                        modifier = Modifier.padding(start = 20.dp, end = 8.dp, top = 8.dp, bottom = 8.dp),
                    )
                }
                item {
                    LazyRow(
                        contentPadding = PaddingValues(horizontal = 20.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        items(uiState.featured, key = { it.id }) { item ->
                            FeaturedCard(
                                item = item,
                                onClick = { onItemClick(item) },
                                modifier = Modifier.width(260.dp).height(180.dp),
                            )
                        }
                    }
                }
            }

            item {
                SectionHeader(
                    title = stringResource(R.string.explore_by_category),
                    subtitle = stringResource(R.string.explore_by_category_subtitle),
                    modifier = Modifier.padding(start = 20.dp, end = 8.dp, top = 28.dp, bottom = 8.dp),
                )
            }
            // Two tiles per row. (A grid can't be nested inside a LazyColumn, so rows are built by hand.)
            items(uiState.categories.chunked(2)) { row ->
                Row(
                    modifier = Modifier.padding(horizontal = 20.dp, vertical = 6.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    row.forEach { summary ->
                        CategoryTile(
                            summary = summary,
                            onClick = { onCategoryClick(summary.category) },
                            modifier = Modifier.weight(1f),
                        )
                    }
                    if (row.size == 1) Spacer(Modifier.weight(1f))
                }
            }

            uiState.nextFestival?.let { festival ->
                item {
                    SectionHeader(
                        title = stringResource(R.string.next_festival),
                        subtitle = stringResource(R.string.next_festival_subtitle),
                        actionLabel = stringResource(R.string.all_festivals),
                        onAction = onSeeAllFestivals,
                        modifier = Modifier.padding(start = 20.dp, end = 8.dp, top = 28.dp, bottom = 8.dp),
                    )
                }
                item {
                    NextFestivalCard(
                        festival = festival,
                        onClick = { onItemClick(festival) },
                        modifier = Modifier.padding(horizontal = 20.dp),
                    )
                }
            }

            uiState.factOfTheDay?.let { fact ->
                item {
                    FactOfTheDayCard(
                        fact = fact,
                        onClick = { onItemClick(fact.item) },
                        modifier = Modifier.padding(start = 20.dp, end = 20.dp, top = 28.dp),
                    )
                }
            }
        }
        // Same colour as the header, so it's invisible at rest and covers content when scrolled.
        StatusBarScrim(MaterialTheme.colorScheme.surfaceContainerLow)
    }
}

@Composable
private fun HomeHeader(totalItems: Int, onSearchClick: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                MaterialTheme.colorScheme.surfaceContainerLow,
                RoundedCornerShape(bottomStart = 32.dp, bottomEnd = 32.dp),
            )
            .windowInsetsPadding(WindowInsets.safeDrawing.only(WindowInsetsSides.Top))
            .padding(start = 20.dp, end = 20.dp, top = 16.dp, bottom = 20.dp),
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            AppLogo(size = 52.dp)
            Spacer(Modifier.width(14.dp))
            Column(Modifier.weight(1f)) {
                Text(stringResource(R.string.home_title), style = MaterialTheme.typography.headlineSmall)
                Text(
                    stringResource(R.string.home_title_subtitle),
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.primary,
                )
            }
            LanguagePickerButton()
        }
        Spacer(Modifier.height(14.dp))
        Text(
            stringResource(R.string.home_intro, totalItems),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Spacer(Modifier.height(16.dp))
        // Looks like a search field; opens Explore where the real search lives.
        Surface(
            onClick = onSearchClick,
            shape = CircleShape,
            color = MaterialTheme.colorScheme.surfaceContainerHighest,
            modifier = Modifier.fillMaxWidth().height(52.dp),
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 18.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Icon(Icons.Rounded.Search, contentDescription = null, tint = MaterialTheme.colorScheme.onSurfaceVariant)
                Spacer(Modifier.width(12.dp))
                Text(
                    stringResource(R.string.home_search_hint),
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
    }
}

@Composable
private fun CategoryTile(summary: CategorySummary, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Card(onClick = onClick, shape = RoundedCornerShape(20.dp), modifier = modifier.height(116.dp)) {
        val tileContent: @Composable BoxScope.() -> Unit = {
            // Tinted with the category colour at the bottom so the white text is always readable.
            Box(
                Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            listOf(Color.Black.copy(alpha = 0.15f), summary.category.style.end.copy(alpha = 0.92f))
                        )
                    )
            )
            Icon(
                summary.category.style.icon,
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier.padding(14.dp).size(26.dp),
            )
            Column(modifier = Modifier.align(Alignment.BottomStart).padding(14.dp)) {
                Text(
                    summary.category.localName(),
                    style = MaterialTheme.typography.titleSmall,
                    color = Color.White,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                Text(
                    pluralStringResource(R.plurals.item_count, summary.itemCount, summary.itemCount),
                    style = MaterialTheme.typography.labelMedium,
                    color = Color.White.copy(alpha = 0.85f),
                )
            }
        }
        val cover = summary.cover
        if (cover != null) {
            ItemPhoto(item = cover, fallbackIconSize = 110.dp, modifier = Modifier.fillMaxSize(), content = tileContent)
        } else {
            CategoryArtwork(
                category = summary.category,
                watermarkSize = 110.dp,
                showBadgeIcon = false,
                modifier = Modifier.fillMaxSize(),
                content = tileContent,
            )
        }
    }
}

@Composable
private fun NextFestivalCard(festival: CulturalItem, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Card(
        onClick = onClick,
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.tertiaryContainer),
        modifier = modifier.fillMaxWidth(),
    ) {
        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            DateBadge(festival)
            Spacer(Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    festival.localTitle(),
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onTertiaryContainer,
                )
                Text(
                    festival.otherTitle(),
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onTertiaryContainer.copy(alpha = 0.8f),
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    festival.shortDescription,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onTertiaryContainer,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )
            }
            Icon(Icons.Rounded.ChevronRight, null, tint = MaterialTheme.colorScheme.onTertiaryContainer)
        }
    }
}

/** Calendar-style badge: month on top, days below. Shared with the Festivals screen. */
@Composable
fun DateBadge(festival: CulturalItem, modifier: Modifier = Modifier) {
    val style = festival.category.style
    Column(
        modifier = modifier
            .width(68.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(MaterialTheme.colorScheme.surfaceContainerLowest),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Box(
            Modifier
                .fillMaxWidth()
                .background(style.brush)
                .padding(vertical = 4.dp),
            contentAlignment = Alignment.Center,
        ) {
            Text(
                FestivalCalendar.monthBadge(festival, stringArrayResource(R.array.short_months).toList()),
                style = MaterialTheme.typography.labelMedium,
                color = Color.White,
                maxLines = 1,
            )
        }
        val days = FestivalCalendar.dayBadge(festival)
        if (days != null) {
            Text(
                days,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.padding(vertical = 8.dp),
                maxLines = 1,
            )
        } else {
            // Lunar festivals move every year, so show the moon instead of fixed days.
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(vertical = 9.dp),
            ) {
                Icon(
                    Icons.Rounded.DarkMode,
                    contentDescription = null,
                    tint = style.start,
                    modifier = Modifier.size(14.dp),
                )
                Spacer(Modifier.width(3.dp))
                Text(
                    stringResource(R.string.lunar),
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 1,
                )
            }
        }
    }
}

@Composable
private fun FactOfTheDayCard(fact: FactOfTheDay, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Card(
        onClick = onClick,
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
        modifier = modifier.fillMaxWidth(),
    ) {
        Column(Modifier.padding(20.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    Icons.Rounded.Lightbulb,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(20.dp),
                )
                Spacer(Modifier.width(8.dp))
                Text(
                    stringResource(R.string.did_you_know),
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                )
            }
            Spacer(Modifier.height(10.dp))
            Text(
                fact.fact,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onPrimaryContainer,
            )
            Spacer(Modifier.height(10.dp))
            Text(
                stringResource(R.string.fact_from, fact.item.localTitle()),
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.primary,
            )
        }
    }
}
