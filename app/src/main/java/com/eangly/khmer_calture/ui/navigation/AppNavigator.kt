package com.eangly.khmer_calture.ui.navigation

import androidx.navigation3.runtime.NavKey
import com.eangly.khmer_calture.data.model.CultureCategory

/**
 * All navigation goes through here, so the back stack always has a predictable shape:
 *
 * - Home is always at the bottom, so Back from any tab returns Home before leaving the app.
 * - A tab's root sits directly above Home: `[Home, Explore, Detail…]`.
 * - Detail screens stack on top of the tab they were opened from.
 *
 * [backStack] is snapshot-state (a Navigation 3 `NavBackStack`), so reading [currentTab] in
 * Compose recomposes when it changes.
 */
class AppNavigator(private val backStack: MutableList<NavKey>) {

    /** The tab that owns the screen on top (a Detail belongs to the tab below it). */
    val currentTab: TopLevelTab
        get() = backStack.asReversed().firstNotNullOfOrNull { TopLevelTab.owning(it as Route) }
            ?: TopLevelTab.HOME

    fun selectTab(tab: TopLevelTab) {
        if (tab == currentTab) {
            // Re-selecting the current tab pops back to its root (e.g. Detail → Explore list).
            while (backStack.size > 1 && !tab.isRootOf(backStack.last() as Route)) {
                backStack.removeAt(backStack.lastIndex)
            }
        } else {
            resetTo(tab.route)
        }
    }

    /** Opens the Explore tab with a category or search already applied, or ready to type. */
    fun openExplore(category: CultureCategory? = null, query: String = "", focusSearch: Boolean = false) {
        resetTo(Route.Explore(category = category, query = query, focusSearch = focusSearch))
    }

    /**
     * Shows search results on top of the current screen (e.g. tapping a topic on a detail page),
     * so Back returns to where the user was instead of resetting to Home.
     */
    fun showSearchResults(query: String) {
        backStack.add(Route.Explore(query = query))
    }

    /**
     * Opens an item's detail.
     * @param fromList true when tapped in a list. On tablets the list stays visible beside the
     * detail, so tapping another item replaces the detail instead of piling up a long Back history.
     */
    fun openDetail(itemId: String, fromList: Boolean) {
        val top = backStack.lastOrNull()
        if (top is Route.Detail && top.itemId == itemId) return
        if (fromList && top is Route.Detail) {
            backStack[backStack.lastIndex] = Route.Detail(itemId)
        } else {
            backStack.add(Route.Detail(itemId))
        }
    }

    /** Opens a screen on top of the current one (About, Quiz, Map, Phrasebook); Back returns. */
    fun open(route: Route) {
        if (backStack.lastOrNull() != route) backStack.add(route)
    }

    /** Returns false when already at the start (the system should then close the app). */
    fun goBack(): Boolean {
        if (backStack.size <= 1) return false
        backStack.removeAt(backStack.lastIndex)
        return true
    }

    private fun resetTo(route: Route) {
        backStack.clear()
        backStack.add(Route.Home)
        if (route != Route.Home) backStack.add(route)
    }
}
