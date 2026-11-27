package com.eangly.khmer_calture.data.model

/**
 * Reads the months out of a festival's free-text date (e.g. "April 13–16 (Solar New Year)" or
 * "September / October (15th day of waning moon…)") so festivals can be filtered, sorted and
 * shown as calendar badges.
 */
object FestivalCalendar {

    private val MONTHS = listOf(
        "january", "february", "march", "april", "may", "june",
        "july", "august", "september", "october", "november", "december"
    )
    private val MONTH_REGEXES = MONTHS.map { Regex("""\b$it\b""") }
    private val DAY_RANGE = Regex("""^\s*[a-z]+\s+(\d{1,2}(?:\s*[–-]\s*\d{1,2})?)""")

    /** Months (1–12) mentioned in the festival's date, in calendar order. */
    fun months(item: CulturalItem): List<Int> {
        val date = dateText(item)?.lowercase() ?: return emptyList()
        return MONTHS.indices.filter { MONTH_REGEXES[it].containsMatchIn(date) }.map { it + 1 }
    }

    /** True if the date follows the lunar calendar (moves each year). */
    fun isLunar(item: CulturalItem): Boolean {
        val date = dateText(item)?.lowercase() ?: return false
        return "lunar" in date || "moon" in date
    }

    /**
     * Short month label for a badge, e.g. "APR", or "SEP–OCT" when it spans two months.
     * [shortMonths] are the 12 month names to use (the UI passes them in the current language).
     */
    fun monthBadge(item: CulturalItem, shortMonths: List<String> = DEFAULT_SHORT_MONTHS): String {
        val months = months(item)
        return when {
            months.isEmpty() -> "—"
            months.size == 1 -> shortMonths[months.first() - 1]
            else -> "${shortMonths[months.first() - 1]}–${shortMonths[months.last() - 1]}"
        }
    }

    /** Day range for a badge, e.g. "13–16", or null when the date gives no days. */
    fun dayBadge(item: CulturalItem): String? {
        val date = dateText(item)?.lowercase() ?: return null
        return DAY_RANGE.find(date)?.groupValues?.get(1)?.replace(" ", "")
    }

    /**
     * Sorts festivals by how soon they come, starting from [currentMonth] (1–12).
     * A festival happening this month comes first.
     */
    fun sortByUpcoming(items: List<CulturalItem>, currentMonth: Int): List<CulturalItem> =
        items.sortedBy { item -> monthsUntil(item, currentMonth) }

    /** The festival that comes soonest from [currentMonth], or null if none have a known month. */
    fun nextFestival(items: List<CulturalItem>, currentMonth: Int): CulturalItem? =
        items.filter { months(it).isNotEmpty() }.minByOrNull { monthsUntil(it, currentMonth) }

    private fun monthsUntil(item: CulturalItem, currentMonth: Int): Int =
        months(item).minOfOrNull { (it - currentMonth + 12) % 12 } ?: Int.MAX_VALUE

    private val DEFAULT_SHORT_MONTHS = MONTHS.map { it.take(3).uppercase() }

    private fun dateText(item: CulturalItem): String? =
        (item.details as? CategoryDetails.Festivals)?.seasonOrDate
}
