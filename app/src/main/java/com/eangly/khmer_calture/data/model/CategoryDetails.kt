package com.eangly.khmer_calture.data.model

import kotlinx.serialization.Serializable

@Serializable
sealed class CategoryDetails {

    @Serializable
    data class Architecture(
        val builtBy: String,
        val architecturalStyle: String,
        val unescoStatus: String? = null,
        val architecturalFeatures: List<String> = emptyList(),
        val constructionPeriod: String,
    ) : CategoryDetails()

    @Serializable
    data class Dance(
        val danceType: String,
        val costumeDetails: String,
        val handGesturesCount: Int? = null,
        val keyPerformances: List<String> = emptyList(),
        val unescoStatus: String? = null
    ) : CategoryDetails()

    @Serializable
    data class FineArts(
        val artMedium: String,
        val craftingProcess: List<String> = emptyList(),
        val historicalOrigin: String,
        val unescoStatus: String? = null
    ) : CategoryDetails()

    @Serializable
    data class Clothing(
        val garmentType: String,
        val material: String,
        val wearingOccasion: String,
        val genderTarget: String = "Unisex"
    ) : CategoryDetails()

    @Serializable
    data class Festivals(
        val seasonOrDate: String,
        val traditions: List<String> = emptyList(),
        val keyActivities: List<String> = emptyList(),
        val durationDays: Int
    ) : CategoryDetails()

    @Serializable
    data class Cuisine(
        val flavorProfile: String,
        val keyIngredients: List<String> = emptyList(),
        val recipeOverview: List<String> = emptyList(),
        val spiceLevel: String = "Mild"
    ) : CategoryDetails()

    @Serializable
    data class MartialArts(
        /** What kind of art or game it is, e.g. "Unarmed and armed close combat". */
        val discipline: String,
        val origin: String,
        val techniques: List<String> = emptyList(),
        val unescoStatus: String? = null,
    ) : CategoryDetails()

    @Serializable
    data class Literature(
        /** Script, epic poem, manuscript tradition... */
        val literaryForm: String,
        val writtenIn: String,
        val notableWorks: List<String> = emptyList(),
        val unescoStatus: String? = null,
    ) : CategoryDetails()

    @Serializable
    data class Customs(
        val practiceType: String,
        val whenPracticed: String,
        val meaning: String,
        /** The custom step by step, in order. */
        val howItsDone: List<String> = emptyList(),
    ) : CategoryDetails()

    @Serializable
    data class Instruments(
        val instrumentFamily: String,
        val materialsUsed: List<String> = emptyList(),
        val ensembleType: String,
        val playingMethod: String
    ) : CategoryDetails()
}
