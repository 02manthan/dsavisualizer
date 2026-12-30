package com.example.dsavisualizer.algorithm

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class BubbleSortTest {

    @Test
    fun `sorts array and ends with finished step`() {
        val steps = bubbleSortWithSteps(listOf(8, 3, 5))

        // First page holds the untouched starting array
        assertEquals(listOf(8, 3, 5), steps.first().array)
        assertFalse(steps.first().isFinished)

        // Last page holds the sorted array and marks everything finished
        val last = steps.last()
        assertEquals(listOf(3, 5, 8), last.array)
        assertTrue(last.isFinished)
        assertEquals(setOf(0, 1, 2), last.sortedIndices)
    }

    @Test
    fun `early snapshots are not mutated by later swaps`() {
        val steps = bubbleSortWithSteps(listOf(5, 1))

        // Step 0: Start -> [5, 1]
        // Step 1: Compare 5 and 1 -> [5, 1], swapped = false
        // Step 2: Swap 5 and 1 -> [1, 5], swapped = true
        // Step 3: Sorted! -> [1, 5], isFinished = true
        assertEquals(4, steps.size)
        assertEquals(listOf(5, 1), steps[0].array)
        assertEquals(listOf(5, 1), steps[1].array)
        assertFalse(steps[1].swapped)
        assertEquals(listOf(1, 5), steps[2].array)
        assertTrue(steps[2].swapped)
        assertTrue(steps[3].isFinished)
    }

    @Test
    fun `handles empty and single-element lists`() {
        val emptySteps = bubbleSortWithSteps(emptyList())
        assertEquals(1, emptySteps.size)
        assertTrue(emptySteps.first().isFinished)

        val singleSteps = bubbleSortWithSteps(listOf(42))
        assertEquals(listOf(42), singleSteps.last().array)
        assertTrue(singleSteps.last().isFinished)
        assertEquals(setOf(0), singleSteps.last().sortedIndices)
    }
}
