package com.eangly.khmer_calture.ui.navigation

import androidx.navigation3.runtime.NavKey
import com.eangly.khmer_calture.data.model.CultureCategory
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class AppNavigatorTest {

    private val backStack = mutableListOf<NavKey>(Route.Home)
    private val navigator = AppNavigator(backStack)

    @Test
    fun selectingATab_keepsHomeUnderneath() {
        navigator.selectTab(TopLevelTab.FESTIVALS)

        assertEquals(listOf(Route.Home, Route.Festivals), backStack)
        assertEquals(TopLevelTab.FESTIVALS, navigator.currentTab)
    }

    @Test
    fun detail_belongsToTheTabItWasOpenedFrom() {
        navigator.selectTab(TopLevelTab.WISHLIST)
        navigator.openDetail("angkor_wat", fromList = true)

        assertEquals(TopLevelTab.WISHLIST, navigator.currentTab)
        assertTrue(navigator.goBack())
        assertEquals(Route.Wishlist, backStack.last())
    }

    @Test
    fun back_walksDownToHome_thenLetsTheAppClose() {
        navigator.openExplore(category = CultureCategory.DANCE)
        navigator.openDetail("apsara_dance", fromList = true)

        assertTrue(navigator.goBack())
        assertEquals(Route.Explore(category = CultureCategory.DANCE), backStack.last())
        assertTrue(navigator.goBack())
        assertEquals(Route.Home, backStack.last())
        assertFalse(navigator.goBack())
    }

    @Test
    fun tappingAnotherItemInAList_replacesTheOpenDetail() {
        navigator.selectTab(TopLevelTab.EXPLORE)
        navigator.openDetail("angkor_wat", fromList = true)
        navigator.openDetail("bayon_temple", fromList = true)

        assertEquals(listOf(Route.Home, Route.Explore(), Route.Detail("bayon_temple")), backStack)
    }

    @Test
    fun relatedItemFromADetail_stacksSoBackReturnsToTheFirst() {
        navigator.openDetail("angkor_wat", fromList = false)
        navigator.openDetail("bayon_temple", fromList = false)

        navigator.goBack()
        assertEquals(Route.Detail("angkor_wat"), backStack.last())
    }

    @Test
    fun topicSearchFromADetail_backReturnsToThatDetail() {
        navigator.selectTab(TopLevelTab.WISHLIST)
        navigator.openDetail("apsara_dance", fromList = true)
        navigator.showSearchResults("Pinpeat")

        assertEquals(TopLevelTab.EXPLORE, navigator.currentTab)
        navigator.goBack()
        assertEquals(Route.Detail("apsara_dance"), backStack.last())
        assertEquals(TopLevelTab.WISHLIST, navigator.currentTab)
    }

    @Test
    fun reselectingTheCurrentTab_popsToItsRoot() {
        navigator.selectTab(TopLevelTab.EXPLORE)
        navigator.openDetail("angkor_wat", fromList = false)
        navigator.openDetail("bayon_temple", fromList = false)

        navigator.selectTab(TopLevelTab.EXPLORE)

        assertEquals(listOf(Route.Home, Route.Explore()), backStack)
    }
}
