package com.eangly.khmer_calture.data.repository

import org.junit.Assert.assertEquals
import org.junit.Test

class RecentlyViewedTest {

    @Test
    fun viewingMovesTheItemToTheFront_withoutDuplicates() {
        val list = RecentlyViewedRepository.updated(listOf("a", "b", "c"), "b")
        assertEquals(listOf("b", "a", "c"), list)
    }

    @Test
    fun onlyTheMostRecentTenAreKept() {
        var list = emptyList<String>()
        (1..12).forEach { list = RecentlyViewedRepository.updated(list, "item$it") }

        assertEquals(RecentlyViewedRepository.MAX_RECENT, list.size)
        assertEquals("item12", list.first())
        assertEquals("item3", list.last())
    }
}
