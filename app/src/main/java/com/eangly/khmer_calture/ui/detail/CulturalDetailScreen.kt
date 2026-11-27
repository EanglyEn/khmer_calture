package com.eangly.khmer_calture.ui.detail

import android.app.Activity
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Category
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.FavoriteBorder
import androidx.compose.material.icons.rounded.History
import androidx.compose.material.icons.rounded.LocationOn
import androidx.compose.material.icons.rounded.PhotoCamera
import androidx.compose.material.icons.rounded.SearchOff
import androidx.compose.material.icons.rounded.Tag
import androidx.compose.material.icons.rounded.Verified
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat
import com.eangly.khmer_calture.data.model.CategoryDetails
import com.eangly.khmer_calture.data.model.CulturalItem
import com.eangly.khmer_calture.data.model.PhotoCredit
import com.eangly.khmer_calture.ui.components.ItemPhoto
import com.eangly.khmer_calture.ui.components.CompactItemCard
import com.eangly.khmer_calture.ui.components.EmptyState
import com.eangly.khmer_calture.ui.components.SectionHeader
import com.eangly.khmer_calture.ui.components.StatusBarScrim
import com.eangly.khmer_calture.ui.components.style

@Composable
fun CulturalDetailScreen(
    uiState: DetailUiState,
    onBackClick: (() -> Unit)?,
    onFavoriteToggle: () -> Unit,
    onRelatedClick: (CulturalItem) -> Unit,
    onTagClick: (String) -> Unit,
    modifier: Modifier = Modifier,
    /** True when the detail fills the screen (phones): status-bar icons turn light over the dark hero. */
    isFullScreen: Boolean = true,
) {
    val listState = rememberLazyListState()
    // Once the dark hero scrolls off, show a solid status bar with normal (dark) icons.
    val heroScrolledAway by remember { derivedStateOf { listState.firstVisibleItemIndex > 0 } }
    if (isFullScreen && !heroScrolledAway) LightStatusBarIcons()

    val item = uiState.item
    when {
        uiState.isLoading -> Box(modifier.fillMaxSize().background(MaterialTheme.colorScheme.surface))
        item == null -> Box(
            modifier.fillMaxSize().background(MaterialTheme.colorScheme.surface),
            contentAlignment = Alignment.Center,
        ) {
            EmptyState(
                icon = Icons.Rounded.SearchOff,
                title = "Item not found",
                message = "This item isn't available any more.",
                actionLabel = if (onBackClick != null) "Go back" else null,
                onAction = onBackClick,
            )
        }
        else -> Box(modifier.fillMaxSize()) {
            LazyColumn(
                state = listState,
                modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.surface),
                contentPadding = PaddingValues(bottom = 32.dp),
            ) {
                item {
                    Hero(
                        item = item,
                        isFavorite = uiState.isFavorite,
                        onBackClick = onBackClick,
                        onFavoriteToggle = onFavoriteToggle,
                    )
                }
                item.imageCredit?.let { credit ->
                item { PhotoCreditLine(credit, Modifier.padding(horizontal = 20.dp, vertical = 6.dp)) }
            }
            item { QuickFacts(item, Modifier.padding(start = 16.dp, end = 16.dp, top = 10.dp)) }
                item {
                    TextSection("Overview", item.description, Modifier.padding(start = 20.dp, end = 20.dp, top = 24.dp))
                }
                item { WhyItMatters(item.significance, Modifier.padding(start = 16.dp, end = 16.dp, top = 20.dp)) }
                item { DetailsSection(item.details, Modifier.padding(start = 16.dp, end = 16.dp, top = 24.dp)) }
                if (item.funFacts.isNotEmpty()) {
                    item { FunFacts(item.funFacts, Modifier.padding(start = 16.dp, end = 16.dp, top = 24.dp)) }
                }
                if (item.tags.isNotEmpty()) {
                    item { Tags(item.tags, onTagClick, Modifier.padding(start = 20.dp, end = 20.dp, top = 24.dp)) }
                }
                if (uiState.related.isNotEmpty()) {
                    item {
                        SectionHeader(
                            title = "More like this",
                            khmerTitle = item.category.khmerName,
                            modifier = Modifier.padding(start = 20.dp, end = 20.dp, top = 28.dp, bottom = 8.dp),
                        )
                    }
                    item {
                        LazyRow(
                            contentPadding = PaddingValues(horizontal = 16.dp),
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                        ) {
                            items(uiState.related, key = { it.id }) { related ->
                                CompactItemCard(related, onClick = { onRelatedClick(related) })
                            }
                        }
                    }
                }
            }
            StatusBarScrim(MaterialTheme.colorScheme.surface, visible = heroScrolledAway)
        }
    }
}

/** The hero is dark, so status-bar icons must be light while this screen is shown. */
@Composable
private fun LightStatusBarIcons() {
    val view = LocalView.current
    if (view.isInEditMode) return
    DisposableEffect(view) {
        val window = (view.context as? Activity)?.window ?: return@DisposableEffect onDispose { }
        val controller = WindowCompat.getInsetsController(window, view)
        val previous = controller.isAppearanceLightStatusBars
        controller.isAppearanceLightStatusBars = false
        onDispose { controller.isAppearanceLightStatusBars = previous }
    }
}

@Composable
private fun Hero(
    item: CulturalItem,
    isFavorite: Boolean,
    onBackClick: (() -> Unit)?,
    onFavoriteToggle: () -> Unit,
) {
    ItemPhoto(
        item = item,
        fallbackIconSize = 260.dp,
        modifier = Modifier
            .fillMaxWidth()
            .height(360.dp),
    ) {
        // Scrims: top for the buttons/status bar, bottom for the title.
        Box(
            Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        0f to Color.Black.copy(alpha = 0.45f),
                        0.3f to Color.Transparent,
                        0.5f to Color.Transparent,
                        1f to Color.Black.copy(alpha = 0.8f),
                    )
                )
        )
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .windowInsetsPadding(WindowInsets.statusBars)
                .padding(8.dp),
        ) {
            if (onBackClick != null) {
                HeroButton(Icons.AutoMirrored.Rounded.ArrowBack, "Back", onBackClick)
            }
            Spacer(Modifier.weight(1f))
            HeroButton(
                icon = if (isFavorite) Icons.Rounded.Favorite else Icons.Rounded.FavoriteBorder,
                contentDescription = if (isFavorite) "Remove from saved" else "Save",
                onClick = onFavoriteToggle,
                tint = if (isFavorite) Color(0xFFFF8A80) else Color.White,
            )
        }
        Column(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(20.dp),
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .clip(CircleShape)
                    .background(Color.White.copy(alpha = 0.2f))
                    .padding(horizontal = 10.dp, vertical = 4.dp),
            ) {
                Icon(item.category.style.icon, null, tint = Color.White, modifier = Modifier.size(14.dp))
                Spacer(Modifier.width(6.dp))
                Text(item.category.displayName, style = MaterialTheme.typography.labelMedium, color = Color.White)
            }
            Spacer(Modifier.height(10.dp))
            Text(item.title, style = MaterialTheme.typography.headlineMedium, color = Color.White)
            Text(
                item.khmerTitle,
                style = MaterialTheme.typography.titleMedium,
                color = Color.White.copy(alpha = 0.9f),
            )
        }
    }
}

/** "Photo: name · licence", linking to the photo's Wikimedia Commons page (required by CC licences). */
@Composable
private fun PhotoCreditLine(credit: PhotoCredit, modifier: Modifier = Modifier) {
    val uriHandler = LocalUriHandler.current
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier
            .clip(RoundedCornerShape(8.dp))
            .clickable(onClickLabel = "Open photo source") { uriHandler.openUri(credit.sourceUrl) }
            .padding(vertical = 4.dp),
    ) {
        Icon(
            Icons.Rounded.PhotoCamera,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.size(14.dp),
        )
        Spacer(Modifier.width(6.dp))
        Text(
            "Photo: ${credit.author} · ${credit.license} · Wikimedia Commons",
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
    }
}

@Composable
private fun HeroButton(
    icon: ImageVector,
    contentDescription: String,
    onClick: () -> Unit,
    tint: Color = Color.White,
) {
    IconButton(
        onClick = onClick,
        colors = IconButtonDefaults.iconButtonColors(containerColor = Color.Black.copy(alpha = 0.25f)),
    ) {
        Icon(icon, contentDescription = contentDescription, tint = tint)
    }
}

@Composable
private fun QuickFacts(item: CulturalItem, modifier: Modifier = Modifier) {
    val unesco = when (val d = item.details) {
        is CategoryDetails.Architecture -> d.unescoStatus
        is CategoryDetails.Dance -> d.unescoStatus
        is CategoryDetails.FineArts -> d.unescoStatus
        else -> null
    }
    Card(
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
        modifier = modifier.fillMaxWidth(),
    ) {
        Column(Modifier.padding(vertical = 8.dp)) {
            FactRow(Icons.Rounded.History, "Era", item.historicalEra)
            item.location?.let { FactRow(Icons.Rounded.LocationOn, "Where", "${it.name}, ${it.province}") }
            FactRow(Icons.Rounded.Category, "Category", "${item.category.displayName} · ${item.category.khmerName}")
            unesco?.let { FactRow(Icons.Rounded.Verified, "UNESCO", it) }
        }
    }
}

@Composable
private fun FactRow(icon: ImageVector, label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp),
        verticalAlignment = Alignment.Top,
    ) {
        Box(
            Modifier
                .size(36.dp)
                .clip(CircleShape)
                .background(MaterialTheme.colorScheme.primaryContainer),
            contentAlignment = Alignment.Center,
        ) {
            Icon(icon, null, tint = MaterialTheme.colorScheme.onPrimaryContainer, modifier = Modifier.size(20.dp))
        }
        Spacer(Modifier.width(14.dp))
        Column(Modifier.weight(1f)) {
            Text(label, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Text(value, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurface)
        }
    }
}

@Composable
private fun TextSection(title: String, body: String, modifier: Modifier = Modifier) {
    Column(modifier) {
        Text(title, style = MaterialTheme.typography.titleLarge)
        Spacer(Modifier.height(8.dp))
        Text(body, style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.onSurface)
    }
}

@Composable
private fun WhyItMatters(significance: String, modifier: Modifier = Modifier) {
    Card(
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
        modifier = modifier.fillMaxWidth(),
    ) {
        Column(Modifier.padding(20.dp)) {
            Text(
                "Why it matters",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onPrimaryContainer,
            )
            Spacer(Modifier.height(8.dp))
            Text(
                significance,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onPrimaryContainer,
            )
        }
    }
}

/** One labelled entry in the Details card: either a sentence or a list (numbered for steps). */
private data class DetailEntry(
    val label: String,
    val text: String? = null,
    val list: List<String> = emptyList(),
    val numbered: Boolean = false,
)

private fun CategoryDetails.entries(): Pair<String, List<DetailEntry>> = when (this) {
    is CategoryDetails.Architecture -> "Architecture" to listOf(
        DetailEntry("Built by", builtBy),
        DetailEntry("Style", architecturalStyle),
        DetailEntry("Construction", constructionPeriod),
        DetailEntry("Key features", list = architecturalFeatures),
    )
    is CategoryDetails.Dance -> "About the dance" to listOf(
        DetailEntry("Type", danceType),
        DetailEntry("Costume", costumeDetails),
        DetailEntry("Hand gestures", handGesturesCount?.let { "$it codified gestures (kbach)" }),
        DetailEntry("Key performances", list = keyPerformances),
    )
    is CategoryDetails.FineArts -> "About the craft" to listOf(
        DetailEntry("Medium", artMedium),
        DetailEntry("Origin", historicalOrigin),
        DetailEntry("How it's made", list = craftingProcess, numbered = true),
    )
    is CategoryDetails.Clothing -> "About the garment" to listOf(
        DetailEntry("Garment", garmentType),
        DetailEntry("Material", material),
        DetailEntry("When it's worn", wearingOccasion),
        DetailEntry("Worn by", genderTarget),
    )
    is CategoryDetails.Festivals -> "When & how it's celebrated" to listOf(
        DetailEntry("Date", seasonOrDate),
        DetailEntry("Duration", if (durationDays == 1) "1 day" else "$durationDays days"),
        DetailEntry("Traditions", list = traditions),
        DetailEntry("Activities", list = keyActivities),
    )
    is CategoryDetails.Cuisine -> "About the dish" to listOf(
        DetailEntry("Flavour", flavorProfile),
        DetailEntry("Spice level", spiceLevel),
        DetailEntry("Key ingredients", list = keyIngredients),
        DetailEntry("How it's made", list = recipeOverview, numbered = true),
    )
    is CategoryDetails.Instruments -> "About the instrument" to listOf(
        DetailEntry("Family", instrumentFamily),
        DetailEntry("Ensemble", ensembleType),
        DetailEntry("How it's played", playingMethod),
        DetailEntry("Made from", list = materialsUsed),
    )
}

@Composable
private fun DetailsSection(details: CategoryDetails, modifier: Modifier = Modifier) {
    val (title, entries) = details.entries()
    val visible = entries.filter { it.text != null || it.list.isNotEmpty() }
    Card(
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
        modifier = modifier.fillMaxWidth(),
    ) {
        Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
            Text(title, style = MaterialTheme.typography.titleLarge)
            visible.forEach { entry ->
                Column {
                    Text(
                        entry.label.uppercase(),
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.primary,
                    )
                    Spacer(Modifier.height(4.dp))
                    entry.text?.let { Text(it, style = MaterialTheme.typography.bodyMedium) }
                    entry.list.forEachIndexed { index, line ->
                        Row(Modifier.padding(vertical = 2.dp)) {
                            Text(
                                if (entry.numbered) "${index + 1}." else "•",
                                style = MaterialTheme.typography.bodyMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.secondary,
                                modifier = Modifier.width(22.dp),
                            )
                            Text(line, style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun FunFacts(facts: List<String>, modifier: Modifier = Modifier) {
    Column(modifier, verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Text("Did you know?", style = MaterialTheme.typography.titleLarge, modifier = Modifier.padding(horizontal = 4.dp))
        facts.forEachIndexed { index, fact ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(20.dp))
                    .background(MaterialTheme.colorScheme.tertiaryContainer)
                    .padding(16.dp),
                verticalAlignment = Alignment.Top,
            ) {
                Box(
                    Modifier
                        .size(28.dp)
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.tertiary),
                    contentAlignment = Alignment.Center,
                ) {
                    Text(
                        "${index + 1}",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.onTertiary,
                    )
                }
                Spacer(Modifier.width(12.dp))
                Text(
                    fact,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onTertiaryContainer,
                    modifier = Modifier.weight(1f),
                )
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun Tags(tags: List<String>, onTagClick: (String) -> Unit, modifier: Modifier = Modifier) {
    Column(modifier) {
        Text("Related topics", style = MaterialTheme.typography.titleLarge)
        Spacer(Modifier.height(8.dp))
        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            tags.forEach { tag ->
                AssistChip(
                    onClick = { onTagClick(tag) },
                    label = { Text(tag) },
                    leadingIcon = { Icon(Icons.Rounded.Tag, contentDescription = null, modifier = Modifier.size(16.dp)) },
                )
            }
        }
    }
}
