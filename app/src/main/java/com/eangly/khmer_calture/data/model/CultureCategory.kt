package com.eangly.khmer_calture.data.model

import kotlinx.serialization.Serializable

@Serializable
enum class CultureCategory(
    val displayName: String,
    val khmerName: String,
    val iconName: String,
    val description: String
) {
    ARCHITECTURE(
        displayName = "Architectural Wonders",
        khmerName = "ប្រាសាទ និងស្ថាបត្យកម្ម",
        iconName = "Castle",
        description = "Ancient stone temples, royal palaces, and monumental Khmer architecture."
    ),
    DANCE(
        displayName = "Traditional Dance",
        khmerName = "របាំប្រពៃណី",
        iconName = "PerformingArts",
        description = "Royal Apsara dance, sacred ballets, and folk dances celebrating harvests and legends."
    ),
    FINE_ARTS(
        displayName = "Fine Arts & Crafts",
        khmerName = "សិល្បៈទស្សនីយភាព និងសិប្បកម្ម",
        iconName = "Palette",
        description = "Shadow theater (Sbek Thom), stone carving, silver repoussé, and pottery."
    ),
    CLOTHING(
        displayName = "Traditional Clothing",
        khmerName = "សម្លៀកបំពាក់ និងសូត្រខ្មែរ",
        iconName = "Checkroom",
        description = "Golden silk Sampot, Hol & Pidau textiles, ceremonial attire, and iconic Krama."
    ),
    FESTIVALS(
        displayName = "Festivals & Ceremonies",
        khmerName = "ពិធីបុណ្យ និងប្រពៃណី",
        iconName = "Event",
        description = "Choul Chnam Thmey, Phchum Ben, Bon Om Touk, and ancestral rituals."
    ),
    CUISINE(
        displayName = "Khmer Cuisine",
        khmerName = "ម្ហូបអាហារខ្មែរ",
        iconName = "Restaurant",
        description = "Authentic Khmer flavors: Fish Amok, Samlor Korko, Nom Banh Chok, and street delights."
    ),
    INSTRUMENTS(
        displayName = "Traditional Instruments",
        khmerName = "ឧបករណ៍តន្ត្រីបុរាណ",
        iconName = "MusicNote",
        description = "Pinpeat and Mahori instruments including Roneat, Chapei Dang Veng, and Tro."
    );

    companion object {
        fun fromKey(key: String): CultureCategory? {
            return entries.firstOrNull {
                it.name.equals(key, ignoreCase = true) ||
                it.displayName.equals(key, ignoreCase = true)
            }
        }
    }
}
