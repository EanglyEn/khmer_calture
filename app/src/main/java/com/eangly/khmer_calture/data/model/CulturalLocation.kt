package com.eangly.khmer_calture.data.model

import kotlinx.serialization.Serializable

@Serializable
data class CulturalLocation(
    val name: String,
    val province: String,
    val latitude: Double,
    val longitude: Double,
    val addressDetail: String? = null,
)
