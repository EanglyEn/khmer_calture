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

    @Test
    fun everyItemHasKhmerDetailsOfTheSameKind_andAKhmerEra() {
        items.forEach { item ->
            val khmer = requireNotNull(item.khmer) { item.id }
            val details = requireNotNull(khmer.details) { "${item.id} has no Khmer details" }
            assertEquals(item.id, item.details::class, details::class)
            assertTrue(item.id, khmer.historicalEra.orEmpty().any { it in 'ក'..'៿' })
        }
    }

    @Test
    fun khmerDetailLists_lineUpWithTheEnglishOnes() {
        // Same number of features, ingredients, steps... so nothing is lost in translation.
        fun sizes(d: com.eangly.khmer_calture.data.model.CategoryDetails): List<Int> = when (d) {
            is com.eangly.khmer_calture.data.model.CategoryDetails.Architecture -> listOf(d.architecturalFeatures.size)
            is com.eangly.khmer_calture.data.model.CategoryDetails.Dance -> listOf(d.keyPerformances.size, d.handGesturesCount ?: -1)
            is com.eangly.khmer_calture.data.model.CategoryDetails.FineArts -> listOf(d.craftingProcess.size)
            is com.eangly.khmer_calture.data.model.CategoryDetails.Clothing -> emptyList()
            is com.eangly.khmer_calture.data.model.CategoryDetails.Festivals -> listOf(d.traditions.size, d.keyActivities.size, d.durationDays)
            is com.eangly.khmer_calture.data.model.CategoryDetails.Cuisine -> listOf(d.keyIngredients.size, d.recipeOverview.size)
            is com.eangly.khmer_calture.data.model.CategoryDetails.Instruments -> listOf(d.materialsUsed.size)
            is com.eangly.khmer_calture.data.model.CategoryDetails.MartialArts -> listOf(d.techniques.size)
            is com.eangly.khmer_calture.data.model.CategoryDetails.Literature -> listOf(d.notableWorks.size)
            is com.eangly.khmer_calture.data.model.CategoryDetails.Customs -> listOf(d.howItsDone.size)
        }
        items.forEach { item ->
            assertEquals(item.id, sizes(item.details), sizes(requireNotNull(item.khmer?.details)))
        }
    }

    @Test
    fun detailTranslationsOnlyUseKnownItemIds() {
        val ids = items.map { it.id }.toSet()
        assertTrue((KhmerDetailTranslations.details.keys - ids).isEmpty())
    }
}
