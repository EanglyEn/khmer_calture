package com.eangly.khmer_calture.data.repository

import java.util.Calendar
import java.util.TimeZone

/** The first day of a festival's public holiday in one year (month is 1–12). */
data class FestivalDate(val itemId: String, val year: Int, val month: Int, val day: Int)

/**
 * Festival dates for reminders, for any year.
 *
 * - [official]: dates announced by the government. These always win, because the government can
 *   move a holiday. Add each new year's dates here once they are published.
 * - Otherwise the date is calculated: the lunar festivals with [KhmerLunarCalendar] (checked against
 *   the published dates for 2022–2027), and Khmer New Year as 14 April, its usual first day.
 *
 * Sources for [official]:
 * - 2026: Cambodia's official 2026 public holiday schedule (Sub-Decree No. 167).
 * - 2027: Cambodia 2027 holiday listings on timeanddate.com and khmer-calendar.com, which agree on
 *   every date. Confirm against the official 2027 sub-decree when it is published.
 */
object FestivalDates {

    /** The festivals that get reminders. */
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

    /**
     * Usual first day of Khmer New Year. The exact day depends on an astronomical calculation and is
     * occasionally the 13th (e.g. 2024); official dates in [official] take care of those years.
     */
    private const val NEW_YEAR_APRIL_DAY = 14

    /** The four festivals' first holiday days in [year]: official where known, otherwise calculated. */
    fun forYear(year: Int): List<FestivalDate> = festivalIds.map { id ->
        official.firstOrNull { it.itemId == id && it.year == year } ?: calculated(id, year)
    }

    /** The calculated first holiday day of festival [itemId] in [year]. */
    fun calculated(itemId: String, year: Int): FestivalDate {
        fun lunar(month: Int, dayIndex: Int): FestivalDate {
            val (y, m, d) = KhmerLunarCalendar.gregorianDate(year, month, dayIndex)
            return FestivalDate(itemId, y, m, d)
        }
        return when (itemId) {
            "khmer_new_year" -> FestivalDate(itemId, year, 4, NEW_YEAR_APRIL_DAY)
            // 4th waning day of Pisakh, four days after Visak Bochea.
            "royal_ploughing_ceremony" -> lunar(KhmerLunarCalendar.PISAKH, KhmerLunarCalendar.waning(4))
            // The holiday runs from the 14th waning day of Phatrabot (the eve of Pchum Ben).
            "pchum_ben" -> lunar(KhmerLunarCalendar.PHATRABOT, KhmerLunarCalendar.waning(14))
            // The holiday runs from the 14th waxing day of Kadeuk, the eve of the full moon.
            "water_festival" -> lunar(KhmerLunarCalendar.KADEUK, KhmerLunarCalendar.waxing(14))
            else -> error("No date rule for $itemId")
        }
    }

    /** How many days before a festival the reminder arrives, and at what hour. */
    const val DAYS_BEFORE = 3
    const val REMINDER_HOUR = 9

    /** When the reminder for [date] should arrive: [DAYS_BEFORE] days earlier at [REMINDER_HOUR]:00. */
    fun reminderTime(date: FestivalDate, timeZone: TimeZone = TimeZone.getDefault()): Long =
        Calendar.getInstance(timeZone).apply {
            clear()
            set(date.year, date.month - 1, date.day, REMINDER_HOUR, 0)
            add(Calendar.DAY_OF_MONTH, -DAYS_BEFORE)
        }.timeInMillis

    /**
     * Festivals in this year and next whose reminder time is still ahead of [nowMillis], soonest
     * first. Looking one year ahead is enough: each reminder schedules the following ones when it
     * fires, and the app reschedules on every start.
     */
    fun upcomingReminders(nowMillis: Long, timeZone: TimeZone = TimeZone.getDefault()): List<Pair<FestivalDate, Long>> {
        val thisYear = Calendar.getInstance(timeZone).apply { timeInMillis = nowMillis }.get(Calendar.YEAR)
        return (thisYear..thisYear + 1)
            .flatMap { forYear(it) }
            .map { it to reminderTime(it, timeZone) }
            .filter { (_, at) -> at > nowMillis }
            .sortedBy { (_, at) -> at }
    }
}
