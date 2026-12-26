package com.eangly.khmer_calture.ui.navigation

import androidx.annotation.StringRes
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Explore
import androidx.compose.material.icons.rounded.Explore
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.FavoriteBorder
import androidx.compose.ui.graphics.vector.ImageVector
import com.eangly.khmer_calture.R
import com.eangly.khmer_calture.ui.icons.KhmerIcons

enum class TopLevelTab(
    @param:StringRes val labelRes: Int,
    val route: Route,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val outlinedIcon: ImageVector = unselectedIcon,
) {
    HOME(R.string.tab_home, Route.Home, KhmerIcons.Angkor, KhmerIcons.Angkor),
    EXPLORE(R.string.tab_explore, Route.Explore(), Icons.Rounded.Explore, Icons.Rounded.Explore, Icons.Outlined.Explore),
    FESTIVALS(R.string.tab_festivals, Route.Festivals, KhmerIcons.Lotus, KhmerIcons.Lotus),
    WISHLIST(R.string.tab_wishlist, Route.Wishlist, Icons.Rounded.Favorite, Icons.Rounded.FavoriteBorder);

    fun icon(selected: Boolean, outlinedStyle: Boolean): ImageVector = when {
        selected -> selectedIcon
        outlinedStyle -> outlinedIcon
        else -> unselectedIcon
    }

    fun isRootOf(route: Route): Boolean = when (this) {
        HOME -> route is Route.Home
        EXPLORE -> route is Route.Explore
        FESTIVALS -> route is Route.Festivals
        WISHLIST -> route is Route.Wishlist
    }

    companion object {
        fun owning(route: Route): TopLevelTab? = entries.firstOrNull { it.isRootOf(route) }
    }
}
