package com.eangly.khmer_calture.ui.explorer

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ArrowDropDown
import androidx.compose.material.icons.rounded.Clear
import androidx.compose.material.icons.rounded.History
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.SearchOff
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.eangly.khmer_calture.R
import com.eangly.khmer_calture.data.model.CulturalItem
import com.eangly.khmer_calture.data.model.CultureCategory
import com.eangly.khmer_calture.data.model.HistoricalPeriod
import com.eangly.khmer_calture.ui.components.EmptyState
import com.eangly.khmer_calture.ui.components.ItemRow
import com.eangly.khmer_calture.ui.components.bottomListPadding
import com.eangly.khmer_calture.ui.components.style
import com.eangly.khmer_calture.ui.language.labelRes
import com.eangly.khmer_calture.ui.language.shortNameRes
import com.eangly.khmer_calture.ui.theme.KhmerTheme

@Composable
fun CultureExplorerScreen(
    uiState: ExplorerUiState,
    onSearchQueryChange: (String) -> Unit,
    onCategorySelect: (CultureCategory?) -> Unit,
    onEraSelect: (String?) -> Unit,
    onItemClick: (CulturalItem) -> Unit,
    onClearFilters: () -> Unit,
    modifier: Modifier = Modifier,
    selectedItemId: String? = null,
    focusSearchOnOpen: Boolean = false,
) {
    val focusManager = LocalFocusManager.current

    Column(
        modifier = modifier
            .fillMaxSize()
            .windowInsetsPadding(WindowInsets.safeDrawing.only(WindowInsetsSides.Top))
    ) {
        Column(Modifier.padding(start = 20.dp, end = 20.dp, top = 16.dp)) {
            Text(stringResource(R.string.explore_title), style = MaterialTheme.typography.headlineMedium)
            Text(stringResource(R.string.explore_subtitle), style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.primary)
        }

        SearchField(
            query = uiState.searchQuery,
            onQueryChange = onSearchQueryChange,
            onSearch = { focusManager.clearFocus() },
            requestFocus = focusSearchOnOpen,
            modifier = Modifier.padding(start = 16.dp, end = 16.dp, top = 16.dp, bottom = 12.dp),
        )

        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            item {
                FilterChip(
                    selected = uiState.selectedCategory == null,
                    onClick = { onCategorySelect(null) },
                    label = { Text(stringResource(R.string.filter_all)) },
                )
            }
            items(uiState.categories) { category ->
                val selected = uiState.selectedCategory == category
                FilterChip(
                    selected = selected,
                    onClick = { onCategorySelect(category) },
                    label = { Text(stringResource(category.shortNameRes)) },
                    leadingIcon = {
                        Icon(category.style.icon, contentDescription = null, modifier = Modifier.size(18.dp))
                    },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = KhmerTheme.artwork.start,
                        selectedLabelColor = Color.White,
                        selectedLeadingIconColor = Color.White,
                    ),
                )
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth().padding(start = 16.dp, end = 8.dp, top = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            EraFilter(
                eras = uiState.availableEras,
                selectedEra = uiState.selectedEraFilter,
                onEraSelect = onEraSelect,
            )
            Spacer(Modifier.weight(1f))
            Text(
                resultsLabel(uiState.filteredItems.size),
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            if (uiState.hasActiveFilters) {
                TextButton(onClick = onClearFilters) { Text(stringResource(R.string.clear)) }
            } else {
                Spacer(Modifier.size(8.dp))
            }
        }

        when {
            uiState.isLoading -> Unit
            uiState.filteredItems.isEmpty() -> EmptyState(
                icon = Icons.Rounded.SearchOff,
                title = stringResource(R.string.nothing_found),
                message = stringResource(R.string.nothing_found_message),
                actionLabel = stringResource(R.string.clear_filters),
                onAction = onClearFilters,
            )
            else -> LazyColumn(
                contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 8.dp, bottom = bottomListPadding()),
                verticalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.fillMaxSize(),
            ) {
                items(uiState.filteredItems, key = { it.id }) { item ->
                    ItemRow(
                        item = item,
                        selected = item.id == selectedItemId,
                        onClick = {
                            focusManager.clearFocus()
                            onItemClick(item)
                        },
                        modifier = Modifier.animateItem(),
                    )
                }
            }
        }
    }
}

@Composable
private fun SearchField(
    query: String,
    onQueryChange: (String) -> Unit,
    onSearch: () -> Unit,
    requestFocus: Boolean,
    modifier: Modifier = Modifier,
) {
    val focusRequester = remember { FocusRequester() }
    // Only focus the first time the screen opens (not after rotation or coming back).
    var hasRequestedFocus by rememberSaveable { mutableStateOf(false) }
    LaunchedEffect(requestFocus) {
        if (requestFocus && !hasRequestedFocus) {
            hasRequestedFocus = true
            focusRequester.requestFocus()
        }
    }
    TextField(
        value = query,
        onValueChange = onQueryChange,
        placeholder = { Text(stringResource(R.string.explore_search_hint), maxLines = 1, overflow = TextOverflow.Ellipsis) },
        leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
        trailingIcon = {
            if (query.isNotEmpty()) {
                IconButton(onClick = { onQueryChange("") }) {
                    Icon(Icons.Rounded.Clear, contentDescription = stringResource(R.string.clear_search))
                }
            }
        },
        singleLine = true,
        shape = MaterialTheme.shapes.extraLarge,
        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
        keyboardActions = KeyboardActions(onSearch = { onSearch() }),
        colors = TextFieldDefaults.colors(
            // Slightly see-through, so the background pattern shows faintly behind the search bar.
            focusedContainerColor = MaterialTheme.colorScheme.surfaceContainerHighest.copy(alpha = 0.85f),
            unfocusedContainerColor = MaterialTheme.colorScheme.surfaceContainerHighest.copy(alpha = 0.7f),
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent,
        ),
        modifier = modifier.fillMaxWidth().focusRequester(focusRequester),
    )
}

/** A single chip that opens a menu of eras, instead of a second full row of chips. */
@Composable
private fun EraFilter(eras: List<String>, selectedEra: String?, onEraSelect: (String?) -> Unit) {
    var expanded by remember { mutableStateOf(false) }
    Box {
        FilterChip(
            selected = selectedEra != null,
            onClick = { expanded = true },
            label = { Text(selectedEra?.let { eraLabel(it) } ?: stringResource(R.string.any_era)) },
            leadingIcon = { Icon(Icons.Rounded.History, contentDescription = null, modifier = Modifier.size(18.dp)) },
            trailingIcon = { Icon(Icons.Rounded.ArrowDropDown, contentDescription = null, modifier = Modifier.size(18.dp)) },
        )
        DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
            eras.forEach { era ->
                val isAll = era == ExplorerUiState.ALL_ERAS
                DropdownMenuItem(
                    text = { Text(if (isAll) stringResource(R.string.any_era) else eraLabel(era)) },
                    onClick = {
                        expanded = false
                        // The ViewModel toggles off a re-selected era; the menu should just set it.
                        if (isAll) onEraSelect(null) else if (era != selectedEra) onEraSelect(era)
                    },
                )
            }
        }
    }
}

@Composable
private fun resultsLabel(count: Int) = pluralStringResource(R.plurals.result_count, count, count)

/** Era filter values are English keys; show them in the current language. */
@Composable
private fun eraLabel(era: String): String =
    HistoricalPeriod.fromDisplayName(era)?.let { stringResource(it.labelRes) } ?: era
