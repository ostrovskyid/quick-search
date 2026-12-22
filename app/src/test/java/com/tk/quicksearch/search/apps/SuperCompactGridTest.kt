package com.tk.quicksearch.search.apps

import androidx.compose.ui.unit.dp
import com.tk.quicksearch.search.core.SearchUiConfigState
import com.tk.quicksearch.search.data.preferences.UiPreferences
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class SuperCompactGridTest {
    private val grid = SuperCompactGrid(enabled = true, rows = 5, columns = 7)

    @Test
    fun replacesRowsAndColumnsWhileCompactLayoutIsOn() {
        val state = SearchUiConfigState(cardLayoutEnabled = false, phoneAppGridColumns = 4, superCompactGrid = grid)

        assertEquals(7, state.effectivePhoneAppGridColumns)
        assertEquals(5, state.homeAppRowCount)
    }

    @Test
    fun doesNotApplyWithoutCompactLayoutOrWhenOff() {
        val cards = SearchUiConfigState(cardLayoutEnabled = true, phoneAppGridColumns = 4, superCompactGrid = grid)
        val off = cards.copy(cardLayoutEnabled = false, superCompactGrid = grid.copy(enabled = false))

        for (state in listOf(cards, off)) {
            assertNull(state.activeSuperCompactGrid)
            assertEquals(4, state.effectivePhoneAppGridColumns)
            assertEquals(ROW_COUNT, state.homeAppRowCount)
        }
    }

    @Test
    fun normalizesOutOfRangeCounts() {
        assertEquals(
            SuperCompactGrid(rows = SuperCompactGrid.MIN_ROWS, columns = SuperCompactGrid.MAX_COLUMNS),
            SuperCompactGrid(rows = 0, columns = 40).normalized(),
        )
    }

    @Test
    fun iconsShrinkOnlyWhenTheyDoNotFit() {
        assertEquals(3, iconSizeStepFitting(step = 3, cellWidth = 80.dp))
        // Step 0 is 40dp and each step adds 4dp.
        assertEquals(1, iconSizeStepFitting(step = 6, cellWidth = 45.dp))
        assertEquals(UiPreferences.MIN_APP_ICON_SIZE_STEP, iconSizeStepFitting(step = 6, cellWidth = 20.dp))
    }
}
