package com.tk.quicksearch.searchEngines.engineStrip

import androidx.compose.ui.unit.dp
import org.junit.Assert.assertEquals
import org.junit.Test

class InsetSearchBarGeometryTest {
    private val spacing = InsetSearchBarGeometry.BarTopSpacing + InsetSearchBarGeometry.BarBottomSpacing

    @Test
    fun cardReachesOverTheDefaultBarUntilItIsMeasured() {
        assertEquals(spacing + 56.dp, InsetSearchBarGeometry.overlapFor(0.dp))
        assertEquals(spacing + 70.dp, InsetSearchBarGeometry.overlapFor(70.dp))
    }

    @Test
    fun cardFitsAShorterSuperCompactBar() {
        assertEquals(spacing + 48.dp, InsetSearchBarGeometry.overlapFor(48.dp, minBarHeight = 48.dp))
        assertEquals(spacing + 60.dp, InsetSearchBarGeometry.overlapFor(60.dp, minBarHeight = 48.dp))
    }
}
