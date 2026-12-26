package com.eangly.khmer_calture.domain

import java.util.Calendar
import javax.inject.Inject

interface CurrentDate {
    fun month(): Int

    fun dayOfYear(): Int
}

class SystemCurrentDate @Inject constructor() : CurrentDate {
    override fun month(): Int = Calendar.getInstance().get(Calendar.MONTH) + 1
    override fun dayOfYear(): Int = Calendar.getInstance().get(Calendar.DAY_OF_YEAR)
}
