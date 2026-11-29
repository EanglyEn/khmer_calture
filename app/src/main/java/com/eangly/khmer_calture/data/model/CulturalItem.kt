package com.eangly.khmer_calture.data.model

import kotlinx.serialization.Serializable

@Serializable
data class CulturalItem(
    val id: String,
    val title: String,
    val khmerTitle: String,
    val category: CultureCategory,
    val shortDescription: String,
    val description: String,
    val historicalEra: String,
    val location: CulturalLocation? = null,
    val imageUrl: String,
    val imageCredit: PhotoCredit? = null,
    /** A recording to listen to on the detail page (streamed), with its [audioCredit]. */
    val audioUrl: String? = null,
    val audioCredit: PhotoCredit? = null,
    val videoUrl: String? = null,
    val funFacts: List<String> = emptyList(),
    val significance: String,
    val tags: List<String> = emptyList(),
    val isFeatured: Boolean = false,
    val rating: Double = 5.0,
    val details: CategoryDetails,
    /** Longer texts in Khmer; see [KhmerText]. Null until translated. */
    val khmer: KhmerText? = null,
)
