package com.eangly.khmer_calture.domain

import com.eangly.khmer_calture.data.model.FestivalDate
import java.util.Calendar
import java.util.TimeZone

object FestivalDates {
    val festivalIds = listOf("khmer_new_year", "royal_ploughing_ceremony", "pchum_ben", "water_festival")

    val official: List<FestivalDate> = listOf(
        FestivalDate("khmer_new_year", 2026, 4, 14),
        FestivalDate("royal_ploughing_ceremony", 2026, 5, 5),
        FestivalDate("pchum_ben", 2026, 10, 10),
        FestivalDate("water_festival", 2026, 11, 23),

        FestivalDate("khmer_new_year", 2027, 4, 14),
        FestivalDate("royal_ploughing_ceremony", 2027, 5, 24),
        FestivalDate("pchum_ben", 2027, 9, 29),
        FestivalDate("water_festival", 2027, 11, 12),
    )

    private const val NEW_YEAR_APRIL_DAY = 14

    fun forYear(year: Int): List<FestivalDate> = festivalIds.map { id ->
        official.firstOrNull { it.itemId == id && it.year == year } ?: calculated(id, year)
    }

    fun calculated(itemId: String, year: Int): FestivalDate {
        fun lunar(month: Int, dayIndex: Int): FestivalDate {
            val (y, m, d) = KhmerLunarCalendar.gregorianDate(year, month, dayIndex)
            return FestivalDate(itemId, y, m, d)
        }
        return when (itemId) {
            "khmer_new_year" -> FestivalDate(itemId, year, 4, NEW_YEAR_APRIL_DAY)
            "royal_ploughing_ceremony" -> lunar(KhmerLunarCalendar.PISAKH, KhmerLunarCalendar.waning(4))
            "pchum_ben" -> lunar(KhmerLunarCalendar.PHATRABOT, KhmerLunarCalendar.waning(14))
            "water_festival" -> lunar(KhmerLunarCalendar.KADEUK, KhmerLunarCalendar.waxing(14))
            else -> error("No date rule for $itemId")
        }
    }

    const val DAYS_BEFORE = 3
    const val REMINDER_HOUR = 9

    fun reminderTime(date: FestivalDate, timeZone: TimeZone = TimeZone.getDefault()): Long =
        Calendar.getInstance(timeZone).apply {
            clear()
            set(date.year, date.month - 1, date.day, REMINDER_HOUR, 0)
            add(Calendar.DAY_OF_MONTH, -DAYS_BEFORE)
        }.timeInMillis

    fun upcomingReminders(nowMillis: Long, timeZone: TimeZone = TimeZone.getDefault()): List<Pair<FestivalDate, Long>> {
        val thisYear = Calendar.getInstance(timeZone).apply { timeInMillis = nowMillis }.get(Calendar.YEAR)
        return (thisYear..thisYear + 1)
            .flatMap { forYear(it) }
            .map { it to reminderTime(it, timeZone) }
            .filter { (_, at) -> at > nowMillis }
            .sortedBy { (_, at) -> at }
    }
}
