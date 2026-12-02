package com.eangly.khmer_calture.ui.home

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ChevronRight
import androidx.compose.material.icons.rounded.DarkMode
import androidx.compose.material.icons.rounded.LibraryMusic
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.Map
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Translate
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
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
import com.eangly.khmer_calture.ui.components.CompactItemCard
import com.eangly.khmer_calture.ui.components.FeaturedCard
import com.eangly.khmer_calture.ui.components.ItemPhoto
import com.eangly.khmer_calture.ui.components.LightStatusBarIcons
import com.eangly.khmer_calture.ui.components.SectionHeader
import com.eangly.khmer_calture.ui.components.StatusBarScrim
import com.eangly.khmer_calture.ui.components.backgroundTopColor
import com.eangly.khmer_calture.ui.components.bottomListPadding
import com.eangly.khmer_calture.ui.components.cardBorder
import com.eangly.khmer_calture.ui.components.cardColor
import com.eangly.khmer_calture.ui.components.cardElevation
import com.eangly.khmer_calture.ui.components.patternBrush
import com.eangly.khmer_calture.ui.components.style
import com.eangly.khmer_calture.ui.language.localFunFacts
import com.eangly.khmer_calture.ui.language.localName
import com.eangly.khmer_calture.ui.language.localShortDescription
import com.eangly.khmer_calture.ui.language.localTitle
import com.eangly.khmer_calture.ui.language.otherTitle
import com.eangly.khmer_calture.ui.navigation.Route
import com.eangly.khmer_calture.ui.settings.SettingsButton
import com.eangly.khmer_calture.ui.theme.HomeHeaderLook
import com.eangly.khmer_calture.ui.theme.KhmerTheme
import com.eangly.khmer_calture.ui.theme.style

@Composable
fun HomeScreen(
    uiState: HomeUiState,
    onSearchClick: () -> Unit,
    onCategoryClick: (CultureCategory) -> Unit,
    onItemClick: (CulturalItem) -> Unit,
    onSeeAllFestivals: () -> Unit,
    /** Opens a full screen: About, Quiz, Map, Phrasebook or Songs. */
    onOpenScreen: (Route) -> Unit = {},
    modifier: Modifier = Modifier,
) {
    val listState = rememberLazyListState()
    // The photo and banner headers are dark at the top: light status-bar icons until they scroll away.
    val headerScrolledAway by remember { derivedStateOf { listState.firstVisibleItemIndex > 0 } }
    // The header is scrolled a little: its text would slide under the clock and status icons.
    val headerPartlyScrolled by remember {
        derivedStateOf { listState.firstVisibleItemIndex == 0 && listState.firstVisibleItemScrollOffset > 0 }
    }
    val darkHeader = KhmerTheme.style.homeHeader != HomeHeaderLook.PLAIN
    if (!headerScrolledAway && darkHeader) LightStatusBarIcons()

    Box(modifier.fillMaxSize()) {
        LazyColumn(
            state = listState,
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(bottom = bottomListPadding()),
        ) {
            item {
                HomeHeader(
                    hero = uiState.hero,
                    totalItems = uiState.totalItems,
                    onSearchClick = onSearchClick,
                    onOpenAbout = { onOpenScreen(Route.About) },
                )
            }

            // Pick up where you left off: the pages opened most recently.
            if (uiState.recent.isNotEmpty()) {
                item {
                    SectionHeader(
                        title = stringResource(R.string.recently_viewed),
                        subtitle = stringResource(R.string.recently_viewed_subtitle),
                        modifier = Modifier.padding(start = 20.dp, end = 8.dp, top = 8.dp, bottom = 8.dp),
                    )
                }
                item {
                    LazyRow(
                        contentPadding = PaddingValues(horizontal = 20.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        items(uiState.recent, key = { "recent_${it.id}" }) { item ->
                            CompactItemCard(item, onClick = { onItemClick(item) })
                        }
                    }
                }
            }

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

            // Shortcuts to the learning screens.
            item {
                SectionHeader(
                    title = stringResource(R.string.more_to_discover),
                    subtitle = stringResource(R.string.more_to_discover_subtitle),
                    modifier = Modifier.padding(start = 20.dp, end = 8.dp, top = 28.dp, bottom = 8.dp),
                )
            }
            item {
                Column(
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier.padding(horizontal = 20.dp),
                ) {
                    ShortcutCard(Icons.Rounded.Quiz, stringResource(R.string.quiz_title), stringResource(R.string.quiz_teaser)) {
                        onOpenScreen(Route.Quiz)
                    }
                    ShortcutCard(Icons.Rounded.Map, stringResource(R.string.map_title), stringResource(R.string.map_teaser)) {
                        onOpenScreen(Route.Map)
                    }
                    ShortcutCard(Icons.Rounded.Translate, stringResource(R.string.phrasebook_title), stringResource(R.string.phrasebook_teaser)) {
                        onOpenScreen(Route.Phrasebook)
                    }
                    ShortcutCard(Icons.Rounded.LibraryMusic, stringResource(R.string.songs_title), stringResource(R.string.songs_teaser)) {
                        onOpenScreen(Route.Songs())
                    }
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
        // Over the dark photo or banner, a dark strip keeps the white status icons readable while
        // the header text scrolls underneath; once the header is gone, a light bar takes over.
        StatusBarScrim(Color.Black.copy(alpha = 0.75f), visible = darkHeader && headerPartlyScrolled)
        StatusBarScrim(
            MaterialTheme.colorScheme.surface.copy(alpha = 0.92f),
            visible = headerScrolledAway || (!darkHeader && headerPartlyScrolled),
        )
    }
}

/**
 * The top of Home, in the style's look ([HomeHeaderLook]): the Angkor Wat photo, a patterned
 * colour banner, or plain. Each has the title, settings button, intro and a search bar.
 */
@Composable
private fun HomeHeader(hero: CulturalItem?, totalItems: Int, onSearchClick: () -> Unit, onOpenAbout: () -> Unit) {
    val look = KhmerTheme.style.homeHeader
    val onDark = look != HomeHeaderLook.PLAIN
    val contentColor = if (onDark) Color.White else MaterialTheme.colorScheme.onSurface
    val fadeTo = backgroundTopColor()
    Box(Modifier.fillMaxWidth()) {
        when (look) {
            HomeHeaderLook.PHOTO -> {
                if (hero != null) {
                    ItemPhoto(item = hero, fallbackIconSize = 220.dp, modifier = Modifier.matchParentSize())
                }
                // Darkens the photo at the top (status bar, text) and fades into the page background.
                Box(
                    Modifier
                        .matchParentSize()
                        .background(
                            Brush.verticalGradient(
                                0f to Color.Black.copy(alpha = 0.55f),
                                0.35f to Color.Black.copy(alpha = 0.25f),
                                0.72f to Color.Black.copy(alpha = 0.45f),
                                0.86f to fadeTo.copy(alpha = 0.6f),
                                1f to fadeTo,
                            )
                        )
                )
            }
            HomeHeaderLook.BANNER -> {
                // The colour theme's gradient with the style's pattern woven in, rounded at the bottom.
                val artwork = KhmerTheme.artwork
                val art = KhmerTheme.style.background
                val corner = KhmerTheme.style.cornerLarge
                Box(
                    Modifier
                        .matchParentSize()
                        .clip(RoundedCornerShape(bottomStart = corner, bottomEnd = corner))
                        .background(Brush.linearGradient(listOf(artwork.start, artwork.end)))
                        .drawWithCache {
                            val pattern = patternBrush(art, this, Color.White.copy(alpha = 0.14f))
                            onDrawBehind { drawRect(pattern) }
                        }
                )
            }
            HomeHeaderLook.PLAIN -> Unit
        }
        CompositionLocalProvider(LocalContentColor provides contentColor) {
            Column(
                Modifier
                    .fillMaxWidth()
                    .windowInsetsPadding(WindowInsets.safeDrawing.only(WindowInsetsSides.Top))
                    .padding(
                        start = 20.dp,
                        end = 8.dp,
                        top = 12.dp,
                        bottom = when (look) {
                            HomeHeaderLook.PHOTO -> 72.dp
                            HomeHeaderLook.BANNER -> 28.dp
                            HomeHeaderLook.PLAIN -> 12.dp
                        },
                    ),
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    AppLogo(size = 48.dp)
                    Spacer(Modifier.width(12.dp))
                    Column(Modifier.weight(1f)) {
                        Text(stringResource(R.string.home_title), style = MaterialTheme.typography.headlineSmall)
                        Text(
                            stringResource(R.string.home_title_subtitle),
                            style = MaterialTheme.typography.titleSmall,
                            color = if (onDark) Color.White.copy(alpha = 0.85f) else MaterialTheme.colorScheme.primary,
                        )
                    }
                    SettingsButton(onOpenAbout = onOpenAbout)
                }
                Spacer(Modifier.height(36.dp))
                Text(
                    stringResource(R.string.home_intro, totalItems),
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.padding(end = 12.dp),
                )
                Spacer(Modifier.height(18.dp))
                // Looks like a search field; opens Explore where the real search lives.
                Surface(
                    onClick = onSearchClick,
                    shape = MaterialTheme.shapes.extraLarge,
                    color = if (onDark) Color.White.copy(alpha = 0.2f) else MaterialTheme.colorScheme.surfaceContainerHigh,
                    contentColor = contentColor,
                    border = if (onDark) BorderStroke(1.dp, Color.White.copy(alpha = 0.4f)) else null,
                    modifier = Modifier
                        .padding(end = 12.dp)
                        .fillMaxWidth()
                        .height(52.dp),
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 18.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Icon(Icons.Rounded.Search, contentDescription = null)
                        Spacer(Modifier.width(12.dp))
                        Text(
                            stringResource(R.string.home_search_hint),
                            style = MaterialTheme.typography.bodyLarge,
                            color = contentColor.copy(alpha = if (onDark) 0.9f else 0.7f),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                    }
                }
                // Photo credit, only when the photo is shown (required by its licence).
                hero?.imageCredit?.takeIf { look == HomeHeaderLook.PHOTO }?.let { credit ->
                    Spacer(Modifier.height(8.dp))
                    Text(
                        stringResource(R.string.photo_credit, credit.author, credit.license),
                        style = MaterialTheme.typography.labelSmall,
                        color = Color.White.copy(alpha = 0.7f),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.padding(start = 4.dp, end = 12.dp),
                    )
                }
            }
        }
    }
}

@Composable
private fun CategoryTile(summary: CategorySummary, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Card(
        onClick = onClick,
        shape = MaterialTheme.shapes.large,
        // The photo or artwork fills the whole tile; a card colour underneath would be painted for nothing.
        colors = CardDefaults.cardColors(containerColor = Color.Transparent),
        modifier = modifier.height(116.dp),
    ) {
        val tileContent: @Composable BoxScope.() -> Unit = {
            // Tinted with the category colour at the bottom so the white text is always readable.
            Box(
                Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            listOf(Color.Black.copy(alpha = 0.15f), KhmerTheme.artwork.end.copy(alpha = 0.92f))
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
                    pluralStringResource(R.plurals.item_count, summary.itemCount, summary.itemCount).let { count ->
                        if (summary.learnedCount > 0) stringResource(R.string.tile_learned, count, summary.learnedCount) else count
                    },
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
        shape = MaterialTheme.shapes.extraLarge,
        colors = CardDefaults.cardColors(containerColor = cardColor()),
        border = cardBorder(),
        elevation = cardElevation(),
        modifier = modifier.fillMaxWidth(),
    ) {
        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            DateBadge(festival)
            Spacer(Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    festival.localTitle(),
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                )
                Text(
                    festival.otherTitle(),
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary,
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    festival.localShortDescription(),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )
            }
            Icon(Icons.Rounded.ChevronRight, null, tint = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

/** Calendar-style badge: month on top, days below. Shared with the Festivals screen. */
@Composable
fun DateBadge(festival: CulturalItem, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .width(68.dp)
            .clip(MaterialTheme.shapes.medium)
            .background(MaterialTheme.colorScheme.surfaceContainerLowest),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Box(
            Modifier
                .fillMaxWidth()
                .background(KhmerTheme.artwork.brush)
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
                    tint = KhmerTheme.artwork.start,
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
        shape = MaterialTheme.shapes.extraLarge,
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
                fact.item.localFunFacts().getOrElse(fact.index) { fact.fact },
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

/** A shortcut to a learning screen: icon, title and one line about it. */
@Composable
private fun ShortcutCard(icon: ImageVector, title: String, subtitle: String, onClick: () -> Unit) {
    Card(
        onClick = onClick,
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(containerColor = cardColor()),
        border = cardBorder(),
        elevation = cardElevation(),
        modifier = Modifier.fillMaxWidth(),
    ) {
        Row(Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(
                Modifier
                    .size(44.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.primaryContainer),
                contentAlignment = Alignment.Center,
            ) {
                Icon(icon, contentDescription = null, tint = MaterialTheme.colorScheme.onPrimaryContainer)
            }
            Spacer(Modifier.width(14.dp))
            Column(Modifier.weight(1f)) {
                Text(title, style = MaterialTheme.typography.titleMedium)
                Text(subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            Icon(Icons.Rounded.ChevronRight, contentDescription = null, tint = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}
