package com.kovalevskyi.sudoku.game

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class SudokuGridTest {

    @Test
    fun parsesAndPrintsGrid() {
        val grid = SudokuGrid.parse(PUZZLE)
        assertEquals(5, grid[0, 0])
        assertTrue(grid.isEmpty(0, 2))
        assertEquals(30, grid.filledCount())
        assertEquals(PUZZLE.replace('.', '0'), grid.toString().replace("\n", ""))
    }

    @Test
    fun checksRowColumnAndBoxRules() {
        val grid = SudokuGrid.parse(PUZZLE)
        assertFalse(grid.canPlace(0, 2, 5))
        assertFalse(grid.canPlace(0, 2, 8))
        assertFalse(grid.canPlace(0, 2, 9))
        assertTrue(grid.canPlace(0, 2, 4))
    }

    @Test
    fun copyIsIndependent() {
        val grid = SudokuGrid.parse(PUZZLE)
        val copy = grid.copy()
        copy[0, 2] = 4
        assertTrue(grid.isEmpty(0, 2))
        assertNotEquals(grid, copy)
        assertEquals(grid, SudokuGrid(grid.toIntArray()))
        assertEquals(grid.hashCode(), SudokuGrid(grid.toIntArray()).hashCode())
    }

    @Test
    fun reportsFullGrid() {
        assertFalse(SudokuGrid.parse(PUZZLE).isFull())
        assertTrue(SudokuGrid.parse(SOLUTION).isFull())
    }

    @Test(expected = IllegalArgumentException::class)
    fun rejectsWrongSize() {
        SudokuGrid(IntArray(80))
    }

    @Test(expected = IllegalArgumentException::class)
    fun rejectsWrongValue() {
        SudokuGrid()[0, 0] = 10
    }

    @Test(expected = IllegalArgumentException::class)
    fun rejectsCellOutsideGrid() {
        SudokuGrid()[9, 0]
    }

    @Test(expected = IllegalArgumentException::class)
    fun rejectsShortText() {
        SudokuGrid.parse("123")
    }

    companion object {
        const val PUZZLE = "53..7....6..195....98....6.8...6...34..8.3..17...2...6.6....28....419..5....8..79"
        const val SOLUTION = "534678912672195348198342567859761423426853791713924856961537284287419635345286179"
    }
}
