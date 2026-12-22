package com.tk.quicksearch.search.searchScreen.shared

import androidx.annotation.StringRes
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.tk.quicksearch.search.apps.LocalSuperCompactActive
import com.tk.quicksearch.shared.ui.components.AppIconButton
import com.tk.quicksearch.shared.ui.icons.MaterialSymbols

/** A section's More action, shown as an arrow at the end of its last row. */
@Immutable
internal class InlineMoreAction(val label: String, val onClick: () -> Unit)

/**
 * The More action to pass to every [ResultSegment] of a section, or null when the section shows its
 * own More button. Super Compact Mode moves More into the last row, so it takes no row of its own.
 * A section must skip its More button (and the divider above it) whenever this is not null.
 */
@Composable
internal fun inlineMoreAction(
    visible: Boolean,
    @StringRes textResId: Int,
    onClick: () -> Unit,
): InlineMoreAction? =
    if (visible && LocalSuperCompactActive.current) InlineMoreAction(stringResource(textResId), onClick) else null

/** True inside a row narrowed by the More arrow, so long text can wrap further instead of being cut. */
internal val LocalInlineMoreShown = compositionLocalOf { false }

/**
 * A flat result row that gives up its end to [action]'s 48dp arrow button, or takes the full width when
 * null. In Super Compact Mode [content] stays in the same place either way, so a row keeps its state
 * (an open menu, for example) when the arrow comes or goes.
 */
@Composable
internal fun InlineMoreRow(
    action: InlineMoreAction?,
    content: @Composable () -> Unit,
) {
    if (!LocalSuperCompactActive.current) {
        content()
        return
    }
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(modifier = Modifier.weight(1f)) {
            CompositionLocalProvider(LocalInlineMoreShown provides (action != null), content = content)
        }
        if (action != null) {
            AppIconButton(onClick = action.onClick, tooltip = action.label) {
                Icon(
                    imageVector = MaterialSymbols.ExpandMore,
                    contentDescription = action.label,
                    tint = MaterialTheme.colorScheme.primary,
                )
            }
        }
    }
}
