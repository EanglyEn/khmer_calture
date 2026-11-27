package com.eangly.khmer_calture.ui.adaptive

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Category
import androidx.compose.material.icons.rounded.Event
import androidx.compose.material.icons.rounded.Explore
import androidx.compose.material.icons.rounded.MusicNote
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.adaptive.ExperimentalMaterial3AdaptiveApi
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfo
import androidx.compose.material3.adaptive.layout.ListDetailPaneScaffold
import androidx.compose.material3.adaptive.layout.ListDetailPaneScaffoldRole
import androidx.compose.material3.adaptive.navigation.rememberListDetailPaneScaffoldNavigator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.window.core.layout.WindowWidthSizeClass
import com.eangly.khmer_calture.ui.categories.CategoriesScreen
import com.eangly.khmer_calture.ui.detail.CulturalDetailScreen
import com.eangly.khmer_calture.ui.detail.CulturalDetailViewModel
import com.eangly.khmer_calture.ui.explorer.CultureExplorerScreen
import com.eangly.khmer_calture.ui.explorer.CultureExplorerViewModel
import com.eangly.khmer_calture.ui.festivals.FestivalsScreen
import com.eangly.khmer_calture.ui.festivals.FestivalsViewModel
import com.eangly.khmer_calture.ui.navigation.KhmerCultureDestination
import com.eangly.khmer_calture.ui.navigation.TopLevelDestination
import com.eangly.khmer_calture.ui.player.AudioPlayerScreen
import com.eangly.khmer_calture.ui.player.AudioPlayerViewModel
import com.eangly.khmer_calture.ui.player.MiniPlayerBar

@OptIn(ExperimentalMaterial3AdaptiveApi::class)
@Composable
fun KhmerCultureAdaptiveApp(
    explorerViewModel: CultureExplorerViewModel,
    detailViewModel: CulturalDetailViewModel,
    festivalsViewModel: FestivalsViewModel,
    playerViewModel: AudioPlayerViewModel,
    adaptiveViewModel: MainAdaptiveViewModel,
    modifier: Modifier = Modifier
) {
    val windowAdaptiveInfo = currentWindowAdaptiveInfo()
    val isExpanded = windowAdaptiveInfo.windowSizeClass.windowWidthSizeClass != WindowWidthSizeClass.COMPACT

    val mainState by adaptiveViewModel.uiState.collectAsStateWithLifecycle()
    val explorerState by explorerViewModel.uiState.collectAsStateWithLifecycle()
    val detailState by detailViewModel.uiState.collectAsStateWithLifecycle()
    val festivalsState by festivalsViewModel.uiState.collectAsStateWithLifecycle()
    val playerState by playerViewModel.uiState.collectAsStateWithLifecycle()

    val scaffoldNavigator = rememberListDetailPaneScaffoldNavigator<String>()

    LaunchedEffect(isExpanded) {
        adaptiveViewModel.updateScreenSize(isExpanded)
    }

    val currentTopLevel = mainState.currentTopLevel
    val currentDestination = mainState.currentDestination
    // Detail opened from Explorer lives inside the list/detail scaffold; from anywhere else
    // (e.g. Festivals) it is shown full-screen with a back arrow.
    val isDetailFromExplorer = currentDestination is KhmerCultureDestination.Detail &&
            mainState.detailOrigin is KhmerCultureDestination.Explorer

    // Keep the list/detail scaffold in sync with the app's destination. Without this the
    // scaffold stays on the list pane, so on phones (one pane) the detail never appears.
    LaunchedEffect(currentDestination) {
        when (currentDestination) {
            is KhmerCultureDestination.Detail ->
                scaffoldNavigator.navigateTo(ListDetailPaneScaffoldRole.Detail, currentDestination.itemId)
            is KhmerCultureDestination.Explorer ->
                scaffoldNavigator.navigateTo(ListDetailPaneScaffoldRole.List)
            else -> Unit
        }
    }

    // Back from a Detail screen returns to where it was opened from. On wide screens the
    // Explorer detail sits beside the list, so Back is left to the system there.
    BackHandler(
        enabled = currentDestination is KhmerCultureDestination.Detail &&
                (!isExpanded || !isDetailFromExplorer)
    ) {
        adaptiveViewModel.navigateBack()
    }

    Scaffold(
        bottomBar = {
            if (!isExpanded) {
                ColumnBottomNavigation(
                    currentDestination = currentTopLevel,
                    onSelectTab = { topLevel ->
                        adaptiveViewModel.navigateTo(topLevel.destination)
                    }
                )
            }
        },
        modifier = modifier
    ) { innerPadding ->
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            // Navigation Rail for Medium and Expanded Screens (Tablets / Foldables)
            if (isExpanded) {
                NavigationRail {
                    TopLevelDestination.entries.forEach { topLevel ->
                        NavigationRailItem(
                            selected = currentTopLevel == topLevel,
                            onClick = { adaptiveViewModel.navigateTo(topLevel.destination) },
                            icon = {
                                Icon(
                                    imageVector = getTopLevelIcon(topLevel),
                                    contentDescription = topLevel.title
                                )
                            },
                            label = { Text(topLevel.title) }
                        )
                    }
                }
            }

            // Main Content Area with Adaptive Scaffold
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxSize()
            ) {
                when (currentDestination) {
                    is KhmerCultureDestination.Categories -> {
                        CategoriesScreen(
                            onCategoryClick = { category ->
                                explorerViewModel.showCategory(category)
                                adaptiveViewModel.navigateTo(KhmerCultureDestination.Explorer(categoryKey = category.name))
                            }
                        )
                    }
                    is KhmerCultureDestination.Festivals -> {
                        FestivalsScreen(
                            uiState = festivalsState,
                            onSeasonSelect = { festivalsViewModel.setFilterSeason(it) },
                            onFestivalClick = { item ->
                                festivalsViewModel.selectFestival(item)
                                detailViewModel.setItemDirectly(item)
                                adaptiveViewModel.selectItemForDetail(item)
                                adaptiveViewModel.navigateTo(KhmerCultureDestination.Detail(item.id))
                            }
                        )
                    }
                    is KhmerCultureDestination.AudioPlayer -> {
                        AudioPlayerScreen(
                            uiState = playerState,
                            onTogglePlayPause = { playerViewModel.togglePlayPause() },
                            onSeekTo = { playerViewModel.seekTo(it) },
                            onNextTrack = { playerViewModel.nextTrack() },
                            onPreviousTrack = { playerViewModel.previousTrack() },
                            onVolumeChange = { playerViewModel.setVolume(it) },
                            onSpeedChange = { playerViewModel.setSpeed(it) },
                            onSelectTrack = { playerViewModel.playItem(it) }
                        )
                    }
                    is KhmerCultureDestination.Explorer, is KhmerCultureDestination.Detail -> if (
                        currentDestination is KhmerCultureDestination.Detail && !isDetailFromExplorer
                    ) {
                        CulturalDetailScreen(
                            uiState = detailState,
                            onBackClick = { adaptiveViewModel.navigateBack() },
                            onFavoriteToggle = { detailViewModel.toggleFavorite() },
                            onPlayAudioClick = { item ->
                                playerViewModel.playItem(item)
                                adaptiveViewModel.navigateTo(KhmerCultureDestination.AudioPlayer(item.id))
                            }
                        )
                    } else {
                        // Adaptive ListDetailPaneScaffold for Explorer & Detail
                        ListDetailPaneScaffold(
                            directive = scaffoldNavigator.scaffoldDirective,
                            value = scaffoldNavigator.scaffoldValue,
                            listPane = {
                                CultureExplorerScreen(
                                    uiState = explorerState,
                                    onSearchQueryChange = { explorerViewModel.setSearchQuery(it) },
                                    onCategorySelect = { explorerViewModel.selectCategory(it) },
                                    onEraSelect = { explorerViewModel.selectEraFilter(it) },
                                    onItemClick = { item ->
                                        explorerViewModel.selectItem(item)
                                        detailViewModel.setItemDirectly(item)
                                        adaptiveViewModel.selectItemForDetail(item)
                                        if (!isExpanded) {
                                            adaptiveViewModel.navigateTo(KhmerCultureDestination.Detail(item.id))
                                        }
                                    },
                                    onClearFilters = { explorerViewModel.clearFilters() }
                                )
                            },
                            detailPane = {
                                CulturalDetailScreen(
                                    uiState = detailState,
                                    onBackClick = if (!isExpanded) {
                                        { adaptiveViewModel.navigateBack() }
                                    } else null,
                                    onFavoriteToggle = { detailViewModel.toggleFavorite() },
                                    onPlayAudioClick = { item ->
                                        playerViewModel.playItem(item)
                                        adaptiveViewModel.navigateTo(KhmerCultureDestination.AudioPlayer(item.id))
                                    }
                                )
                            }
                        )
                    }
                }

                // Persistent Mini Player Bar overlay if audio is active
                if (playerState.currentItem != null && currentDestination !is KhmerCultureDestination.AudioPlayer) {
                    MiniPlayerBar(
                        uiState = playerState,
                        onTogglePlayPause = { playerViewModel.togglePlayPause() },
                        onClick = { adaptiveViewModel.navigateTo(KhmerCultureDestination.AudioPlayer()) },
                        modifier = Modifier.align(Alignment.BottomCenter)
                    )
                }
            }
        }
    }
}

@Composable
private fun ColumnBottomNavigation(
    currentDestination: TopLevelDestination,
    onSelectTab: (TopLevelDestination) -> Unit
) {
    NavigationBar {
        TopLevelDestination.entries.forEach { topLevel ->
            NavigationBarItem(
                selected = currentDestination == topLevel,
                onClick = { onSelectTab(topLevel) },
                icon = {
                    Icon(
                        imageVector = getTopLevelIcon(topLevel),
                        contentDescription = topLevel.title
                    )
                },
                label = { Text(topLevel.title) }
            )
        }
    }
}

private fun getTopLevelIcon(destination: TopLevelDestination): ImageVector {
    return when (destination) {
        TopLevelDestination.CATEGORIES -> Icons.Rounded.Category
        TopLevelDestination.EXPLORER -> Icons.Rounded.Explore
        TopLevelDestination.FESTIVALS -> Icons.Rounded.Event
        TopLevelDestination.PLAYER -> Icons.Rounded.MusicNote
    }
}
