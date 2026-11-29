package com.eangly.khmer_calture.data.repository

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class KhmerTranslationsTest {

    private val items = KhmerCultureSampleData.items

    @Test
    fun everyItemHasKhmerTexts() {
        items.forEach { item ->
            val khmer = requireNotNull(item.khmer) { "${item.id} has no Khmer text" }
            assertTrue(item.id, khmer.shortDescription.isNotBlank())
            assertTrue(item.id, khmer.description.isNotBlank())
            assertTrue(item.id, khmer.significance.isNotBlank())
        }
    }

    @Test
    fun khmerFunFacts_lineUpWithTheEnglishOnes() {
        // The "Did you know?" card picks a fact by position, so both lists must match one-to-one.
        items.forEach { item ->
            assertEquals(item.id, item.funFacts.size, item.khmer?.funFacts?.size)
        }
    }

    @Test
    fun translationsOnlyUseKnownItemIds() {
        val ids = items.map { it.id }.toSet()
        val unknown = KhmerTranslations.texts.keys - ids
        assertTrue("Unknown ids: $unknown", unknown.isEmpty())
    }

    @Test
    fun khmerTextsAreWrittenInKhmerScript() {
        // Khmer letters are in Unicode block U+1780–U+17FF.
        items.forEach { item ->
            val khmer = item.khmer ?: return@forEach
            assertTrue(item.id, khmer.description.any { it in 'ក'..'៿' })
        }
    }
}
