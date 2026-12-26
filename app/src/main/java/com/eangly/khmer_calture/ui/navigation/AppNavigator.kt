package com.eangly.khmer_calture.ui.navigation

import androidx.navigation3.runtime.NavKey
import com.eangly.khmer_calture.data.model.CultureCategory

class AppNavigator(private val backStack: MutableList<NavKey>) {
    val currentTab: TopLevelTab
        get() = backStack.asReversed().firstNotNullOfOrNull { (it as? Route)?.let { route -> TopLevelTab.owning(route) } }
            ?: TopLevelTab.HOME

    fun selectTab(tab: TopLevelTab) {
        if (tab == currentTab) {
            while (backStack.size > 1 && (backStack.last() as? Route)?.let(tab::isRootOf) != true) {
                backStack.removeAt(backStack.lastIndex)
            }
        } else {
            resetTo(tab.route)
        }
    }

    fun openExplore(category: CultureCategory? = null, query: String = "", focusSearch: Boolean = false) {
        resetTo(Route.Explore(category = category, query = query, focusSearch = focusSearch))
    }

    fun showSearchResults(query: String) {
        backStack.add(Route.Explore(query = query))
    }

    fun openDetail(itemId: String, fromList: Boolean) {
        val top = backStack.lastOrNull()
        if (top is Route.Detail && top.itemId == itemId) return
        if (fromList && top is Route.Detail) {
            backStack[backStack.lastIndex] = Route.Detail(itemId)
        } else {
            backStack.add(Route.Detail(itemId))
        }
    }

    fun open(route: Route) {
        if (backStack.lastOrNull() != route) backStack.add(route)
    }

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
