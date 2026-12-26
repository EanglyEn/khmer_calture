package com.eangly.khmer_calture.data.model

import kotlinx.serialization.Serializable

@Serializable
data class KhmerText(
    val shortDescription: String,
    val description: String,
    val significance: String,
    val funFacts: List<String> = emptyList(),
    val historicalEra: String? = null,
    val details: CategoryDetails? = null,
)
