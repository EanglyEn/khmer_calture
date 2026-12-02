package com.eangly.khmer_calture.ui.detail

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.FavoriteBorder
import androidx.compose.material.icons.rounded.History
import androidx.compose.material.icons.rounded.LibraryMusic
import androidx.compose.material.icons.rounded.LocationOn
import androidx.compose.material.icons.rounded.PhotoCamera
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.SearchOff
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material.icons.rounded.Verified
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.eangly.khmer_calture.R
import com.eangly.khmer_calture.data.model.CategoryDetails
import com.eangly.khmer_calture.data.model.CulturalItem
import com.eangly.khmer_calture.data.model.CultureCategory
import com.eangly.khmer_calture.data.model.PhotoCredit
import com.eangly.khmer_calture.ui.components.CompactItemCard
import com.eangly.khmer_calture.ui.components.EmptyState
import com.eangly.khmer_calture.ui.components.ItemPhoto
import com.eangly.khmer_calture.ui.components.LightStatusBarIcons
import com.eangly.khmer_calture.ui.components.SectionHeader
import com.eangly.khmer_calture.ui.components.StatusBarScrim
import com.eangly.khmer_calture.ui.components.bottomListPadding
import com.eangly.khmer_calture.ui.components.cardBorder
import com.eangly.khmer_calture.ui.components.cardColor
import com.eangly.khmer_calture.ui.components.cardElevation
import com.eangly.khmer_calture.ui.components.style
import com.eangly.khmer_calture.ui.language.isKhmer
import com.eangly.khmer_calture.ui.language.localDescription
import com.eangly.khmer_calture.ui.language.localDetails
import com.eangly.khmer_calture.ui.language.localEra
import com.eangly.khmer_calture.ui.language.localFunFacts
import com.eangly.khmer_calture.ui.language.localName
import com.eangly.khmer_calture.ui.language.localSignificance
import com.eangly.khmer_calture.ui.language.localTitle
import com.eangly.khmer_calture.ui.language.otherName
import com.eangly.khmer_calture.ui.language.otherTitle
import com.eangly.khmer_calture.ui.share.ShareCard
import kotlinx.coroutines.launch

@Composable
fun CulturalDetailScreen(
    uiState: DetailUiState,
    onBackClick: (() -> Unit)?,
    onWishlistToggle: () -> Unit,
    onRelatedClick: (CulturalItem) -> Unit,
    onTagClick: (String) -> Unit,
    modifier: Modifier = Modifier,
    /** True when the detail fills the screen (phones): status-bar icons turn light over the dark hero. */
    isFullScreen: Boolean = true,
    onLearnedToggle: () -> Unit = {},
    /** Opens Songs searching for this item; shown for instruments and dances. */
    onFindSongs: ((CulturalItem) -> Unit)? = null,
) {
    val listState = rememberLazyListState()
    // Once the dark hero scrolls off, show a solid status bar with normal (dark) icons.
    val heroScrolledAway by remember { derivedStateOf { listState.firstVisibleItemIndex > 0 } }
    if (isFullScreen && !heroScrolledAway) LightStatusBarIcons()

    val item = uiState.item
    when {
        uiState.isLoading -> Box(modifier.fillMaxSize())
        item == null -> Box(
            modifier.fillMaxSize(),
            contentAlignment = Alignment.Center,
        ) {
            EmptyState(
                icon = Icons.Rounded.SearchOff,
                title = stringResource(R.string.item_not_found),
                message = stringResource(R.string.item_not_found_message),
                actionLabel = if (onBackClick != null) stringResource(R.string.go_back) else null,
                onAction = onBackClick,
            )
        }
        else -> Box(modifier.fillMaxSize()) {
            LazyColumn(
                state = listState,
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(bottom = bottomListPadding(32.dp)),
            ) {
                item {
                    Hero(
                        item = item,
                        isInWishlist = uiState.isInWishlist,
                        onBackClick = onBackClick,
                        onWishlistToggle = onWishlistToggle,
                    )
                }
                item.imageCredit?.let { credit ->
                item { PhotoCreditLine(credit, Modifier.padding(horizontal = 20.dp, vertical = 6.dp)) }
            }
            item { QuickFacts(item, Modifier.padding(start = 16.dp, end = 16.dp, top = 10.dp)) }
                item.audioUrl?.let { audio ->
                    item {
                        AudioCard(
                            url = audio,
                            credit = item.audioCredit,
                            modifier = Modifier.padding(start = 16.dp, end = 16.dp, top = 12.dp),
                        )
                    }
                }
                item {
                    LearnedButton(
                        learned = uiState.isLearned,
                        onClick = onLearnedToggle,
                        modifier = Modifier.padding(start = 16.dp, end = 16.dp, top = 12.dp),
                    )
                }
                if (onFindSongs != null && item.category in SongCategories) {
                    item {
                        OutlinedButton(
                            onClick = { onFindSongs(item) },
                            modifier = Modifier.fillMaxWidth().padding(start = 16.dp, end = 16.dp, top = 8.dp),
                        ) {
                            Icon(Icons.Rounded.LibraryMusic, contentDescription = null, modifier = Modifier.size(20.dp))
                            Spacer(Modifier.width(8.dp))
                            Text(stringResource(R.string.listen_on_youtube))
                        }
                    }
                }
                item {
                    TextSection(stringResource(R.string.overview), item.localDescription(), Modifier.padding(start = 20.dp, end = 20.dp, top = 24.dp))
                }
                item { WhyItMatters(item.localSignificance(), Modifier.padding(start = 16.dp, end = 16.dp, top = 20.dp)) }
                item { DetailsSection(item.localDetails(), Modifier.padding(start = 16.dp, end = 16.dp, top = 24.dp)) }
                if (item.funFacts.isNotEmpty()) {
                    item { FunFacts(item.localFunFacts(), Modifier.padding(start = 16.dp, end = 16.dp, top = 24.dp)) }
                }
                if (item.tags.isNotEmpty()) {
                    item { Tags(item.tags, onTagClick, Modifier.padding(start = 20.dp, end = 20.dp, top = 24.dp)) }
                }
                if (uiState.related.isNotEmpty()) {
                    item {
                        SectionHeader(
                            title = stringResource(R.string.more_like_this),
                            subtitle = item.category.localName(),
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

@Composable
private fun Hero(
    item: CulturalItem,
    isInWishlist: Boolean,
    onBackClick: (() -> Unit)?,
    onWishlistToggle: () -> Unit,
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
                HeroButton(Icons.AutoMirrored.Rounded.ArrowBack, stringResource(R.string.back), onBackClick)
            }
            Spacer(Modifier.weight(1f))
            // Share the item as a picture card.
            val context = LocalContext.current
            val scope = rememberCoroutineScope()
            val khmer = isKhmer()
            val accent = MaterialTheme.colorScheme.primary.toArgb()
            HeroButton(
                icon = Icons.Rounded.Share,
                contentDescription = stringResource(R.string.share_item, item.localTitle()),
                onClick = { scope.launch { ShareCard.share(context, item, khmer, accent) } },
            )
            Spacer(Modifier.width(8.dp))
            HeroButton(
                icon = if (isInWishlist) Icons.Rounded.Favorite else Icons.Rounded.FavoriteBorder,
                contentDescription = stringResource(if (isInWishlist) R.string.remove_from_wishlist else R.string.add_to_wishlist),
                onClick = onWishlistToggle,
                tint = if (isInWishlist) Color(0xFFF3C148) else Color.White,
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
                Text(item.category.localName(), style = MaterialTheme.typography.labelMedium, color = Color.White)
            }
            Spacer(Modifier.height(10.dp))
            Text(item.localTitle(), style = MaterialTheme.typography.headlineMedium, color = Color.White)
            Text(
                item.otherTitle(),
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
            .clickable(onClickLabel = stringResource(R.string.open_photo_source)) { uriHandler.openUri(credit.sourceUrl) }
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
            stringResource(R.string.photo_credit, credit.author, credit.license),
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
    val unesco = when (val d = item.localDetails()) {
        is CategoryDetails.Architecture -> d.unescoStatus
        is CategoryDetails.Dance -> d.unescoStatus
        is CategoryDetails.FineArts -> d.unescoStatus
        is CategoryDetails.MartialArts -> d.unescoStatus
        is CategoryDetails.Literature -> d.unescoStatus
        else -> null
    }
    Card(
        shape = MaterialTheme.shapes.extraLarge,
        colors = CardDefaults.cardColors(containerColor = cardColor()),
        border = cardBorder(),
        elevation = cardElevation(),
        modifier = modifier.fillMaxWidth(),
    ) {
        Column(Modifier.padding(vertical = 8.dp)) {
            FactRow(Icons.Rounded.History, stringResource(R.string.fact_era), item.localEra())
            item.location?.let { place ->
                // Tapping the place opens it in the phone's maps app.
                val context = LocalContext.current
                FactRow(
                    icon = Icons.Rounded.LocationOn,
                    label = stringResource(R.string.fact_where),
                    value = "${place.name}, ${place.province}",
                    actionLabel = stringResource(R.string.open_in_maps),
                    onClick = { openInMaps(context, place.latitude, place.longitude, place.name) },
                )
            }
            FactRow(item.category.style.icon, stringResource(R.string.fact_category), "${item.category.localName()} · ${item.category.otherName()}")
            unesco?.let { FactRow(Icons.Rounded.Verified, stringResource(R.string.fact_unesco), it) }
        }
    }
}

/** Opens a place in the phone's maps app; does nothing if no maps app is installed. */
private fun openInMaps(context: Context, latitude: Double, longitude: Double, name: String) {
    val uri = Uri.parse("geo:$latitude,$longitude?q=$latitude,$longitude(${Uri.encode(name)})")
    try {
        context.startActivity(Intent(Intent.ACTION_VIEW, uri))
    } catch (_: ActivityNotFoundException) {
        // No maps app: nothing to open.
    }
}

/** "Mark as learned" / "Learned ✓": the user's own record of what they have studied. */
@Composable
private fun LearnedButton(learned: Boolean, onClick: () -> Unit, modifier: Modifier = Modifier) {
    val label = stringResource(if (learned) R.string.learned else R.string.mark_as_learned)
    if (learned) {
        FilledTonalButton(onClick = onClick, modifier = modifier.fillMaxWidth()) {
            Icon(Icons.Rounded.CheckCircle, contentDescription = null, modifier = Modifier.size(20.dp))
            Spacer(Modifier.width(8.dp))
            Text(label)
        }
    } else {
        OutlinedButton(onClick = onClick, modifier = modifier.fillMaxWidth()) {
            Icon(Icons.Rounded.School, contentDescription = null, modifier = Modifier.size(20.dp))
            Spacer(Modifier.width(8.dp))
            Text(label)
        }
    }
}

@Composable
private fun FactRow(
    icon: ImageVector,
    label: String,
    value: String,
    actionLabel: String? = null,
    onClick: (() -> Unit)? = null,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .then(if (onClick != null) Modifier.clickable(onClickLabel = actionLabel, onClick = onClick) else Modifier)
            .padding(horizontal = 16.dp, vertical = 8.dp),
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
            if (actionLabel != null) {
                Text(actionLabel, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary)
            }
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
        shape = MaterialTheme.shapes.extraLarge,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
        modifier = modifier.fillMaxWidth(),
    ) {
        Column(Modifier.padding(20.dp)) {
            Text(
                stringResource(R.string.why_it_matters),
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

@Composable
private fun CategoryDetails.entries(): Pair<String, List<DetailEntry>> = when (this) {
    is CategoryDetails.Architecture -> stringResource(R.string.about_architecture) to listOf(
        DetailEntry(stringResource(R.string.built_by), builtBy),
        DetailEntry(stringResource(R.string.style), architecturalStyle),
        DetailEntry(stringResource(R.string.construction), constructionPeriod),
        DetailEntry(stringResource(R.string.key_features), list = architecturalFeatures),
    )
    is CategoryDetails.Dance -> stringResource(R.string.about_dance) to listOf(
        DetailEntry(stringResource(R.string.dance_type), danceType),
        DetailEntry(stringResource(R.string.costume), costumeDetails),
        DetailEntry(stringResource(R.string.hand_gestures), handGesturesCount?.let { stringResource(R.string.hand_gestures_value, it) }),
        DetailEntry(stringResource(R.string.key_performances), list = keyPerformances),
    )
    is CategoryDetails.FineArts -> stringResource(R.string.about_craft) to listOf(
        DetailEntry(stringResource(R.string.medium), artMedium),
        DetailEntry(stringResource(R.string.origin), historicalOrigin),
        DetailEntry(stringResource(R.string.how_its_made), list = craftingProcess, numbered = true),
    )
    is CategoryDetails.Clothing -> stringResource(R.string.about_garment) to listOf(
        DetailEntry(stringResource(R.string.garment), garmentType),
        DetailEntry(stringResource(R.string.material), material),
        DetailEntry(stringResource(R.string.when_worn), wearingOccasion),
        DetailEntry(stringResource(R.string.worn_by), genderTarget),
    )
    is CategoryDetails.Festivals -> stringResource(R.string.about_festival) to listOf(
        DetailEntry(stringResource(R.string.date), seasonOrDate),
        DetailEntry(stringResource(R.string.duration), pluralStringResource(R.plurals.day_count, durationDays, durationDays)),
        DetailEntry(stringResource(R.string.traditions), list = traditions),
        DetailEntry(stringResource(R.string.activities), list = keyActivities),
    )
    is CategoryDetails.Cuisine -> stringResource(R.string.about_dish) to listOf(
        DetailEntry(stringResource(R.string.flavour), flavorProfile),
        DetailEntry(stringResource(R.string.spice_level), spiceLevel),
        DetailEntry(stringResource(R.string.key_ingredients), list = keyIngredients),
        DetailEntry(stringResource(R.string.how_its_made), list = recipeOverview, numbered = true),
    )
    is CategoryDetails.MartialArts -> stringResource(R.string.about_martial_art) to listOf(
        DetailEntry(stringResource(R.string.discipline), discipline),
        DetailEntry(stringResource(R.string.origin), origin),
        DetailEntry(stringResource(R.string.techniques), list = techniques),
    )
    is CategoryDetails.Literature -> stringResource(R.string.about_literature) to listOf(
        DetailEntry(stringResource(R.string.literary_form), literaryForm),
        DetailEntry(stringResource(R.string.written_in), writtenIn),
        DetailEntry(stringResource(R.string.notable_works), list = notableWorks),
    )
    is CategoryDetails.Customs -> stringResource(R.string.about_custom) to listOf(
        DetailEntry(stringResource(R.string.practice_type), practiceType),
        DetailEntry(stringResource(R.string.when_practiced), whenPracticed),
        DetailEntry(stringResource(R.string.meaning), meaning),
        DetailEntry(stringResource(R.string.how_its_done), list = howItsDone, numbered = true),
    )
    is CategoryDetails.Instruments -> stringResource(R.string.about_instrument) to listOf(
        DetailEntry(stringResource(R.string.instrument_family), instrumentFamily),
        DetailEntry(stringResource(R.string.ensemble), ensembleType),
        DetailEntry(stringResource(R.string.how_played), playingMethod),
        DetailEntry(stringResource(R.string.made_from), list = materialsUsed),
    )
}

@Composable
private fun DetailsSection(details: CategoryDetails, modifier: Modifier = Modifier) {
    val (title, entries) = details.entries()
    val visible = entries.filter { it.text != null || it.list.isNotEmpty() }
    Card(
        shape = MaterialTheme.shapes.extraLarge,
        colors = CardDefaults.cardColors(containerColor = cardColor()),
        border = cardBorder(),
        elevation = cardElevation(),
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
        Text(stringResource(R.string.did_you_know), style = MaterialTheme.typography.titleLarge, modifier = Modifier.padding(horizontal = 4.dp))
        facts.forEachIndexed { index, fact ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(MaterialTheme.shapes.large)
                    .background(cardColor())
                    .border(cardBorder(), MaterialTheme.shapes.large)
                    .padding(16.dp),
                verticalAlignment = Alignment.Top,
            ) {
                Box(
                    Modifier
                        .size(28.dp)
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.primary),
                    contentAlignment = Alignment.Center,
                ) {
                    Text(
                        "${index + 1}",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.onPrimary,
                    )
                }
                Spacer(Modifier.width(12.dp))
                Text(
                    fact,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface,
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
        Text(stringResource(R.string.related_topics), style = MaterialTheme.typography.titleLarge)
        Spacer(Modifier.height(8.dp))
        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            tags.forEach { tag ->
                AssistChip(
                    onClick = { onTagClick(tag) },
                    label = { Text(tag) },
                )
            }
        }
    }
}

/** Categories where hearing the music or a performance helps: instruments and dances. */
private val SongCategories = setOf(CultureCategory.INSTRUMENTS, CultureCategory.DANCE)
