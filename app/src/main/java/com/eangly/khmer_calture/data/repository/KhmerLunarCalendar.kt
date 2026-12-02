package com.eangly.khmer_calture.data.repository

/**
 * The Khmer lunisolar calendar (Chhankitek), used to work out the dates of lunar festivals for any
 * year: Visak Bochea, the Royal Ploughing Ceremony, Pchum Ben and the Water Festival.
 *
 * Follows the traditional calculation also used by Cambodian calendar software (e.g. the
 * open-source "momentkh" library): each Buddhist Era year is classed as normal (354 days), with an
 * extra day in Jesth (355) or with an extra month, Asadh doubled (384), from the "Aharkun",
 * "Avoman" and "Bodithey" values. Months then alternate 29 and 30 days from a known starting
 * point: 1 January 1900 was the 1st waxing day of Boss.
 *
 * Checked against Cambodia's published holiday dates for 2022–2027 (see FestivalDatesTest). The
 * government confirms dates each year and can move a holiday, so [FestivalDates.official] wins
 * where it has a date.
 */
object KhmerLunarCalendar {

    /** Lunar months by their traditional index. Asadh is doubled (12, 13) in a leap-month year. */
    const val MIGASIR = 0
    const val BOSS = 1
    const val MEAK = 2
    const val PHALKUN = 3
    const val CHEIT = 4
    const val PISAKH = 5
    const val JESTH = 6
    const val ASADH = 7
    const val SRAP = 8
    const val PHATRABOT = 9
    const val ASSOCH = 10
    const val KADEUK = 11
    const val PATHAMASADH = 12
    const val TUTIYASADH = 13

    /**
     * Index of a day within a lunar month: 0..14 are the 1st..15th waxing days ("kert"),
     * 15 onward the 1st..15th waning days ("roach").
     */
    fun waxing(day: Int): Int = day - 1
    fun waning(day: Int): Int = 14 + day

    /**
     * The Gregorian date of [dayIndex] in lunar [month], for the occurrence whose date falls in
     * Gregorian [year]. Returns (year, month 1–12, day).
     */
    fun gregorianDate(year: Int, month: Int, dayIndex: Int): Triple<Int, Int, Int> {
        require(year in 1901..2199) { "Year $year is outside the supported range" }
        var monthStart = epochDay(1900, 1, 1)
        var lunarMonth = BOSS
        while (true) {
            val be = buddhistEraYear(monthStart)
            if (lunarMonth == month) {
                val date = civilFromEpochDay(monthStart + dayIndex)
                if (date.first == year) return date
                if (date.first > year) error("No ${month}/${dayIndex} in $year")
            }
            monthStart += daysInMonth(lunarMonth, be)
            lunarMonth = nextMonth(lunarMonth, buddhistEraYear(monthStart))
        }
    }

    // --- Year type -------------------------------------------------------------------------

    private fun aharkun(be: Int): Long = (be * 292207L + 499) / 800 + 4

    private fun kromthupul(be: Int): Long = 800 - (be * 292207L + 499) % 800

    private fun isSolarLeap(be: Int): Boolean = kromthupul(be) <= 207

    private fun avoman(be: Int): Long = (11 * aharkun(be) + 25) % 692

    private fun bodithey(be: Int): Long {
        val ahk = aharkun(be)
        return ((11 * ahk + 25) / 692 + ahk + 29) % 30
    }

    /** 0 normal, 1 bodithey leap (extra month), 2 avoman leap (extra day), 3 both. */
    private fun boditheyLeap(be: Int): Int {
        val avoman = avoman(be)
        val bodithey = bodithey(be)
        var boditheyLeap = bodithey >= 25 || bodithey <= 5
        val avomanLeap = if (isSolarLeap(be)) {
            avoman <= 126
        } else {
            avoman <= 137 && avoman(be + 1) != 0L
        }
        if (bodithey == 25L && bodithey(be + 1) == 5L) boditheyLeap = false
        if (bodithey == 24L && bodithey(be + 1) == 6L) boditheyLeap = true
        return when {
            boditheyLeap && avomanLeap -> 3
            boditheyLeap -> 1
            avomanLeap -> 2
            else -> 0
        }
    }

    /** What the year actually gets: 0 normal, 1 extra month, 2 extra day (never both in one year). */
    private fun yearLeapType(be: Int): Int {
        val b = boditheyLeap(be)
        return when {
            b == 3 -> 1
            b == 1 || b == 2 -> b
            boditheyLeap(be - 1) == 3 -> 2
            else -> 0
        }
    }

    private fun daysInMonth(month: Int, be: Int): Int = when {
        month == JESTH && yearLeapType(be) == 2 -> 30
        month == PATHAMASADH || month == TUTIYASADH -> 30
        month % 2 == 0 -> 29
        else -> 30
    }

    private fun nextMonth(month: Int, be: Int): Int = when (month) {
        JESTH -> if (yearLeapType(be) == 1) PATHAMASADH else ASADH
        KADEUK -> MIGASIR
        PATHAMASADH -> TUTIYASADH
        TUTIYASADH -> SRAP
        else -> month + 1
    }

    /** The Buddhist Era year in effect on a date; it changes around the Khmer New Year in April. */
    private fun buddhistEraYear(epochDay: Long): Int {
        val (year, month, _) = civilFromEpochDay(epochDay)
        return if (month <= 4) year + 543 else year + 544
    }

    // --- Gregorian day counting (no java.time, which needs Android 8) ----------------------------

    /** Days since 1970-01-01 (Howard Hinnant's days_from_civil). */
    internal fun epochDay(year: Int, month: Int, day: Int): Long {
        val y = (if (month <= 2) year - 1 else year).toLong()
        val era = Math.floorDiv(y, 400L)
        val yoe = y - era * 400
        val mp = (month + 9) % 12
        val doy = (153 * mp + 2) / 5 + day - 1
        val doe = yoe * 365 + yoe / 4 - yoe / 100 + doy
        return era * 146097 + doe - 719468
    }

    /** (year, month 1–12, day) for days since 1970-01-01 (Howard Hinnant's civil_from_days). */
    internal fun civilFromEpochDay(epochDay: Long): Triple<Int, Int, Int> {
        val z = epochDay + 719468
        val era = Math.floorDiv(z, 146097L)
        val doe = z - era * 146097
        val yoe = (doe - doe / 1460 + doe / 36524 - doe / 146096) / 365
        val doy = doe - (365 * yoe + yoe / 4 - yoe / 100)
        val mp = (5 * doy + 2) / 153
        val day = (doy - (153 * mp + 2) / 5 + 1).toInt()
        val month = (if (mp < 10) mp + 3 else mp - 9).toInt()
        val year = (yoe + era * 400 + if (month <= 2) 1 else 0).toInt()
        return Triple(year, month, day)
    }
}
