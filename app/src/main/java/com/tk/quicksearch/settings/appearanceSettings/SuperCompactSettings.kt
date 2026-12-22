package com.tk.quicksearch.settings.appearanceSettings

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.res.stringResource
import com.tk.quicksearch.R
import com.tk.quicksearch.search.appSettings.InlineSliderRow
import com.tk.quicksearch.search.apps.SuperCompactGrid
import com.tk.quicksearch.shared.ui.components.SegmentedTileContentPadding
import com.tk.quicksearch.shared.ui.components.SegmentedTileToggleHorizontalPadding
import com.tk.quicksearch.shared.ui.components.SettingsRevealVisibility
import com.tk.quicksearch.settings.shared.SettingsToggleRow
import com.tk.quicksearch.shared.ui.theme.DesignTokens
import com.tk.quicksearch.shared.util.hapticToggle
import com.tk.quicksearch.shared.util.isTablet
import kotlin.math.roundToInt

/** The Super Compact Mode switch, with its row and column sliders below while it's on. */
@Composable
internal fun SuperCompactTileContent(
    grid: SuperCompactGrid,
    onGridChange: (SuperCompactGrid) -> Unit,
) {
    Column {
        SettingsToggleRow(
            title = stringResource(R.string.settings_super_compact_title),
            subtitle = stringResource(R.string.settings_super_compact_desc),
            checked = grid.enabled,
            onCheckedChange = { onGridChange(grid.copy(enabled = it)) },
        )
        SettingsRevealVisibility(visible = grid.enabled) {
            SuperCompactGridSliders(
                grid = grid,
                onGridChange = onGridChange,
                modifier =
                    Modifier.padding(
                        start = SegmentedTileToggleHorizontalPadding,
                        end = SegmentedTileToggleHorizontalPadding,
                        bottom = SegmentedTileContentPadding,
                    ),
            )
        }
    }
}

/** Row and column sliders, shared by Settings and the app-setting search result. */
@Composable
internal fun SuperCompactGridSliders(
    grid: SuperCompactGrid,
    onGridChange: (SuperCompactGrid) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier.fillMaxWidth()) {
        CountSlider(
            title = stringResource(R.string.settings_super_compact_rows_title),
            value = grid.rows,
            range = SuperCompactGrid.MIN_ROWS..SuperCompactGrid.MAX_ROWS,
            onValueChange = { onGridChange(grid.copy(rows = it)) },
        )
        // Tablets choose their own column count.
        if (!isTablet()) {
            CountSlider(
                title = stringResource(R.string.settings_app_columns_title),
                value = grid.columns,
                range = SuperCompactGrid.MIN_COLUMNS..SuperCompactGrid.MAX_COLUMNS,
                onValueChange = { onGridChange(grid.copy(columns = it)) },
            )
        }
    }
}

@Composable
private fun CountSlider(
    title: String,
    value: Int,
    range: IntRange,
    onValueChange: (Int) -> Unit,
) {
    val view = LocalView.current
    Column(modifier = Modifier.padding(top = DesignTokens.SpacingSmall)) {
        Text(
            text = title,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurface,
        )
        InlineSliderRow(
            value = value.toFloat(),
            onValueChange = {
                val count = it.roundToInt()
                if (count != value) {
                    hapticToggle(view)()
                    onValueChange(count)
                }
            },
            valueRange = range.first.toFloat()..range.last.toFloat(),
            steps = range.last - range.first - 1,
            label = value.toString(),
        )
    }
}
