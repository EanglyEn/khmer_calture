package com.eangly.khmer_calture.data.model

/**
 * The look of the whole app, picked in Settings next to the colour theme: background art, corner
 * shapes, cards, the Home header, the tab bar, title fonts and icons. Any style works with any
 * [ColorTheme].
 */
enum class AppStyle {
    /** Flower-lattice background, soft corners, glassy cards, Angkor Wat photo header. */
    ANGKOR_CLASSIC,

    /** Silk-weave background, raised cards with shadows, serif titles, patterned colour banner. */
    ROYAL_SILK,

    /** Carved stone-block background, sharp corners, outlined cards, strong titles. */
    TEMPLE_STONE,

    /** Plain background, flat cards, very round corners, a clean text header, outlined icons. */
    MODERN_MINIMAL,

    /**
     * See-through glass cards with a light edge and a floating frosted tab bar. Real blur on fast
     * phones; a smooth tinted glass without blur on others.
     */
    LIQUID_GLASS;

    companion object {
        val Default = ANGKOR_CLASSIC

        /** Reads a saved value, falling back to the default if it's missing or from an old version. */
        fun fromStored(name: String?): AppStyle = entries.firstOrNull { it.name == name } ?: Default
    }
}
