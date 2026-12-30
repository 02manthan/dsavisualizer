package com.example.dsavisualizer.algorithm

import com.example.dsavisualizer.model.SortStep

/**
 * Runs Bubble Sort on [input] and returns a flipbook of [SortStep] snapshots
 * instead of only returning the final sorted array.
 */
fun bubbleSortWithSteps(input: List<Int>): List<SortStep> {
    if (input.isEmpty()) {
        return listOf(
            SortStep(
                array = emptyList(),
                isFinished = true,
                description = "Nothing to sort (empty array)"
            )
        )
    }

    val steps = mutableListOf<SortStep>()
    val arr = input.toMutableList()
    val sorted = mutableSetOf<Int>()
    val n = arr.size

    // Page 1: Starting state before any comparisons
    steps += SortStep(
        array = arr.toList(),
        description = "Start: ${arr.joinToString(", ")}"
    )

    for (i in 0 until n - 1) {
        var swappedInPass = false

        for (j in 0 until n - i - 1) {
            // Snapshot 1: Highlight the two elements we are about to compare
            steps += SortStep(
                array = arr.toList(),
                comparingIndices = Pair(j, j + 1),
                swapped = false,
                sortedIndices = sorted.toSet(),
                description = "Compare ${arr[j]} and ${arr[j + 1]}"
            )

            if (arr[j] > arr[j + 1]) {
                val temp = arr[j]
                arr[j] = arr[j + 1]
                arr[j + 1] = temp
                swappedInPass = true

                // Snapshot 2: Show the array right after swapping them
                steps += SortStep(
                    array = arr.toList(),
                    comparingIndices = Pair(j, j + 1),
                    swapped = true,
                    sortedIndices = sorted.toSet(),
                    description = "Swap ${arr[j + 1]} and ${arr[j]}"
                )
            }
        }

        // After each outer pass, the largest remaining item has bubbled to its final seat
        sorted += (n - 1 - i)

        // Optimization: if no swaps happened in a full pass, the rest is already sorted
        if (!swappedInPass) {
            sorted.addAll(0 until n - 1 - i)
            break
        }
    }

    // Ensure every index is marked sorted on the final page
    sorted.addAll(arr.indices)

    steps += SortStep(
        array = arr.toList(),
        sortedIndices = sorted.toSet(),
        isFinished = true,
        description = "Sorted!"
    )

    return steps
}
