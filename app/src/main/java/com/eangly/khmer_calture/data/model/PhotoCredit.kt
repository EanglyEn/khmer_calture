package com.eangly.khmer_calture.data.model

import kotlinx.serialization.Serializable

@Serializable
data class PhotoCredit(
    val author: String,
    val license: String,
    val sourceUrl: String,
)
