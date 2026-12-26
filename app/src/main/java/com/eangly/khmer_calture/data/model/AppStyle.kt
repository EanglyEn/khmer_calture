package com.eangly.khmer_calture.data.model

enum class AppStyle {
    ANGKOR_CLASSIC,

    ROYAL_SILK,

    TEMPLE_STONE,

    MODERN_MINIMAL,

    LIQUID_GLASS;

    companion object {
        val Default = ANGKOR_CLASSIC

        fun fromStored(name: String?): AppStyle = entries.firstOrNull { it.name == name } ?: Default
    }
}
