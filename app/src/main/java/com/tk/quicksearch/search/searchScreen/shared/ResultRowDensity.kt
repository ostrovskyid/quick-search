package com.tk.quicksearch.search.searchScreen.shared

import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.tk.quicksearch.search.apps.LocalSuperCompactActive
import com.tk.quicksearch.searchEngines.shared.SearchTargetConstants
import com.tk.quicksearch.shared.ui.theme.DesignTokens

/*
 * Vertical sizes of Home and result rows in each layout. Super Compact Mode takes the space out of
 * gaps and padding only: rows keep the minimum touch target and their text size.
 */

private val CompactResultRowInset = 3.dp
private val ResultRowMinHeight = 52.dp
private val SuperCompactRowVerticalPadding = DesignTokens.SpacingXSmall / 2

// Flat engine rows overlap their neighbours by 4dp in total, so 52dp rows end up 48dp apart.
private val SuperCompactEngineRowVerticalPadding = 14.dp

/**
 * Space between a flat result row and the dividers above and below it. Pinned items, section results,
 * Top Matches, and Search History all use it, so a row is the same height wherever it shows.
 * [roomy] rows (At a Glance) fill the stack's larger divider inset instead.
 */
@Composable
internal fun compactResultRowInset(roomy: Boolean = false): Dp =
    when {
        LocalSuperCompactActive.current -> 0.dp
        roomy -> LocalCardlessStackSpacing.current / 2
        else -> CompactResultRowInset
    }

@Composable
internal fun resultRowMinHeight(): Dp =
    if (LocalSuperCompactActive.current) DesignTokens.MinTouchTarget else ResultRowMinHeight

/** Vertical padding for a result row; halved when the card layout is off so flat rows sit closer. */
@Composable
internal fun resultRowVerticalPadding(base: Dp): Dp =
    when {
        LocalSuperCompactActive.current -> SuperCompactRowVerticalPadding
        LocalCompactLayoutEnabled.current -> base / 2
        else -> base
    }

/** Gap between a row's title and the lines under it. */
@Composable
internal fun resultRowTextSpacing(): Dp =
    if (LocalSuperCompactActive.current) 0.dp else DesignTokens.TextColumnSpacing

/** Vertical padding of a search engine row in the results, around its 24dp icon. */
@Composable
internal fun searchEngineRowVerticalPadding(): Dp =
    if (LocalSuperCompactActive.current) {
        SuperCompactEngineRowVerticalPadding
    } else {
        SearchTargetConstants.CARD_VERTICAL_PADDING
    }
