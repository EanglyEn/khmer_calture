package com.eangly.khmer_calture.ui.theme

import com.eangly.khmer_calture.data.model.AppStyle
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class StylesTest {

    @Test
    fun everyStyleLooksDifferent() {
        val specs = AppStyle.entries.map(::styleSpecFor)
        assertEquals(AppStyle.entries.size, specs.toSet().size)
    }

    @Test
    fun onlyLiquidGlass_usesGlassBars_andAFloatingTabBar() {
        // Live blur is costly on mid-range phones, so no other style may turn it on.
        val glass = AppStyle.entries.filter { styleSpecFor(it).glassBars }
        assertEquals(listOf(AppStyle.LIQUID_GLASS), glass)
        assertTrue(styleSpecFor(AppStyle.LIQUID_GLASS).floatingTabBar)
        assertEquals(CardLook.LIQUID, styleSpecFor(AppStyle.LIQUID_GLASS).cardLook)
    }

    @Test
    fun defaultStyle_keepsTheOriginalLook() {
        val spec = styleSpecFor(AppStyle.Default)
        assertEquals(BackgroundArt.LATTICE, spec.background)
        assertEquals(CardLook.GLASS, spec.cardLook)
        assertEquals(HomeHeaderLook.PHOTO, spec.homeHeader)
    }
}
