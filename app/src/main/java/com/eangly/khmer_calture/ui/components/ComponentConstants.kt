package com.eangly.khmer_calture.ui.components

import androidx.compose.ui.unit.dp

object Spacing {
    val XXS = 2.dp
    val XS = 4.dp
    val S = 6.dp
    val M = 8.dp
    val L = 12.dp
    val ITEM_ROW_GAP = 14.dp
    val XL = 16.dp
    val XXL = 20.dp
    val LIST_BOTTOM_EXTRA = 24.dp
    val EMPTY_STATE_HORIZONTAL = 32.dp
    val FEATURED_TEXT_TOP = 40.dp
    val EMPTY_STATE_VERTICAL = 48.dp
}

object ComponentSizes {
    val ARTWORK_WATERMARK = 140.dp
    const val ARTWORK_BADGE_RATIO = 0.32f
    const val ARTWORK_WATERMARK_ROTATION = -12f

    const val LOGO_FOREGROUND_SCALE = 1.4f

    val EMPTY_STATE_CIRCLE = 88.dp
    val EMPTY_STATE_ICON = 40.dp

    val ITEM_ROW_PHOTO = 84.dp
    val ITEM_ROW_FALLBACK_ICON = 72.dp
    val LOCATION_ICON = 14.dp

    val FEATURED_FALLBACK_ICON = 180.dp

    val COMPACT_CARD_WIDTH = 168.dp
    val COMPACT_CARD_PHOTO_HEIGHT = 96.dp
    val COMPACT_CARD_FALLBACK_ICON = 96.dp

    val ITEM_PHOTO_FALLBACK_ICON = 120.dp

    val SKELETON_LINE_HEIGHT = 14.dp

    val GLASS_BLUR_RADIUS = 24.dp
    const val GLASS_NOISE_FACTOR = 0.04f

    val BORDER_THIN = 1.dp
    val BORDER_OUTLINED = 1.5.dp
    val RAISED_CARD_ELEVATION = 3.dp
}

object Alphas {
    const val ARTWORK_WATERMARK = 0.16f
    const val ARTWORK_BADGE = 0.92f

    const val FEATURED_SCRIM = 0.75f
    const val FEATURED_CATEGORY = 0.85f
    const val FEATURED_SUBTITLE = 0.9f

    const val LIQUID_BAR = 0.97f
    const val GLASS_TINT = 0.55f
    const val GLASS_HIGHLIGHT_TOP = 0.6f
    const val GLASS_HIGHLIGHT_BOTTOM = 0.06f
    const val GLASS_CARD = 0.86f
    const val LIQUID_CARD = 0.55f
    const val GLASS_CARD_BORDER = 0.45f
    const val OUTLINED_CARD_BORDER = 0.55f

    const val SKELETON_MIN = 0.45f
}

object BackgroundTints {
    const val TOP_BLEND_DARK = 0.3f
    const val TOP_BLEND_LIGHT = 0.45f
    const val GOLD_GLOW_DARK = 0.18f
    const val GOLD_GLOW_LIGHT = 0.14f
    const val BRONZE_GLOW_DARK = 0.12f
    const val BRONZE_GLOW_LIGHT = 0.07f
    const val PATTERN_DARK = 0.05f
    const val PATTERN_LIGHT = 0.045f
}

object Durations {
    const val PHOTO_FADE_IN_MILLIS = 250L
    const val SKELETON_PULSE_MILLIS = 900
}

object AnimationLabels {
    const val SKELETON = "skeleton"
    const val SKELETON_ALPHA = "skeletonAlpha"
}

object Thresholds {
    const val LIGHT_SURFACE_LUMINANCE = 0.5f
    const val BLUR_MIN_MEMORY_BYTES = 4L * 1024 * 1024 * 1024 * 95 / 100
}
