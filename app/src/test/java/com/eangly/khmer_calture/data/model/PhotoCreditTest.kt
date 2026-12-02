package com.eangly.khmer_calture.data.model

import com.eangly.khmer_calture.data.repository.KhmerCultureSampleData
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File

class PhotoCreditTest {

    private val items = KhmerCultureSampleData.items

    @Test
    fun everyPhotoIsBuiltIntoTheApp() {
        items.forEach { item ->
            assertEquals(item.id, "file:///android_asset/photos/${item.id}.webp", item.imageUrl)
            // Unit tests run from the app module folder.
            assertTrue("missing ${item.imageUrl}", File("src/main/assets/photos/${item.id}.webp").isFile)
        }
    }

    @Test
    fun everyBuiltInAudioFileExists() {
        items.mapNotNull { it.audioUrl }.forEach { url ->
            assertTrue(url, url.startsWith("file:///android_asset/"))
            assertTrue("missing $url", File("src/main/assets/" + url.removePrefix("file:///android_asset/")).isFile)
        }
    }

    @Test
    fun noPhotoIsLeftWithoutAnItem() {
        val photos = File("src/main/assets/photos").list().orEmpty().map { it.removeSuffix(".webp") }.toSet()
        assertEquals(items.map { it.id }.toSet(), photos)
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
