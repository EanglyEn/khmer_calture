package com.eangly.khmer_calture.data.repository

import com.eangly.khmer_calture.data.repository.KhmerLunarCalendar.KADEUK
import com.eangly.khmer_calture.data.repository.KhmerLunarCalendar.PHATRABOT
import com.eangly.khmer_calture.data.repository.KhmerLunarCalendar.PISAKH
import com.eangly.khmer_calture.data.repository.KhmerLunarCalendar.waning
import com.eangly.khmer_calture.data.repository.KhmerLunarCalendar.waxing
import org.junit.Assert.assertEquals
import org.junit.Test

/**
 * Checks the lunar calendar against Cambodia's published public holidays
 * (timeanddate.com Cambodia holiday pages, 2022–2027).
 */
class KhmerLunarCalendarTest {

    private fun date(s: String): Triple<Int, Int, Int> =
        s.split("-").map { it.toInt() }.let { (y, m, d) -> Triple(y, m, d) }

    private val published = listOf(
        // year, Visak Bochea, Royal Ploughing, Pchum Ben (1st day), Water Festival (1st day)
        listOf("2022", "2022-05-15", "2022-05-19", "2022-09-24", "2022-11-07"),
        listOf("2023", "2023-05-04", "2023-05-08", "2023-10-13", "2023-11-26"),
        listOf("2024", "2024-05-22", "2024-05-26", "2024-10-01", "2024-11-14"),
        listOf("2025", "2025-05-11", "2025-05-15", "2025-09-21", "2025-11-04"),
        listOf("2026", "2026-05-01", "2026-05-05", "2026-10-10", "2026-11-23"),
        listOf("2027", "2027-05-20", "2027-05-24", "2027-09-29", "2027-11-12"),
    )

    @Test
    fun visakBochea_isFullMoonOfPisakh() = published.forEach { row ->
        assertEquals(row[0], date(row[1]), KhmerLunarCalendar.gregorianDate(row[0].toInt(), PISAKH, waxing(15)))
    }

    @Test
    fun royalPloughing_isFourthWaningDayOfPisakh() = published.forEach { row ->
        assertEquals(row[0], date(row[2]), KhmerLunarCalendar.gregorianDate(row[0].toInt(), PISAKH, waning(4)))
    }

    @Test
    fun pchumBenHoliday_startsOnFourteenthWaningDayOfPhatrabot() = published.forEach { row ->
        assertEquals(row[0], date(row[3]), KhmerLunarCalendar.gregorianDate(row[0].toInt(), PHATRABOT, waning(14)))
    }

    @Test
    fun waterFestivalHoliday_startsOnFourteenthWaxingDayOfKadeuk() = published.forEach { row ->
        assertEquals(row[0], date(row[4]), KhmerLunarCalendar.gregorianDate(row[0].toInt(), KADEUK, waxing(14)))
    }

    @Test
    fun gregorianDayCounting_roundTrips() {
        listOf(Triple(1900, 1, 1), Triple(1970, 1, 1), Triple(2024, 2, 29), Triple(2100, 12, 31)).forEach { d ->
            assertEquals(d, KhmerLunarCalendar.civilFromEpochDay(KhmerLunarCalendar.epochDay(d.first, d.second, d.third)))
        }
        assertEquals(0L, KhmerLunarCalendar.epochDay(1970, 1, 1))
    }
}
