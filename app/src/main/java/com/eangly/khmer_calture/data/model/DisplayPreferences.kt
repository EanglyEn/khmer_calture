package com.eangly.khmer_calture.data.model

enum class ThemeMode {
    SYSTEM,
    LIGHT,
    DARK;

    companion object {
        val Default = SYSTEM

        fun fromStored(name: String?): ThemeMode = entries.firstOrNull { it.name == name } ?: Default
    }
}

enum class TextSize(val scale: Float) {
    NORMAL(1.0f),
    LARGE(1.15f),
    LARGEST(1.3f);

    companion object {
        val Default = NORMAL

        fun fromStored(name: String?): TextSize = entries.firstOrNull { it.name == name } ?: Default
    }
}
