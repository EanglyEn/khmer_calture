package com.eangly.khmer_calture.ui.wishlist

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.FavoriteBorder
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.eangly.khmer_calture.R
import com.eangly.khmer_calture.data.model.CulturalItem
import com.eangly.khmer_calture.ui.components.EmptyState
import com.eangly.khmer_calture.ui.components.ItemRow
import com.eangly.khmer_calture.ui.components.bottomListPadding
import com.eangly.khmer_calture.ui.language.localTitle
import com.eangly.khmer_calture.ui.language.otherTitle

@Composable
fun WishlistScreen(
    uiState: WishlistUiState,
    onItemClick: (CulturalItem) -> Unit,
    onRemove: (CulturalItem) -> Unit,
    onExploreClick: () -> Unit,
    modifier: Modifier = Modifier,
    selectedItemId: String? = null,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .windowInsetsPadding(WindowInsets.safeDrawing.only(WindowInsetsSides.Top)),
    ) {
        Column(Modifier.padding(start = 20.dp, end = 20.dp, top = 16.dp, bottom = 12.dp)) {
            Text(stringResource(R.string.wishlist_title), style = MaterialTheme.typography.headlineMedium)
            Text(stringResource(R.string.wishlist_subtitle), style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.primary)
            if (uiState.items.isNotEmpty()) {
                Text(
                    pluralStringResource(R.plurals.item_count, uiState.items.size, uiState.items.size),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }

        when {
            uiState.isLoading -> Unit
            uiState.items.isEmpty() -> EmptyState(
                icon = Icons.Rounded.FavoriteBorder,
                title = stringResource(R.string.wishlist_empty_title),
                message = stringResource(R.string.wishlist_empty_message),
                actionLabel = stringResource(R.string.start_exploring),
                onAction = onExploreClick,
            )
            else -> LazyColumn(
                contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = bottomListPadding()),
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                items(uiState.items, key = { it.id }) { item ->
                    ItemRow(
                        item = item,
                        selected = item.id == selectedItemId,
                        onClick = { onItemClick(item) },
                        modifier = Modifier.animateItem(),
                        trailing = {
                            IconButton(onClick = { onRemove(item) }) {
                                Icon(
                                    Icons.Rounded.Favorite,
                                    contentDescription = stringResource(R.string.remove_named_from_wishlist, item.localTitle()),
                                    tint = MaterialTheme.colorScheme.tertiary,
                                )
                            }
                        },
                    )
                }
            }
        }
    }
}
