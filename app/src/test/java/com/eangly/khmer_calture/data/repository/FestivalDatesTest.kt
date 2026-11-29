package com.eangly.khmer_calture.data.repository

import com.eangly.khmer_calture.data.model.CultureCategory
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.util.Calendar
import java.util.TimeZone

class FestivalDatesTest {

    private val phnomPenh = TimeZone.getTimeZone("Asia/Phnom_Penh")

    private fun millis(year: Int, month: Int, day: Int, hour: Int = 0): Long =
        Calendar.getInstance(phnomPenh).apply { clear(); set(year, month - 1, day, hour, 0) }.timeInMillis

    @Test
    fun everyDateBelongsToAFestivalItem() {
        val festivalIds = KhmerCultureSampleData.items
            .filter { it.category == CultureCategory.FESTIVALS }
            .map { it.id }
            .toSet()
        FestivalDates.all.forEach { assertTrue(it.itemId, it.itemId in festivalIds) }
    }

    @Test
    fun reminderArrivesThreeDaysBeforeAtNineInTheMorning() {
        val pchumBen2027 = FestivalDate("pchum_ben", 2027, 9, 29)
        assertEquals(millis(2027, 9, 26, hour = 9), FestivalDates.reminderTime(pchumBen2027, phnomPenh))
    }

    @Test
    fun reminderCanFallInThePreviousMonth() {
        val waterFestival = FestivalDate("water_festival", 2027, 11, 2)
        assertEquals(millis(2027, 10, 30, hour = 9), FestivalDates.reminderTime(waterFestival, phnomPenh))
    }

    @Test
    fun onlyFutureRemindersAreScheduled_soonestFirst() {
        // Late November 2026: the 2026 festivals are over, so the 2027 ones come next.
        val upcoming = FestivalDates.upcomingReminders(millis(2026, 11, 29), phnomPenh).map { it.first }

        assertTrue(upcoming.all { it.year == 2027 })
        assertEquals(
            listOf("khmer_new_year", "royal_ploughing_ceremony", "pchum_ben", "water_festival"),
            upcoming.map { it.itemId },
        )
    }
}
