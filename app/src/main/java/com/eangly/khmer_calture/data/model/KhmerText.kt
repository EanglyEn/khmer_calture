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
    /** The era line of the quick facts, in Khmer. */
    val historicalEra: String? = null,
    /**
     * The detail section in Khmer: same kind as the item's own [CulturalItem.details] (numbers such
     * as hand gestures or days stay the same), or null to show the English one.
     */
    val details: CategoryDetails? = null,
)
