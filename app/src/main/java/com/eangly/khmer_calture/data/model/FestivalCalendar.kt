package com.eangly.khmer_calture.data.model

object FestivalCalendar {
    private val MONTHS = listOf(
        "january", "february", "march", "april", "may", "june",
        "july", "august", "september", "october", "november", "december"
    )
    private val MONTH_REGEXES = MONTHS.map { Regex("""\b$it\b""") }
    private val DAY_RANGE = Regex("""^\s*[a-z]+\s+(\d{1,2}(?:\s*[–-]\s*\d{1,2})?)""")

    fun months(item: CulturalItem): List<Int> {
        val date = dateText(item)?.lowercase() ?: return emptyList()
        return MONTHS.indices.filter { MONTH_REGEXES[it].containsMatchIn(date) }.map { it + 1 }
    }

    fun isLunar(item: CulturalItem): Boolean {
        val date = dateText(item)?.lowercase() ?: return false
        return "lunar" in date || "moon" in date
    }

    fun monthBadge(item: CulturalItem, shortMonths: List<String> = DEFAULT_SHORT_MONTHS): String {
        val names = months(item).map { shortMonths.getOrNull(it - 1) ?: "—" }
        return when {
            names.isEmpty() -> "—"
            names.size == 1 -> names.first()
            else -> "${names.first()}–${names.last()}"
        }
    }

    fun dayBadge(item: CulturalItem): String? {
        val date = dateText(item)?.lowercase() ?: return null
        return DAY_RANGE.find(date)?.groupValues?.get(1)?.replace(" ", "")
    }

    fun sortByUpcoming(items: List<CulturalItem>, currentMonth: Int): List<CulturalItem> =
        items.sortedBy { item -> monthsUntil(item, currentMonth) }

    fun nextFestival(items: List<CulturalItem>, currentMonth: Int): CulturalItem? =
        items.filter { months(it).isNotEmpty() }.minByOrNull { monthsUntil(it, currentMonth) }

    private fun monthsUntil(item: CulturalItem, currentMonth: Int): Int =
        months(item).minOfOrNull { (it - currentMonth + 12) % 12 } ?: Int.MAX_VALUE

    private val DEFAULT_SHORT_MONTHS = MONTHS.map { it.take(3).uppercase() }

    private fun dateText(item: CulturalItem): String? =
        (item.details as? CategoryDetails.Festivals)?.seasonOrDate
}
