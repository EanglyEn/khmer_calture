package com.eangly.khmer_calture.data.model

/** Accent colour the user picks in Settings. The whole app uses one at a time. */
enum class ColorTheme {
    KHMER_GOLD,
    SILK_RED,
    MEKONG_BLUE,
    EMERALD_GREEN;

    companion object {
        val Default = KHMER_GOLD

        /** Reads a saved value, falling back to the default if it's missing or from an old version. */
        fun fromStored(name: String?): ColorTheme = entries.firstOrNull { it.name == name } ?: Default
    }
}
