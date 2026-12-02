package com.eangly.khmer_calture.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarDefaults
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.adaptive.ExperimentalMaterial3AdaptiveApi
import androidx.compose.material3.adaptive.navigation3.ListDetailSceneStrategy
import androidx.compose.material3.adaptive.navigation3.rememberListDetailSceneStrategy
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalWindowInfo
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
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
import com.eangly.khmer_calture.ui.about.AboutScreen
import com.eangly.khmer_calture.ui.components.AppLogo
import com.eangly.khmer_calture.ui.components.KhmerBackground
import com.eangly.khmer_calture.ui.components.LocalBottomBarPadding
import com.eangly.khmer_calture.ui.components.barColor
import com.eangly.khmer_calture.ui.components.deviceCanBlur
import com.eangly.khmer_calture.ui.components.glassHighlight
import com.eangly.khmer_calture.ui.components.glassStyle
import com.eangly.khmer_calture.ui.detail.CulturalDetailScreen
import com.eangly.khmer_calture.ui.detail.CulturalDetailViewModel
import com.eangly.khmer_calture.ui.explorer.CultureExplorerScreen
import com.eangly.khmer_calture.ui.explorer.CultureExplorerViewModel
import com.eangly.khmer_calture.ui.festivals.FestivalsScreen
import com.eangly.khmer_calture.ui.festivals.FestivalsViewModel
import com.eangly.khmer_calture.ui.home.HomeScreen
import com.eangly.khmer_calture.ui.home.HomeViewModel
import com.eangly.khmer_calture.ui.map.MapScreen
import com.eangly.khmer_calture.ui.navigation.AppNavigator
import com.eangly.khmer_calture.ui.navigation.Route
import com.eangly.khmer_calture.ui.navigation.TopLevelTab
import com.eangly.khmer_calture.ui.phrasebook.PhrasebookScreen
import com.eangly.khmer_calture.ui.quiz.QuizScreen
import com.eangly.khmer_calture.ui.quiz.QuizViewModel
import com.eangly.khmer_calture.ui.songs.SongsScreen
import com.eangly.khmer_calture.ui.songs.SongsViewModel
import com.eangly.khmer_calture.ui.theme.KhmerTheme
import com.eangly.khmer_calture.ui.theme.style
import com.eangly.khmer_calture.ui.wishlist.WishlistScreen
import com.eangly.khmer_calture.ui.wishlist.WishlistViewModel
import dev.chrisbanes.haze.hazeEffect
import dev.chrisbanes.haze.hazeSource
import dev.chrisbanes.haze.rememberHazeState

/** Width from which the app uses a navigation rail and shows list and detail side by side. */
private val WideLayoutMinWidth = 600.dp

/** Space around a floating tab bar (Liquid Glass style). */
private val FloatingBarMargin = 12.dp

@OptIn(ExperimentalMaterial3AdaptiveApi::class)
@Composable
fun KhmerCultureApp(
    modifier: Modifier = Modifier,
    /** An item to open right away (from a tapped festival reminder). */
    itemToOpen: String? = null,
    onItemOpened: () -> Unit = {},
) {
    val backStack = rememberNavBackStack(Route.Home)
    val navigator = remember(backStack) { AppNavigator(backStack) }
    LaunchedEffect(itemToOpen) {
        if (itemToOpen != null) {
            navigator.openDetail(itemToOpen, fromList = false)
            onItemOpened()
        }
    }
    val windowWidth = with(LocalDensity.current) { LocalWindowInfo.current.containerSize.width.toDp() }
    val isWide = windowWidth >= WideLayoutMinWidth
    val listDetailStrategy = rememberListDetailSceneStrategy<NavKey>()

    val currentTab = navigator.currentTab
    // Highlight the open item in lists that are visible beside it (tablets).
    val openItemId = (backStack.lastOrNull() as? Route.Detail)?.itemId

    val density = LocalDensity.current
    // Measured sizes of the tab bar and rail, so screens can keep clear of them.
    var bottomBarHeight by remember { mutableStateOf(0.dp) }
    var railWidth by remember { mutableStateOf(0.dp) }
    // On phones the tab bar is only for moving between the four tabs. Inner pages (an item, the
    // quiz, map, phrasebook, about) get the whole screen and use Back instead. Tablets keep the rail.
    val topRoute = backStack.lastOrNull() as? Route
    val showBottomBar = !isWide && topRoute != null && TopLevelTab.owning(topRoute) != null
    val bottomPadding = if (showBottomBar) {
        bottomBarHeight
    } else {
        WindowInsets.navigationBars.asPaddingValues().calculateBottomPadding()
    }

    val style = KhmerTheme.style
    // Live blur behind the bars: only for glass styles, and only on phones fast enough for it.
    // Elsewhere the bars are tinted (glass styles) or solid, which costs nothing while scrolling.
    val context = LocalContext.current
    val canBlur = remember(context) { deviceCanBlur(context) }
    val realBlur = style.glassBars && canBlur
    val hazeState = rememberHazeState()
    val barContainer = if (realBlur) Color.Transparent else barColor()
    val barGlass = if (realBlur) Modifier.hazeEffect(hazeState, glassStyle()) else Modifier
    val bottomInset = WindowInsets.navigationBars.asPaddingValues().calculateBottomPadding()

    CompositionLocalProvider(LocalBottomBarPadding provides bottomPadding) {
        Box(modifier.fillMaxSize()) {
            // The patterned background and the screens, drawn edge to edge. The tab bar sits on top.
            Box(Modifier.fillMaxSize().then(if (realBlur) Modifier.hazeSource(hazeState) else Modifier)) {
                KhmerBackground()
                Row(Modifier.fillMaxSize()) {
                    if (isWide) Spacer(Modifier.width(railWidth))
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
                                    onOpenScreen = { navigator.open(it) },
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
                                    onLearnedToggle = viewModel::toggleLearned,
                                    onFindSongs = { item -> navigator.open(Route.Songs(query = "${item.title} Khmer")) },
                                )
                            }

                            entry<Route.About> {
                                val viewModel = hiltViewModel<ItemsViewModel>()
                                val items by viewModel.items.collectAsStateWithLifecycle()
                                AboutScreen(items = items, onBack = { navigator.goBack() })
                            }

                            entry<Route.Quiz> {
                                val viewModel = hiltViewModel<QuizViewModel>()
                                val state by viewModel.uiState.collectAsStateWithLifecycle()
                                QuizScreen(
                                    uiState = state,
                                    onAnswer = viewModel::answer,
                                    onNext = viewModel::next,
                                    onRestart = viewModel::restart,
                                    onBack = { navigator.goBack() },
                                )
                            }

                            entry<Route.Map> {
                                val viewModel = hiltViewModel<ItemsViewModel>()
                                val items by viewModel.items.collectAsStateWithLifecycle()
                                MapScreen(
                                    items = items,
                                    onItemClick = { navigator.openDetail(it.id, fromList = false) },
                                    onBack = { navigator.goBack() },
                                )
                            }

                            entry<Route.Phrasebook> {
                                PhrasebookScreen(onBack = { navigator.goBack() })
                            }

                            entry<Route.Songs> { route ->
                                val viewModel = hiltViewModel<SongsViewModel, SongsViewModel.Factory>(
                                    creationCallback = { factory -> factory.create(route.query) }
                                )
                                val state by viewModel.uiState.collectAsStateWithLifecycle()
                                SongsScreen(
                                    uiState = state,
                                    onQueryChange = viewModel::setQuery,
                                    onSearch = viewModel::search,
                                    onSuggestion = viewModel::searchFor,
                                    onPlay = viewModel::play,
                                    onClosePlayer = viewModel::closePlayer,
                                    onBack = { navigator.goBack() },
                                )
                            }
                        },
                    )
                }
            }

            if (isWide) {
                NavigationRail(
                    containerColor = barContainer,
                    header = { AppLogo(size = 44.dp, modifier = Modifier.padding(vertical = 12.dp)) },
                    modifier = Modifier
                        .fillMaxHeight()
                        .onSizeChanged { railWidth = with(density) { it.width.toDp() } }
                        .then(barGlass),
                ) {
                    Spacer(Modifier.weight(1f))
                    TopLevelTab.entries.forEach { tab ->
                        val selected = tab == currentTab
                        NavigationRailItem(
                            selected = selected,
                            onClick = { navigator.selectTab(tab) },
                            icon = { Icon(tab.icon(selected, style.outlinedIcons), contentDescription = null) },
                            label = { Text(stringResource(tab.labelRes)) },
                            colors = if (style.tabPill) NavigationRailItemDefaults.colors() else NavigationRailItemDefaults.colors(
                                indicatorColor = Color.Transparent,
                                selectedIconColor = MaterialTheme.colorScheme.primary,
                                selectedTextColor = MaterialTheme.colorScheme.primary,
                            ),
                        )
                    }
                    Spacer(Modifier.weight(1f))
                }
            } else {
                val hairline = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f)
                val floating = style.floatingTabBar
                val capsule = RoundedCornerShape(style.cornerLarge)
                val highlight = glassHighlight()
                AnimatedVisibility(
                    visible = showBottomBar,
                    enter = slideInVertically { it } + fadeIn(),
                    exit = slideOutVertically { it } + fadeOut(),
                    modifier = Modifier.align(Alignment.BottomCenter),
                ) {
                    NavigationBar(
                        containerColor = barContainer,
                        // A floating bar keeps clear of the gesture area itself (see the padding below).
                        windowInsets = if (floating) WindowInsets(0) else NavigationBarDefaults.windowInsets,
                        modifier = Modifier
                            // Measured outside the margins, so screens keep clear of a floating bar too.
                            .onSizeChanged { bottomBarHeight = with(density) { it.height.toDp() } }
                            .then(
                                if (floating) {
                                    Modifier
                                        .padding(start = FloatingBarMargin, end = FloatingBarMargin, bottom = bottomInset + FloatingBarMargin)
                                        .clip(capsule)
                                        .border(highlight, capsule)
                                } else {
                                    Modifier
                                }
                            )
                            .then(barGlass)
                            .then(
                                if (floating) Modifier else Modifier.drawWithContent {
                                    drawContent()
                                    drawLine(hairline, Offset.Zero, Offset(size.width, 0f), strokeWidth = 1.dp.toPx())
                                }
                            ),
                    ) {
                        TopLevelTab.entries.forEach { tab ->
                            val selected = tab == currentTab
                            NavigationBarItem(
                                selected = selected,
                                onClick = { navigator.selectTab(tab) },
                                icon = { Icon(tab.icon(selected, style.outlinedIcons), contentDescription = null) },
                                label = {
                                    Text(
                                        stringResource(tab.labelRes),
                                        // Without a pill, the selected tab also gets a bolder label.
                                        fontWeight = if (selected && !style.tabPill) FontWeight.Bold else null,
                                    )
                                },
                                colors = if (style.tabPill) NavigationBarItemDefaults.colors() else NavigationBarItemDefaults.colors(
                                    indicatorColor = Color.Transparent,
                                    selectedIconColor = MaterialTheme.colorScheme.primary,
                                    selectedTextColor = MaterialTheme.colorScheme.primary,
                                ),
                            )
                        }
                    }
                }
            }
        }
    }
}

/** Shown in the detail pane on tablets before anything is selected. */
@Composable
private fun DetailPlaceholder() {
    Box(
        Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.surfaceContainerLow.copy(alpha = 0.5f)),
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
