package com.eangly.khmer_calture.data.repository

import java.util.Calendar
import javax.inject.Inject

/** Today's date, behind an interface so tests can pin it. */
interface CurrentDate {
    /** 1–12 */
    fun month(): Int

    /** 1–366 */
    fun dayOfYear(): Int
}

class SystemCurrentDate @Inject constructor() : CurrentDate {
    override fun month(): Int = Calendar.getInstance().get(Calendar.MONTH) + 1
    override fun dayOfYear(): Int = Calendar.getInstance().get(Calendar.DAY_OF_YEAR)
}
