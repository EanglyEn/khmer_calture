package com.eangly.khmer_calture.ui.language

import androidx.annotation.StringRes
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.ui.platform.LocalConfiguration
import com.eangly.khmer_calture.R
import com.eangly.khmer_calture.data.model.CategoryDetails
import com.eangly.khmer_calture.data.model.CulturalItem
import com.eangly.khmer_calture.data.model.CultureCategory
import com.eangly.khmer_calture.data.model.HistoricalPeriod

/**
 * Helpers for showing bilingual content in the current language. Item and category names exist in
 * both English and Khmer, so the current language goes first and the other one underneath.
 * Descriptions, significance and fun facts show in Khmer where translated ([CulturalItem.khmer]),
 * falling back to English, and so do the era and the detail section ([localEra], [localDetails]).
 */
@Composable
@ReadOnlyComposable
fun isKhmer(): Boolean = LocalConfiguration.current.locales[0].language == "km"

/** Title in the current language. */
@Composable
@ReadOnlyComposable
fun CulturalItem.localTitle(): String = if (isKhmer()) khmerTitle else title

/** Title in the other language, shown as a subtitle. */
@Composable
@ReadOnlyComposable
fun CulturalItem.otherTitle(): String = if (isKhmer()) title else khmerTitle

@Composable
@ReadOnlyComposable
fun CulturalItem.localShortDescription(): String =
    if (isKhmer()) khmer?.shortDescription ?: shortDescription else shortDescription

@Composable
@ReadOnlyComposable
fun CulturalItem.localDescription(): String =
    if (isKhmer()) khmer?.description ?: description else description

@Composable
@ReadOnlyComposable
fun CulturalItem.localSignificance(): String =
    if (isKhmer()) khmer?.significance ?: significance else significance

@Composable
@ReadOnlyComposable
fun CulturalItem.localEra(): String =
    if (isKhmer()) khmer?.historicalEra ?: historicalEra else historicalEra

/** The detail section in the current language; English unless a Khmer one of the same kind exists. */
@Composable
@ReadOnlyComposable
fun CulturalItem.localDetails(): CategoryDetails {
    val translated = khmer?.details
    return if (isKhmer() && translated != null && translated::class == details::class) translated else details
}

/** Fun facts in the current language; English unless every fact has a Khmer translation. */
@Composable
@ReadOnlyComposable
fun CulturalItem.localFunFacts(): List<String> {
    val translated = khmer?.funFacts
    return if (isKhmer() && translated != null && translated.size == funFacts.size) translated else funFacts
}

@Composable
@ReadOnlyComposable
fun CultureCategory.localName(): String = if (isKhmer()) khmerName else displayName

@Composable
@ReadOnlyComposable
fun CultureCategory.otherName(): String = if (isKhmer()) displayName else khmerName

/** Short chip label, e.g. "Temples" / "ប្រាសាទ". */
@get:StringRes
val CultureCategory.shortNameRes: Int
    get() = when (this) {
        CultureCategory.ARCHITECTURE -> R.string.category_short_architecture
        CultureCategory.DANCE -> R.string.category_short_dance
        CultureCategory.FINE_ARTS -> R.string.category_short_fine_arts
        CultureCategory.CLOTHING -> R.string.category_short_clothing
        CultureCategory.FESTIVALS -> R.string.category_short_festivals
        CultureCategory.CUISINE -> R.string.category_short_cuisine
        CultureCategory.INSTRUMENTS -> R.string.category_short_instruments
        CultureCategory.MARTIAL_ARTS -> R.string.category_short_martial_arts
        CultureCategory.LITERATURE -> R.string.category_short_literature
        CultureCategory.BELIEFS -> R.string.category_short_beliefs
    }

@get:StringRes
val HistoricalPeriod.labelRes: Int
    get() = when (this) {
        HistoricalPeriod.PRE_ANGKORIAN -> R.string.era_pre_angkorian
        HistoricalPeriod.ANGKORIAN -> R.string.era_angkorian
        HistoricalPeriod.POST_ANGKORIAN -> R.string.era_post_angkorian
        HistoricalPeriod.MODERN -> R.string.era_modern
    }

/** Label for a season filter value used by the Festivals screen. */
@StringRes
fun seasonLabelRes(season: String): Int = when {
    season.startsWith("Dry", ignoreCase = true) -> R.string.season_dry
    season.startsWith("Monsoon", ignoreCase = true) -> R.string.season_monsoon
    season.startsWith("Lunar", ignoreCase = true) -> R.string.season_lunar
    else -> R.string.season_all
}
