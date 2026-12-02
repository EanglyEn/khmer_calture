package com.eangly.khmer_calture.ui.navigation

import androidx.navigation3.runtime.NavKey
import com.eangly.khmer_calture.data.model.CultureCategory
import kotlinx.serialization.Serializable

/** Every screen in the app. Kept on a saveable back stack, so it survives rotation and process death. */
@Serializable
sealed interface Route : NavKey {

    @Serializable
    data object Home : Route

    /** Explore list, optionally opened with a category or search applied, or with the keyboard up. */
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

    /** About the app: version, credits for every photo, libraries and the privacy policy. */
    @Serializable
    data object About : Route

    /** A short quiz built from the items: guess the photo, find the category. */
    @Serializable
    data object Quiz : Route

    /** Every item with a place, as pins on a map of Cambodia. */
    @Serializable
    data object Map : Route

    /** Everyday Khmer phrases with pronunciation. */
    @Serializable
    data object Phrasebook : Route

    /** Khmer songs from YouTube, optionally opened with a search already run. */
    @Serializable
    data class Songs(val query: String = "") : Route
}
