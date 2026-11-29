package com.eangly.khmer_calture.data.repository

import java.util.Calendar
import java.util.TimeZone

/** The first day of a festival's public holiday in one year (month is 1–12). */
data class FestivalDate(val itemId: String, val year: Int, val month: Int, val day: Int)

/**
 * Exact festival dates for reminders. Most Khmer festivals follow the lunar calendar, so their
 * dates move every year and are fixed each year by the government. Add the next year's dates here
 * once they are announced; years without dates simply get no reminders.
 *
 * Sources:
 * - 2026: Cambodia's official 2026 public holiday schedule (Sub-Decree No. 167).
 * - 2027: Cambodia 2027 holiday listings on timeanddate.com and khmer-calendar.com, which agree on
 *   every date. Confirm against the official 2027 sub-decree when it is published.
 */
object FestivalDates {

    val all: List<FestivalDate> = listOf(
        FestivalDate("khmer_new_year", 2026, 4, 14),
        FestivalDate("royal_ploughing_ceremony", 2026, 5, 5),
        FestivalDate("pchum_ben", 2026, 10, 10),
        FestivalDate("water_festival", 2026, 11, 23),

        FestivalDate("khmer_new_year", 2027, 4, 14),
        FestivalDate("royal_ploughing_ceremony", 2027, 5, 24),
        FestivalDate("pchum_ben", 2027, 9, 29),
        FestivalDate("water_festival", 2027, 11, 12),
    )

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

    /** Festivals whose reminder time is still ahead of [nowMillis], soonest first. */
    fun upcomingReminders(nowMillis: Long, timeZone: TimeZone = TimeZone.getDefault()): List<Pair<FestivalDate, Long>> =
        all.map { it to reminderTime(it, timeZone) }
            .filter { (_, at) -> at > nowMillis }
            .sortedBy { (_, at) -> at }
}
