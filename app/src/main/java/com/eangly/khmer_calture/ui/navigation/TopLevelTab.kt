package com.eangly.khmer_calture.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.CalendarMonth
import androidx.compose.material.icons.outlined.Explore
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.rounded.CalendarMonth
import androidx.compose.material.icons.rounded.Explore
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.Home
import androidx.compose.ui.graphics.vector.ImageVector

/** The tabs in the bottom bar (phones) or navigation rail (tablets). */
enum class TopLevelTab(
    val label: String,
    val khmerLabel: String,
    val route: Route,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
) {
    HOME("Home", "ទំព័រដើម", Route.Home, Icons.Rounded.Home, Icons.Outlined.Home),
    EXPLORE("Explore", "ស្វែងយល់", Route.Explore(), Icons.Rounded.Explore, Icons.Outlined.Explore),
    FESTIVALS("Festivals", "ពិធីបុណ្យ", Route.Festivals, Icons.Rounded.CalendarMonth, Icons.Outlined.CalendarMonth),
    SAVED("Saved", "រក្សាទុក", Route.Saved, Icons.Rounded.Favorite, Icons.Outlined.FavoriteBorder);

    /** True if [route] is this tab's own root screen. */
    fun isRootOf(route: Route): Boolean = when (this) {
        HOME -> route is Route.Home
        EXPLORE -> route is Route.Explore
        FESTIVALS -> route is Route.Festivals
        SAVED -> route is Route.Saved
    }

    companion object {
        fun owning(route: Route): TopLevelTab? = entries.firstOrNull { it.isRootOf(route) }
    }
}
