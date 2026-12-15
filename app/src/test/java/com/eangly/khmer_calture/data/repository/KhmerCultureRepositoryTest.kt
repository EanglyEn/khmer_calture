package com.eangly.khmer_calture.data.repository

import com.eangly.khmer_calture.data.model.CategoryDetails
import com.eangly.khmer_calture.data.model.CultureCategory
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class KhmerCultureRepositoryTest {

    private lateinit var repository: KhmerCultureRepository

    @Before
    fun setUp() {
        repository = OfflineKhmerCultureRepository(KhmerCultureSampleData.items)
    }

    @Test
    fun getAllItems_returnsAllSampleItems() = runTest {
        val items = repository.getAllItems().first()
        assertTrue("Sample items count should be at least 30", items.size >= 30)
    }

    @Test
    fun getCategories_returnsAllTenCategories() {
        val categories = repository.getCategories()
        assertEquals(10, categories.size)
        assertTrue(categories.contains(CultureCategory.ARCHITECTURE))
        assertTrue(categories.contains(CultureCategory.DANCE))
        assertTrue(categories.contains(CultureCategory.FINE_ARTS))
        assertTrue(categories.contains(CultureCategory.CLOTHING))
        assertTrue(categories.contains(CultureCategory.FESTIVALS))
        assertTrue(categories.contains(CultureCategory.CUISINE))
        assertTrue(categories.contains(CultureCategory.INSTRUMENTS))
    }

    @Test
    fun getItemById_returnsCorrectItemForValidId() = runTest {
        val item = repository.getItemById("angkor_wat")
        assertNotNull(item)
        assertEquals("Angkor Wat", item?.title)
        assertEquals("ប្រាសាទអង្គរវត្ត", item?.khmerTitle)
        assertEquals(CultureCategory.ARCHITECTURE, item?.category)
        assertTrue(item?.details is CategoryDetails.Architecture)
    }

    @Test
    fun getItemById_returnsNullForInvalidId() = runTest {
        val item = repository.getItemById("non_existent_id")
        assertNull(item)
    }

    @Test
    fun getItemsByCategory_filtersCorrectlyForAllCategories() = runTest {
        for (category in CultureCategory.entries) {
            val categoryItems = repository.getItemsByCategory(category).first()
            assertTrue("Category ${category.name} should have items", categoryItems.isNotEmpty())
            assertTrue(
                "All items should belong to category ${category.name}",
                categoryItems.all { it.category == category }
            )
        }
    }

    @Test
    fun searchItems_byEnglishTitle() = runTest {
        val results = repository.searchItems("Bayon").first()
        assertTrue(results.isNotEmpty())
        assertTrue(results.any { it.id == "bayon_temple" })
    }

    @Test
    fun searchItems_byKhmerTitle() = runTest {
        val results = repository.searchItems("អាម៉ុកត្រី").first()
        assertTrue(results.isNotEmpty())
        assertTrue(results.any { it.id == "fish_amok" })
    }

    @Test
    fun searchItems_byTag() = runTest {
        val results = repository.searchItems("UNESCO").first()
        assertTrue(results.isNotEmpty())
        assertTrue(results.any { it.id == "angkor_wat" })
        assertTrue(results.any { it.id == "apsara_dance" })
    }

    @Test
    fun searchItems_byLocationProvince() = runTest {
        val results = repository.searchItems("Siem Reap").first()
        assertTrue(results.isNotEmpty())
        assertTrue(results.any { it.id == "angkor_wat" })
        assertTrue(results.any { it.id == "bayon_temple" })
        // Check that every result contains "Siem Reap" in title, description, tags, or location
        assertTrue(results.all { item ->
            item.title.contains("Siem Reap", ignoreCase = true) ||
            item.description.contains("Siem Reap", ignoreCase = true) ||
            item.tags.any { it.contains("Siem Reap", ignoreCase = true) } ||
            (item.location != null && (
                item.location.province.contains("Siem Reap", ignoreCase = true) ||
                item.location.name.contains("Siem Reap", ignoreCase = true) ||
                item.location.addressDetail?.contains("Siem Reap", ignoreCase = true) == true
            ))
        })
    }

    @Test
    fun searchItems_emptyQueryReturnsAll() = runTest {
        val allItems = repository.getAllItems().first()
        val searchResults = repository.searchItems("").first()
        assertEquals(allItems.size, searchResults.size)
    }

    @Test
    fun searchItems_nonMatchingQueryReturnsEmptyList() = runTest {
        val results = repository.searchItems("xyz_non_existent_query_12345").first()
        assertTrue(results.isEmpty())
    }

    @Test
    fun getFeaturedItems_returnsOnlyFeaturedItems() = runTest {
        val featuredItems = repository.getFeaturedItems().first()
        assertTrue(featuredItems.isNotEmpty())
        assertTrue(featuredItems.all { it.isFeatured })
    }

    @Test
    fun verifyDetailsTypeForSpecificCategoryItems() = runTest {
        val apsara = repository.getItemById("apsara_dance")
        assertNotNull(apsara)
        assertTrue(apsara?.details is CategoryDetails.Dance)

        val amok = repository.getItemById("fish_amok")
        assertNotNull(amok)
        assertTrue(amok?.details is CategoryDetails.Cuisine)

        val roneat = repository.getItemById("roneat_ek")
        assertNotNull(roneat)
        assertTrue(roneat?.details is CategoryDetails.Instruments)

        val krama = repository.getItemById("khmer_krama")
        assertNotNull(krama)
        assertTrue(krama?.details is CategoryDetails.Clothing)

        val sbek = repository.getItemById("sbek_thom")
        assertNotNull(sbek)
        assertTrue(sbek?.details is CategoryDetails.FineArts)

        val newYear = repository.getItemById("khmer_new_year")
        assertNotNull(newYear)
        assertTrue(newYear?.details is CategoryDetails.Festivals)
    }
}
