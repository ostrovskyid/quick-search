package com.tk.quicksearch.search.core

import androidx.lifecycle.viewModelScope
import com.tk.quicksearch.search.apps.SuperCompactGrid
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

// One at a time, so dragging a slider saves its last value.
private val superCompactGridWrites = Dispatchers.IO.limitedParallelism(1)

internal fun SearchViewModel.setSuperCompactGrid(grid: SuperCompactGrid) {
    val normalized = grid.normalized()
    if (configState.value.superCompactGrid == normalized) return
    updateConfigState { it.copy(superCompactGrid = normalized) }
    viewModelScope.launch(superCompactGridWrites) {
        userPreferences.setSuperCompactGrid(normalized)
        // A larger grid needs more suggestions than were loaded for the old one.
        refreshAppSuggestions()
        saveStartupSurfaceSnapshotAsync(allowDuringQuery = true)
    }
}
