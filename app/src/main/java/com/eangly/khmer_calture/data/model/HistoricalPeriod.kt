package com.eangly.khmer_calture.data.model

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
