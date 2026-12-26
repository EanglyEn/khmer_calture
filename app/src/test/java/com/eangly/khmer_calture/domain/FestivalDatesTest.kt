package com.eangly.khmer_calture.domain

import com.eangly.khmer_calture.data.model.CultureCategory
import com.eangly.khmer_calture.data.model.FestivalDate
import com.eangly.khmer_calture.data.repository.KhmerCultureSampleData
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
        FestivalDates.official.forEach { assertTrue(it.itemId, it.itemId in festivalIds) }
        FestivalDates.festivalIds.forEach { assertTrue(it, it in festivalIds) }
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
        val upcoming = FestivalDates.upcomingReminders(millis(2026, 11, 29), phnomPenh).map { it.first }

        assertTrue(upcoming.all { it.year == 2027 })
        assertEquals(
            listOf("khmer_new_year", "royal_ploughing_ceremony", "pchum_ben", "water_festival"),
            upcoming.map { it.itemId },
        )
    }

    @Test
    fun officialDates_matchTheCalculation() {
        FestivalDates.official
            .filter { it.itemId != "khmer_new_year" }
            .forEach { assertEquals(it, FestivalDates.calculated(it.itemId, it.year)) }
    }

    @Test
    fun yearsAfterTheOfficialTable_stillGetAllFourFestivals() {
        (2028..2040).forEach { year ->
            val dates = FestivalDates.forYear(year)
            assertEquals(FestivalDates.festivalIds, dates.map { it.itemId })
            assertTrue(dates.all { it.year == year })
            val byId = dates.associateBy { it.itemId }
            assertEquals(4, byId.getValue("khmer_new_year").month)
            assertTrue(year.toString(), byId.getValue("royal_ploughing_ceremony").month in 4..6)
            assertTrue(year.toString(), byId.getValue("pchum_ben").month in 9..10)
            assertTrue(year.toString(), byId.getValue("water_festival").month in 10..11)
        }
    }

    @Test
    fun remindersKeepComingAfter2027() {
        val upcoming = FestivalDates.upcomingReminders(millis(2027, 11, 29), phnomPenh).map { it.first }

        assertTrue(upcoming.isNotEmpty())
        assertTrue(upcoming.all { it.year == 2028 })
        assertEquals("khmer_new_year", upcoming.first().itemId)
    }
}
