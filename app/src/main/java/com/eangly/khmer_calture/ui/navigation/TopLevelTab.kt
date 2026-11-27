package com.eangly.khmer_calture.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.FavoriteBorder
import androidx.compose.material.icons.rounded.Explore
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.ui.graphics.vector.ImageVector
import com.eangly.khmer_calture.ui.icons.KhmerIcons

/**
 * The tabs in the bottom bar (phones) or navigation rail (tablets). Icons stay filled; the selected
 * tab is shown by the indicator pill, except Saved, whose heart fills in when selected.
 */
enum class TopLevelTab(
    val label: String,
    val khmerLabel: String,
    val route: Route,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
) {
    HOME("Home", "ទំព័រដើម", Route.Home, KhmerIcons.Angkor, KhmerIcons.Angkor),
    EXPLORE("Explore", "ស្វែងយល់", Route.Explore(), Icons.Rounded.Explore, Icons.Rounded.Explore),
    FESTIVALS("Festivals", "ពិធីបុណ្យ", Route.Festivals, KhmerIcons.Lotus, KhmerIcons.Lotus),
    SAVED("Saved", "រក្សាទុក", Route.Saved, Icons.Rounded.Favorite, Icons.Rounded.FavoriteBorder);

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
