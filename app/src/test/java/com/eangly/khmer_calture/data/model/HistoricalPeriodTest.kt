package com.eangly.khmer_calture.data.model

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class HistoricalPeriodTest {

    @Test
    fun preAngkorianText_isNotAngkorian() {
        val era = "Pre-Angkorian Era (7th Century AD)"
        assertTrue(HistoricalPeriod.PRE_ANGKORIAN.matches(era))
        assertFalse(HistoricalPeriod.ANGKORIAN.matches(era))
    }

    @Test
    fun centuriesAreClassified() {
        assertTrue(HistoricalPeriod.ANGKORIAN.matches("Khmer Empire (12th Century, c. 1113–1150 AD)"))
        assertTrue(HistoricalPeriod.ANGKORIAN.matches("Angkorian Era (depicted on 12th-century temple lintels)"))
        assertTrue(HistoricalPeriod.POST_ANGKORIAN.matches("19th Century (Kula ethnic tradition)"))
        assertTrue(HistoricalPeriod.PRE_ANGKORIAN.matches("Funan Era (1st–6th Century AD)"))
    }

    @Test
    fun itemCanSpanSeveralPeriods() {
        val era = "Angkorian origins, formalized in 20th Century by Queen Kossamak"
        assertTrue(HistoricalPeriod.ANGKORIAN.matches(era))
        assertTrue(HistoricalPeriod.MODERN.matches(era))
        assertFalse(HistoricalPeriod.PRE_ANGKORIAN.matches(era))
    }

    @Test
    fun fromDisplayName_findsPeriod() {
        assertEquals(HistoricalPeriod.MODERN, HistoricalPeriod.fromDisplayName("Modern Era"))
        assertEquals(null, HistoricalPeriod.fromDisplayName("All Eras"))
    }
}
