package com.eangly.khmer_calture.data.model

import kotlinx.serialization.Serializable

/**
 * Who took a photo and under which licence. Wikimedia Commons licences (CC BY, CC BY-SA) require
 * this to be shown with the photo; public-domain and CC0 photos are credited as a courtesy.
 */
@Serializable
data class PhotoCredit(
    val author: String,
    val license: String,
    /** The photo's Wikimedia Commons page (where it came from), with full licence details. */
    val sourceUrl: String,
)
