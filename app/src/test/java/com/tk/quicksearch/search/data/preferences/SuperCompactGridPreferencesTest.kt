package com.tk.quicksearch.search.data.preferences

import android.content.Context
import android.content.ContextWrapper
import android.content.SharedPreferences
import com.tk.quicksearch.search.apps.SuperCompactGrid
import org.junit.Assert.assertEquals
import org.junit.Test

class SuperCompactGridPreferencesTest {
    private val stored = InMemorySharedPreferences()
    private val preferences =
        UiPreferences(
            object : ContextWrapper(null) {
                override fun getApplicationContext(): Context = this

                override fun getSharedPreferences(
                    name: String?,
                    mode: Int,
                ): SharedPreferences = stored
            },
        )

    @Test
    fun isOffWithDefaultCountsUntilSet() {
        assertEquals(SuperCompactGrid(), preferences.getSuperCompactGrid())
    }

    @Test
    fun returnsTheSavedGrid() {
        val grid = SuperCompactGrid(enabled = true, rows = 5, columns = 7)

        preferences.setSuperCompactGrid(grid)

        assertEquals(grid, preferences.getSuperCompactGrid())
    }

    @Test
    fun keepsTheCountsWhileTurnedOff() {
        val grid = SuperCompactGrid(enabled = false, rows = 6, columns = 4)

        preferences.setSuperCompactGrid(grid)

        assertEquals(grid, preferences.getSuperCompactGrid())
    }

    @Test
    fun bringsStoredCountsBackIntoRange() {
        stored.edit()
            .putInt(UiPreferences.KEY_SUPER_COMPACT_ROWS, 99)
            .putInt(UiPreferences.KEY_SUPER_COMPACT_COLUMNS, 1)
            .apply()

        assertEquals(
            SuperCompactGrid(rows = SuperCompactGrid.MAX_ROWS, columns = SuperCompactGrid.MIN_COLUMNS),
            preferences.getSuperCompactGrid(),
        )
    }
}
