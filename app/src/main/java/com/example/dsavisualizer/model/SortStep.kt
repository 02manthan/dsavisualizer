package com.example.dsavisualizer.model

/**
 * Represents one frozen moment ("snapshot") during a sorting algorithm's execution.
 *
 * Algorithm code produces a List<SortStep>; the UI layer only reads and renders
 * these snapshots without knowing anything about how the sort works.
 */
data class SortStep(
    /** Read-only snapshot of the array values at this step. */
    val array: List<Int>,

    /** Two indices currently being compared, or null when no comparison is active. */
    val comparingIndices: Pair<Int, Int>? = null,

    /** Whether a swap occurred at this step. */
    val swapped: Boolean = false,

    /** Indices whose elements are already locked in their final sorted positions. */
    val sortedIndices: Set<Int> = emptySet(),

    /** True only on the final snapshot after sorting completes. */
    val isFinished: Boolean = false,

    /** Short human-readable caption for the UI (e.g., "Compare 8 and 3"). */
    val description: String = ""
)
