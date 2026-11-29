package com.eangly.khmer_calture.data.model

import kotlinx.serialization.Serializable

/**
 * An item's longer texts in Khmer, shown when the app language is Khmer. Anything missing falls
 * back to the English text. [funFacts] must line up one-to-one with the English fun facts, or the
 * English ones are shown instead (so the "Did you know?" fact always matches its item).
 */
@Serializable
data class KhmerText(
    val shortDescription: String,
    val description: String,
    val significance: String,
    val funFacts: List<String> = emptyList(),
)
