package com.eangly.khmer_calture.ui.saved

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
import androidx.compose.ui.unit.dp
import com.eangly.khmer_calture.data.model.CulturalItem
import com.eangly.khmer_calture.ui.components.EmptyState
import com.eangly.khmer_calture.ui.components.ItemRow

@Composable
fun SavedScreen(
    uiState: SavedUiState,
    onItemClick: (CulturalItem) -> Unit,
    onRemove: (CulturalItem) -> Unit,
    onExploreClick: () -> Unit,
    modifier: Modifier = Modifier,
    selectedItemId: String? = null,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.surface)
            .windowInsetsPadding(WindowInsets.safeDrawing.only(WindowInsetsSides.Top)),
    ) {
        Column(Modifier.padding(start = 20.dp, end = 20.dp, top = 16.dp, bottom = 12.dp)) {
            Text("Saved", style = MaterialTheme.typography.headlineMedium)
            Text("បានរក្សាទុក", style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.primary)
            if (uiState.items.isNotEmpty()) {
                Text(
                    if (uiState.items.size == 1) "1 item" else "${uiState.items.size} items",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }

        when {
            uiState.isLoading -> Unit
            uiState.items.isEmpty() -> EmptyState(
                icon = Icons.Rounded.FavoriteBorder,
                title = "Nothing saved yet",
                message = "Tap the heart on any temple, dance, dish or festival to keep it here.",
                actionLabel = "Start exploring",
                onAction = onExploreClick,
            )
            else -> LazyColumn(
                contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 24.dp),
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
                                    contentDescription = "Remove ${item.title} from saved",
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
