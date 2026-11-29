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
    ),
    MARTIAL_ARTS(
        displayName = "Martial Arts & Sports",
        khmerName = "ក្បាច់គុន និងកីឡាប្រពៃណី",
        iconName = "SportsMartialArts",
        description = "Kun Lbokator, Kun Khmer boxing, and the tug-of-war games of Khmer New Year."
    ),
    LITERATURE(
        displayName = "Language & Literature",
        khmerName = "ភាសា និងអក្សរសិល្ប៍",
        iconName = "MenuBook",
        description = "The Khmer script, the Reamker epic, and palm-leaf manuscripts kept in pagodas."
    ),
    BELIEFS(
        displayName = "Beliefs & Customs",
        khmerName = "ជំនឿ និងទំនៀមទម្លាប់",
        iconName = "Temple",
        description = "The sampeah greeting, Khmer weddings, spirit houses, and life with the monks."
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
