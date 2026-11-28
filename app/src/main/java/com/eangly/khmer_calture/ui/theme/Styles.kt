package com.eangly.khmer_calture.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.eangly.khmer_calture.data.model.AppStyle

/** The art drawn behind every screen. */
enum class BackgroundArt {
    /** Four-petal flowers in a diamond lattice, like temple wall carvings. */
    LATTICE,

    /** Diagonal threads with small ikat diamonds, like hol silk. */
    SILK,

    /** Staggered sandstone blocks with carved lines. */
    STONE,

    /** No pattern: one calm colour. */
    PLAIN,
}

/** How cards are drawn. */
enum class CardLook {
    /** Slightly see-through with a hairline edge. */
    GLASS,

    /** Solid with a soft shadow. */
    RAISED,

    /** Solid with a clear outline, no shadow. */
    OUTLINED,

    /** Solid tone, no outline or shadow. */
    FLAT,

    /** Clearly see-through, with a light highlight along the top edge, like a pane of glass. */
    LIQUID,
}

/** The top of the Home screen. */
enum class HomeHeaderLook {
    /** Full-width Angkor Wat photo with white text. */
    PHOTO,

    /** The colour theme's gradient with the style's pattern, white text. */
    BANNER,

    /** Just the title and search field on the background, no picture. */
    PLAIN,
}

/** Everything one [AppStyle] changes. Read it in composables through [KhmerTheme.style]. */
@Immutable
data class StyleSpec(
    val background: BackgroundArt,
    val cardLook: CardLook,
    /** Corner radius of large cards; smaller parts use [cornerMedium] and [cornerSmall]. */
    val cornerLarge: Dp,
    val cornerMedium: Dp,
    val cornerSmall: Dp,
    val homeHeader: HomeHeaderLook,
    /** Whether the selected tab gets a coloured pill behind its icon. */
    val tabPill: Boolean,
    /** Outlined (rather than filled) icons where both exist. */
    val outlinedIcons: Boolean,
    val titleFont: FontFamily,
    val titleWeight: FontWeight,
    /** Extra letter spacing for titles (carved-inscription feel for Temple Stone). */
    val titleLetterSpacing: Float = 0f,
    /**
     * Frosted-glass tab bar and rail. Real blur only on phones fast enough for it (see
     * [com.eangly.khmer_calture.ui.components.deviceCanBlur]); others get tinted glass without blur.
     */
    val glassBars: Boolean = false,
    /** Tab bar floats above the bottom edge as a rounded capsule, instead of spanning the width. */
    val floatingTabBar: Boolean = false,
)

fun styleSpecFor(style: AppStyle): StyleSpec = when (style) {
    AppStyle.ANGKOR_CLASSIC -> StyleSpec(
        background = BackgroundArt.LATTICE,
        cardLook = CardLook.GLASS,
        cornerLarge = 24.dp, cornerMedium = 20.dp, cornerSmall = 16.dp,
        homeHeader = HomeHeaderLook.PHOTO,
        tabPill = true,
        outlinedIcons = false,
        titleFont = FontFamily.Default,
        titleWeight = FontWeight.Bold,
    )
    AppStyle.ROYAL_SILK -> StyleSpec(
        background = BackgroundArt.SILK,
        cardLook = CardLook.RAISED,
        cornerLarge = 16.dp, cornerMedium = 14.dp, cornerSmall = 10.dp,
        homeHeader = HomeHeaderLook.BANNER,
        tabPill = true,
        outlinedIcons = false,
        titleFont = FontFamily.Serif,
        titleWeight = FontWeight.Bold,
    )
    AppStyle.TEMPLE_STONE -> StyleSpec(
        background = BackgroundArt.STONE,
        cardLook = CardLook.OUTLINED,
        cornerLarge = 6.dp, cornerMedium = 6.dp, cornerSmall = 4.dp,
        homeHeader = HomeHeaderLook.PHOTO,
        tabPill = false,
        outlinedIcons = false,
        titleFont = FontFamily.Default,
        titleWeight = FontWeight.Black,
        titleLetterSpacing = 0.5f,
    )
    AppStyle.MODERN_MINIMAL -> StyleSpec(
        background = BackgroundArt.PLAIN,
        cardLook = CardLook.FLAT,
        cornerLarge = 28.dp, cornerMedium = 24.dp, cornerSmall = 20.dp,
        homeHeader = HomeHeaderLook.PLAIN,
        tabPill = true,
        outlinedIcons = true,
        titleFont = FontFamily.Default,
        titleWeight = FontWeight.Medium,
    )
    AppStyle.LIQUID_GLASS -> StyleSpec(
        background = BackgroundArt.LATTICE,
        cardLook = CardLook.LIQUID,
        cornerLarge = 28.dp, cornerMedium = 22.dp, cornerSmall = 18.dp,
        homeHeader = HomeHeaderLook.PHOTO,
        tabPill = true,
        outlinedIcons = false,
        titleFont = FontFamily.Default,
        titleWeight = FontWeight.SemiBold,
        glassBars = true,
        floatingTabBar = true,
    )
}

/**
 * Material shapes for a style, so chips, search fields, buttons and sheets follow it too:
 * extraLarge = big cards, large = rows and tiles, medium = thumbnails, small/extraSmall = chips.
 */
internal fun shapesFor(spec: StyleSpec): Shapes = Shapes(
    extraSmall = RoundedCornerShape((spec.cornerSmall / 4).coerceAtLeast(2.dp)),
    small = RoundedCornerShape((spec.cornerSmall / 2).coerceAtLeast(2.dp)),
    medium = RoundedCornerShape(spec.cornerSmall),
    large = RoundedCornerShape(spec.cornerMedium),
    extraLarge = RoundedCornerShape(spec.cornerLarge),
)

/** The app's type scale with the style's title font, weight and spacing applied to headings. */
internal fun typographyFor(spec: StyleSpec): Typography {
    fun TextStyle.title(weight: FontWeight = spec.titleWeight) = copy(
        fontFamily = spec.titleFont,
        fontWeight = weight,
        letterSpacing = if (spec.titleLetterSpacing != 0f) spec.titleLetterSpacing.sp else letterSpacing,
    )
    val semi = if (spec.titleWeight == FontWeight.Medium) FontWeight.Medium else FontWeight.SemiBold
    return Typography.copy(
        displaySmall = Typography.displaySmall.title(),
        headlineLarge = Typography.headlineLarge.title(),
        headlineMedium = Typography.headlineMedium.title(),
        headlineSmall = Typography.headlineSmall.title(),
        titleLarge = Typography.titleLarge.title(),
        titleMedium = Typography.titleMedium.title(semi),
        titleSmall = Typography.titleSmall.title(semi),
    )
}

internal val LocalStyleSpec = staticCompositionLocalOf { styleSpecFor(AppStyle.Default) }

/** The current style's settings. */
val KhmerTheme.style: StyleSpec
    @Composable @ReadOnlyComposable get() = LocalStyleSpec.current
