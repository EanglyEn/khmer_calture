package com.eangly.khmer_calture.ui.navigation

import androidx.navigation3.runtime.NavKey
import com.eangly.khmer_calture.data.model.CultureCategory
import kotlinx.serialization.Serializable

@Serializable
sealed interface Route : NavKey {
    @Serializable
    data object Home : Route

    @Serializable
    data class Explore(
        val category: CultureCategory? = null,
        val query: String = "",
        val focusSearch: Boolean = false,
    ) : Route

    @Serializable
    data object Festivals : Route

    @Serializable
    data object Wishlist : Route

    @Serializable
    data class Detail(val itemId: String) : Route

    @Serializable
    data object About : Route

    @Serializable
    data object Quiz : Route

    @Serializable
    data object Map : Route

    @Serializable
    data object Phrasebook : Route

    @Serializable
    data class Songs(val query: String = "") : Route
}
