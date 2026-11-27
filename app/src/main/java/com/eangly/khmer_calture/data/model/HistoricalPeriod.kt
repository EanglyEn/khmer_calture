package com.eangly.khmer_calture.data.model

/**
 * Broad periods of Khmer history used by the Explorer's era filter.
 *
 * Items describe their era as free text (e.g. "Khmer Empire (12th Century)" or
 * "Pre-Angkorian / Chenla Period (7th Century AD)"), so a plain substring check is not enough:
 * "Angkorian Era" would also match "Pre-Angkorian Era". [matches] classifies the text by
 * keywords and by the centuries it mentions. One item can belong to several periods
 * (e.g. "Angkorian origins, formalized in 20th Century").
 */
enum class HistoricalPeriod(val displayName: String) {
    PRE_ANGKORIAN("Pre-Angkorian Era"),
    ANGKORIAN("Angkorian Era"),
    POST_ANGKORIAN("Post-Angkorian Era"),
    MODERN("Modern Era");

    fun matches(historicalEra: String): Boolean {
        val text = historicalEra.lowercase()
        val centuries = CENTURY_REGEX.findAll(text).map { it.groupValues[1].toInt() }.toList()
        return when (this) {
            PRE_ANGKORIAN ->
                PRE_KEYWORDS.any { it in text } || centuries.any { it in 1..8 }
            ANGKORIAN -> {
                // Drop "pre-angkorian"/"post-angkorian" so they don't count as "angkor".
                val withoutOtherPeriods = text.replace("pre-angkorian", "").replace("post-angkorian", "")
                "angkor" in withoutOtherPeriods || "khmer empire" in text || centuries.any { it in 9..15 }
            }
            POST_ANGKORIAN ->
                POST_KEYWORDS.any { it in text } || centuries.any { it in 16..19 }
            MODERN ->
                MODERN_KEYWORDS.any { it in text } || centuries.any { it >= 20 }
        }
    }

    companion object {
        private val CENTURY_REGEX = Regex("""(\d{1,2})(?:st|nd|rd|th)[\s-]+century""")
        private val PRE_KEYWORDS = listOf("pre-angkorian", "funan", "chenla", "neolithic")
        private val POST_KEYWORDS = listOf("post-angkorian", "colonial", "phnom penh")
        private val MODERN_KEYWORDS = listOf("modern", "contemporary", "constitutional")

        fun fromDisplayName(name: String): HistoricalPeriod? =
            entries.firstOrNull { it.displayName.equals(name, ignoreCase = true) }
    }
}
