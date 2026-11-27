package com.eangly.khmer_calture.data.model

import com.eangly.khmer_calture.data.repository.KhmerCultureSampleData
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class PhotoCreditTest {

    private val items = KhmerCultureSampleData.items

    @Test
    fun everyItemHasAWikimediaPhoto() {
        items.forEach { item ->
            assertTrue("${item.id}: ${item.imageUrl}", item.imageUrl.startsWith("https://"))
            assertTrue("${item.id}: ${item.imageUrl}", "wikimedia.org" in item.imageUrl)
        }
    }

    @Test
    fun everyPhotoIsCreditedWithAuthorLicenceAndSource() {
        items.forEach { item ->
            val credit = item.imageCredit
            requireNotNull(credit) { "${item.id} has no photo credit" }
            assertTrue(item.id, credit.author.isNotBlank())
            assertTrue(item.id, credit.license.isNotBlank())
            assertTrue(item.id, credit.sourceUrl.startsWith("https://commons.wikimedia.org/wiki/File:"))
        }
    }

    @Test
    fun noTwoItemsShareAPhoto() {
        assertEquals(items.size, items.map { it.imageUrl }.toSet().size)
    }
}
