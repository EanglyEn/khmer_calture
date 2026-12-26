package com.eangly.khmer_calture.data.model

import androidx.annotation.StringRes

data class Phrase(
    val khmer: String,
    val romanized: String,
    val english: String,
    val note: String? = null,
)

data class PhraseGroup(@param:StringRes val titleRes: Int, val phrases: List<Phrase>)
