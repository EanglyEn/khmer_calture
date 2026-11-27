package com.eangly.khmer_calture.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.adaptive.ExperimentalMaterial3AdaptiveApi
import androidx.compose.material3.adaptive.currentWindowDpSize
import androidx.compose.material3.adaptive.navigation3.ListDetailSceneStrategy
import androidx.compose.material3.adaptive.navigation3.rememberListDetailSceneStrategy
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import com.eangly.khmer_calture.R
import com.eangly.khmer_calture.ui.components.AppLogo
import com.eangly.khmer_calture.ui.detail.CulturalDetailScreen
import com.eangly.khmer_calture.ui.detail.CulturalDetailViewModel
import com.eangly.khmer_calture.ui.explorer.CultureExplorerScreen
import com.eangly.khmer_calture.ui.explorer.CultureExplorerViewModel
import com.eangly.khmer_calture.ui.festivals.FestivalsScreen
import com.eangly.khmer_calture.ui.festivals.FestivalsViewModel
import com.eangly.khmer_calture.ui.home.HomeScreen
import com.eangly.khmer_calture.ui.home.HomeViewModel
import com.eangly.khmer_calture.ui.navigation.AppNavigator
import com.eangly.khmer_calture.ui.navigation.Route
import com.eangly.khmer_calture.ui.navigation.TopLevelTab
import com.eangly.khmer_calture.ui.wishlist.WishlistScreen
import com.eangly.khmer_calture.ui.wishlist.WishlistViewModel

/** Width from which the app uses a navigation rail and shows list and detail side by side. */
private val WideLayoutMinWidth = 600.dp

@OptIn(ExperimentalMaterial3AdaptiveApi::class)
@Composable
fun KhmerCultureApp(modifier: Modifier = Modifier) {
    val backStack = rememberNavBackStack(Route.Home)
    val navigator = remember(backStack) { AppNavigator(backStack) }
    val isWide = currentWindowDpSize().width >= WideLayoutMinWidth
    val listDetailStrategy = rememberListDetailSceneStrategy<NavKey>()

    val currentTab = navigator.currentTab
    // Highlight the open item in lists that are visible beside it (tablets).
    val openItemId = (backStack.lastOrNull() as? Route.Detail)?.itemId

    Scaffold(
        modifier = modifier,
        // Each screen handles the status bar itself; the Scaffold only reserves room for the bottom bar.
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        bottomBar = {
            if (!isWide) {
                NavigationBar {
                    TopLevelTab.entries.forEach { tab ->
                        val selected = tab == currentTab
                        NavigationBarItem(
                            selected = selected,
                            onClick = { navigator.selectTab(tab) },
                            icon = { Icon(if (selected) tab.selectedIcon else tab.unselectedIcon, contentDescription = null) },
                            label = { Text(stringResource(tab.labelRes)) },
                        )
                    }
                }
            }
        },
    ) { innerPadding ->
        Row(
            Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .consumeWindowInsets(innerPadding)
        ) {
            if (isWide) {
                NavigationRail(
                    header = { AppLogo(size = 44.dp, modifier = Modifier.padding(vertical = 12.dp)) },
                ) {
                    Spacer(Modifier.weight(1f))
                    TopLevelTab.entries.forEach { tab ->
                        val selected = tab == currentTab
                        NavigationRailItem(
                            selected = selected,
                            onClick = { navigator.selectTab(tab) },
                            icon = { Icon(if (selected) tab.selectedIcon else tab.unselectedIcon, contentDescription = null) },
                            label = { Text(stringResource(tab.labelRes)) },
                        )
                    }
                    Spacer(Modifier.weight(1f))
                }
            }

            NavDisplay(
                backStack = backStack,
                onBack = { navigator.goBack() },
                entryDecorators = listOf(
                    rememberSaveableStateHolderNavEntryDecorator<NavKey>(),
                    // Gives each screen its own ViewModels, cleared when the screen leaves the back stack.
                    rememberViewModelStoreNavEntryDecorator<NavKey>(),
                ),
                sceneStrategies = listOf(listDetailStrategy),
                modifier = Modifier.weight(1f),
                entryProvider = entryProvider {
                    entry<Route.Home> {
                        val viewModel = hiltViewModel<HomeViewModel>()
                        val state by viewModel.uiState.collectAsStateWithLifecycle()
                        HomeScreen(
                            uiState = state,
                            onSearchClick = { navigator.openExplore(focusSearch = true) },
                            onCategoryClick = { navigator.openExplore(category = it) },
                            onItemClick = { navigator.openDetail(it.id, fromList = false) },
                            onSeeAllFestivals = { navigator.selectTab(TopLevelTab.FESTIVALS) },
                        )
                    }

                    entry<Route.Explore>(
                        metadata = ListDetailSceneStrategy.listPane(detailPlaceholder = { DetailPlaceholder() }),
                    ) { route ->
                        val viewModel = hiltViewModel<CultureExplorerViewModel, CultureExplorerViewModel.Factory>(
                            creationCallback = { factory -> factory.create(route.category, route.query) }
                        )
                        val state by viewModel.uiState.collectAsStateWithLifecycle()
                        CultureExplorerScreen(
                            uiState = state,
                            onSearchQueryChange = viewModel::setSearchQuery,
                            onCategorySelect = viewModel::selectCategory,
                            onEraSelect = viewModel::selectEraFilter,
                            onItemClick = { navigator.openDetail(it.id, fromList = true) },
                            onClearFilters = viewModel::clearFilters,
                            selectedItemId = openItemId,
                            focusSearchOnOpen = route.focusSearch,
                        )
                    }

                    entry<Route.Festivals>(
                        metadata = ListDetailSceneStrategy.listPane(detailPlaceholder = { DetailPlaceholder() }),
                    ) {
                        val viewModel = hiltViewModel<FestivalsViewModel>()
                        val state by viewModel.uiState.collectAsStateWithLifecycle()
                        FestivalsScreen(
                            uiState = state,
                            onSeasonSelect = viewModel::setFilterSeason,
                            onFestivalClick = { navigator.openDetail(it.id, fromList = true) },
                            selectedItemId = openItemId,
                        )
                    }

                    entry<Route.Wishlist>(
                        metadata = ListDetailSceneStrategy.listPane(detailPlaceholder = { DetailPlaceholder() }),
                    ) {
                        val viewModel = hiltViewModel<WishlistViewModel>()
                        val state by viewModel.uiState.collectAsStateWithLifecycle()
                        WishlistScreen(
                            uiState = state,
                            onItemClick = { navigator.openDetail(it.id, fromList = true) },
                            onRemove = { viewModel.remove(it.id) },
                            onExploreClick = { navigator.selectTab(TopLevelTab.EXPLORE) },
                            selectedItemId = openItemId,
                        )
                    }

                    entry<Route.Detail>(metadata = ListDetailSceneStrategy.detailPane()) { route ->
                        val viewModel = hiltViewModel<CulturalDetailViewModel, CulturalDetailViewModel.Factory>(
                            creationCallback = { factory -> factory.create(route.itemId) }
                        )
                        val state by viewModel.uiState.collectAsStateWithLifecycle()
                        CulturalDetailScreen(
                            uiState = state,
                            onBackClick = { navigator.goBack() },
                            onWishlistToggle = viewModel::toggleWishlist,
                            onRelatedClick = { navigator.openDetail(it.id, fromList = false) },
                            onTagClick = { tag -> navigator.showSearchResults(tag) },
                            isFullScreen = !isWide,
                        )
                    }
                },
            )
        }
    }
}

/** Shown in the detail pane on tablets before anything is selected. */
@Composable
private fun DetailPlaceholder() {
    Box(
        Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.surfaceContainerLow),
        contentAlignment = Alignment.Center,
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
            AppLogo(size = 96.dp)
            Spacer(Modifier.height(16.dp))
            Text(stringResource(R.string.detail_placeholder_title), style = MaterialTheme.typography.titleMedium, textAlign = TextAlign.Center)
            Text(
                stringResource(R.string.detail_placeholder_message),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}
