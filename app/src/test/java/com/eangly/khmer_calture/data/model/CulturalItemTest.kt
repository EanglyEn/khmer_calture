package com.eangly.khmer_calture.data.model

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class CulturalItemTest {

    @Test
    fun testCultureCategoriesCountAndFromKey() {
        val categories = CultureCategory.entries
        assertEquals(10, categories.size)

        val architecture = CultureCategory.fromKey("ARCHITECTURE")
        assertNotNull(architecture)
        assertEquals("Architectural Wonders", architecture?.displayName)

        val cuisine = CultureCategory.fromKey("Khmer Cuisine")
        assertNotNull(cuisine)
        assertEquals(CultureCategory.CUISINE, cuisine)

        val invalid = CultureCategory.fromKey("UNKNOWN_CATEGORY")
        assertNull(invalid)
    }

    @Test
    fun testCulturalLocationCreation() {
        val location = CulturalLocation(
            name = "Angkor Archaeological Park",
            province = "Siem Reap",
            latitude = 13.4125,
            longitude = 103.8670,
            addressDetail = "Siem Reap, Cambodia"
        )
        assertEquals("Angkor Archaeological Park", location.name)
        assertEquals("Siem Reap", location.province)
        assertEquals(13.4125, location.latitude, 0.0001)
        assertEquals(103.8670, location.longitude, 0.0001)
        assertEquals("Siem Reap, Cambodia", location.addressDetail)
    }

    @Test
    fun testCategoryDetailsArchitecture() {
        val details = CategoryDetails.Architecture(
            builtBy = "King Suryavarman II",
            architecturalStyle = "Angkor Wat Style",
            unescoStatus = "UNESCO World Heritage Site (1992)",
            architecturalFeatures = listOf("Five lotus towers", "Bas-reliefs"),
            constructionPeriod = "12th Century"
        )
        assertEquals("King Suryavarman II", details.builtBy)
        assertEquals("Angkor Wat Style", details.architecturalStyle)
        assertEquals(2, details.architecturalFeatures.size)
    }

    @Test
    fun testCategoryDetailsDance() {
        val details = CategoryDetails.Dance(
            danceType = "Royal Classical Ballet",
            costumeDetails = "Golden Mokot crown and silk sampot",
            handGesturesCount = 4500,
            keyPerformances = listOf("Apsara Mera"),
            unescoStatus = "UNESCO Intangible Heritage"
        )
        assertEquals("Royal Classical Ballet", details.danceType)
        assertEquals(4500, details.handGesturesCount)
    }

    @Test
    fun testCategoryDetailsFineArts() {
        val details = CategoryDetails.FineArts(
            artMedium = "Cowhide leather",
            craftingProcess = listOf("Curing", "Chiseling", "Dyeing"),
            historicalOrigin = "Angkorian court",
            unescoStatus = "UNESCO"
        )
        assertEquals("Cowhide leather", details.artMedium)
        assertEquals(3, details.craftingProcess.size)
    }

    @Test
    fun testCategoryDetailsClothing() {
        val details = CategoryDetails.Clothing(
            garmentType = "Ceremonial Garment",
            material = "Golden Silk",
            wearingOccasion = "Weddings",
            genderTarget = "Unisex"
        )
        assertEquals("Golden Silk", details.material)
        assertEquals("Unisex", details.genderTarget)
    }

    @Test
    fun testCategoryDetailsFestivals() {
        val details = CategoryDetails.Festivals(
            seasonOrDate = "April 13-16",
            traditions = listOf("Srang Preah", "Phnom Sandik"),
            keyActivities = listOf("Angkor Sankranta"),
            durationDays = 3
        )
        assertEquals(3, details.durationDays)
        assertEquals(2, details.traditions.size)
    }

    @Test
    fun testCategoryDetailsCuisine() {
        val details = CategoryDetails.Cuisine(
            flavorProfile = "Creamy lemongrass curry",
            keyIngredients = listOf("Fish", "Kroeung", "Coconut milk"),
            recipeOverview = listOf("Pound Kroeung", "Steam in banana leaves"),
            spiceLevel = "Mild"
        )
        assertEquals("Mild", details.spiceLevel)
        assertEquals(3, details.keyIngredients.size)
    }

    @Test
    fun testCategoryDetailsInstruments() {
        val details = CategoryDetails.Instruments(
            instrumentFamily = "Percussion Idiophone",
            materialsUsed = listOf("Rosewood", "Teak"),
            ensembleType = "Pinpeat Orchestra",
            playingMethod = "Struck with mallets"
        )
        assertEquals("Pinpeat Orchestra", details.ensembleType)
        assertEquals("Struck with mallets", details.playingMethod)
    }

    @Test
    fun testCulturalItemConstructionAndCopy() {
        val item = CulturalItem(
            id = "test_item",
            title = "Test Item",
            khmerTitle = "សាកល្បង",
            category = CultureCategory.ARCHITECTURE,
            shortDescription = "Short desc",
            description = "Long description",
            historicalEra = "Modern",
            imageUrl = "https://example.com/image.jpg",
            audioUrl = "audio/sample.mp3",
            significance = "High cultural importance",
            tags = listOf("Test", "Culture"),
            isFeatured = true,
            rating = 4.9,
            details = CategoryDetails.Architecture(
                builtBy = "Unknown",
                architecturalStyle = "Modern",
                constructionPeriod = "21st Century"
            )
        )

        assertEquals("test_item", item.id)
        assertEquals("Test Item", item.title)
        assertEquals("សាកល្បង", item.khmerTitle)
        assertTrue(item.isFeatured)
        assertEquals(4.9, item.rating, 0.001)

        val updatedItem = item.copy(title = "Updated Title")
        assertEquals("Updated Title", updatedItem.title)
        assertEquals("test_item", updatedItem.id)
    }
}
