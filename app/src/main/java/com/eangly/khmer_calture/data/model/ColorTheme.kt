package com.eangly.khmer_calture.data.model

enum class ColorTheme {
    KHMER_GOLD,
    SILK_RED,
    MEKONG_BLUE,
    EMERALD_GREEN;

    companion object {
        val Default = KHMER_GOLD

        fun fromStored(name: String?): ColorTheme = entries.firstOrNull { it.name == name } ?: Default
    }
}
