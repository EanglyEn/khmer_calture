package com.eangly.khmer_calture.ui.app

import com.eangly.khmer_calture.data.model.AppStyle
import com.eangly.khmer_calture.data.model.ColorTheme
import com.eangly.khmer_calture.data.model.TextSize
import com.eangly.khmer_calture.data.model.ThemeMode

data class AppLook(
    val colorTheme: ColorTheme,
    val style: AppStyle,
    val themeMode: ThemeMode,
    val textSize: TextSize,
)

