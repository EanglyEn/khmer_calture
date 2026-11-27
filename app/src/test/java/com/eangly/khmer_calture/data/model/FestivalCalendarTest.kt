package com.eangly.khmer_calture.data.model

import com.eangly.khmer_calture.data.repository.KhmerCultureSampleData
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class FestivalCalendarTest {

    private fun festival(id: String) = KhmerCultureSampleData.items.first { it.id == id }

    @Test
    fun readsMonthsAndBadges() {
        val newYear = festival("khmer_new_year")
        assertEquals(listOf(4), FestivalCalendar.months(newYear))
        assertEquals("APR", FestivalCalendar.monthBadge(newYear))
        assertEquals("13–16", FestivalCalendar.dayBadge(newYear))
        assertFalse(FestivalCalendar.isLunar(newYear))

        val pchumBen = festival("pchum_ben")
        assertEquals(listOf(9, 10), FestivalCalendar.months(pchumBen))
        assertEquals("SEP–OCT", FestivalCalendar.monthBadge(pchumBen))
        assertNull(FestivalCalendar.dayBadge(pchumBen))
        assertTrue(FestivalCalendar.isLunar(pchumBen))
    }

    @Test
    fun monthBadge_usesTheGivenMonthNames() {
        val khmerMonths = listOf(
            "មករា", "កុម្ភៈ", "មីនា", "មេសា", "ឧសភា", "មិថុនា",
            "កក្កដា", "សីហា", "កញ្ញា", "តុលា", "វិច្ឆិកា", "ធ្នូ",
        )
        assertEquals("មេសា", FestivalCalendar.monthBadge(festival("khmer_new_year"), khmerMonths))
        assertEquals("កញ្ញា–តុលា", FestivalCalendar.monthBadge(festival("pchum_ben"), khmerMonths))
    }

    @Test
    fun nonFestivalItems_haveNoDate() {
        val temple = festival("angkor_wat")
        assertTrue(FestivalCalendar.months(temple).isEmpty())
        assertEquals("—", FestivalCalendar.monthBadge(temple))
    }

    @Test
    fun festivalThisMonth_countsAsNext() {
        val festivals = KhmerCultureSampleData.items.filter { it.category == CultureCategory.FESTIVALS }
        assertEquals("water_festival", FestivalCalendar.nextFestival(festivals, currentMonth = 11)?.id)
    }
}
