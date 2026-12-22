package com.tk.quicksearch.search.apps

import androidx.compose.runtime.compositionLocalOf
import androidx.compose.ui.unit.Dp
import com.tk.quicksearch.search.core.SearchUiConfigState
import com.tk.quicksearch.search.core.SearchUiState
import com.tk.quicksearch.search.data.preferences.UiPreferences
import com.tk.quicksearch.shared.ui.theme.DesignTokens

/**
 * Super Compact Mode: a denser app grid with its own row and column counts. It is an option of
 * Compact Layout, so it only applies while that is on; read it through [activeSuperCompactGrid].
 */
data class SuperCompactGrid(
    val enabled: Boolean = false,
    val rows: Int = DEFAULT_ROWS,
    val columns: Int = DEFAULT_COLUMNS,
) {
    fun normalized(): SuperCompactGrid =
        copy(rows = rows.coerceIn(MIN_ROWS, MAX_ROWS), columns = columns.coerceIn(MIN_COLUMNS, MAX_COLUMNS))

    companion object {
        const val MIN_ROWS = 1
        const val MAX_ROWS = 6
        const val DEFAULT_ROWS = 3
        const val MIN_COLUMNS = 4

        /** More columns would leave cells well under the 48dp touch target on a phone. */
        const val MAX_COLUMNS = 7
        const val DEFAULT_COLUMNS = 6
    }
}

internal val LocalSuperCompactActive = compositionLocalOf { false }

internal val SearchUiState.activeSuperCompactGrid: SuperCompactGrid?
    get() = superCompactGrid.takeIf { it.enabled && !cardLayoutEnabled }

internal val SearchUiConfigState.activeSuperCompactGrid: SuperCompactGrid?
    get() = superCompactGrid.takeIf { it.enabled && !cardLayoutEnabled }

/** Phone columns of the app grid: Super Compact Mode's while it applies, otherwise Apps Per Row. */
internal val SearchUiState.effectivePhoneAppGridColumns: Int
    get() = activeSuperCompactGrid?.columns ?: phoneAppGridColumns

internal val SearchUiConfigState.effectivePhoneAppGridColumns: Int
    get() = activeSuperCompactGrid?.columns ?: phoneAppGridColumns

/** Rows of suggested apps on Home. */
internal val SearchUiState.homeAppRowCount: Int
    get() = activeSuperCompactGrid?.rows ?: ROW_COUNT

internal val SearchUiConfigState.homeAppRowCount: Int
    get() = activeSuperCompactGrid?.rows ?: ROW_COUNT

/** The largest icon size step, up to [step], whose icon fits in [cellWidth]. */
internal fun iconSizeStepFitting(step: Int, cellWidth: Dp): Int =
    (step downTo UiPreferences.MIN_APP_ICON_SIZE_STEP)
        .firstOrNull { DesignTokens.AppIconSize * UiPreferences.appIconSizeScale(it) <= cellWidth }
        ?: UiPreferences.MIN_APP_ICON_SIZE_STEP
