package com.eangly.khmer_calture.domain

import com.eangly.khmer_calture.data.repository.KhmerCultureSampleData
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class SearchMatcherTest {

    private val items = KhmerCultureSampleData.items

    private fun idsFor(query: String) = items.filter { SearchMatcher.matches(it, query) }.map { it.id }

    @Test
    fun otherSpellingsOfKhmerWords_findTheItem() {
        assertTrue("pchum_ben" in idsFor("Phchum Ben"))
        assertTrue("pchum_ben" in idsFor("pchum-ben"))
        assertTrue("water_festival" in idsFor("bon om tuk"))
        assertTrue("khmer_krama" in idsFor("kroma"))
        assertTrue("kun_lbokator" in idsFor("Bokator"))
        assertTrue("khmer_new_year" in idsFor("chol chnam thmey"))
        assertTrue("angkor_wat" in idsFor("angkorwat"))
    }

    @Test
    fun khmerScriptStillMatchesTitles() {
        assertTrue("angkor_wat" in idsFor("អង្គរវត្ត"))
    }

    @Test
    fun soundKey_ignoresSpacesAccentsAndSilentH() {
        assertEquals(SearchMatcher.soundKey("Phchum Ben"), SearchMatcher.soundKey("pchum ben"))
        assertEquals(SearchMatcher.soundKey("Prasat Thom"), SearchMatcher.soundKey("prasat tom"))
        assertEquals("tuk", SearchMatcher.soundKey("Touk"))
    }

    @Test
    fun nonsenseFindsNothing() {
        assertTrue(idsFor("xyz_no_such_thing").isEmpty())
        assertFalse(items.any { SearchMatcher.matches(it, "qqqq") })
    }

    @Test
    fun everyAliasBelongsToARealItem() {
        val ids = items.map { it.id }.toSet()
        assertTrue(SearchMatcher.aliases.keys.all { it in ids })
    }
}
