package com.eangly.khmer_calture.data.model

/** Light or dark colours, picked in Settings. */
enum class ThemeMode {
    /** Follow the phone's dark mode setting. */
    SYSTEM,
    LIGHT,
    DARK;

    companion object {
        val Default = SYSTEM

        fun fromStored(name: String?): ThemeMode = entries.firstOrNull { it.name == name } ?: Default
    }
}

/**
 * How big text is in the app, on top of the phone's own font size. Larger sizes help with Khmer
 * script, whose stacked letters are hard to read when small.
 */
enum class TextSize(val scale: Float) {
    NORMAL(1.0f),
    LARGE(1.15f),
    LARGEST(1.3f);

    companion object {
        val Default = NORMAL

        fun fromStored(name: String?): TextSize = entries.firstOrNull { it.name == name } ?: Default
    }
}
