package com.kovalevskyi.sudoku.game

import com.kovalevskyi.sudoku.game.SudokuGridTest.Companion.PUZZLE
import com.kovalevskyi.sudoku.game.SudokuGridTest.Companion.SOLUTION
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class SudokuValidatorTest {

    @Test
    fun correctGridsHaveNoConflicts() {
        assertTrue(SudokuValidator.findConflicts(SudokuGrid.parse(PUZZLE)).isEmpty())
        assertTrue(SudokuValidator.isSolved(SudokuGrid.parse(SOLUTION)))
    }

    @Test
    fun findsRepeatedValues() {
        val grid = SudokuGrid.parse(PUZZLE)
        grid[0, 2] = 5
        assertEquals(setOf(0, 2), SudokuValidator.findConflicts(grid))
        assertFalse(SudokuValidator.isSolved(grid))
    }

    @Test
    fun incompleteGridIsNotSolved() {
        assertFalse(SudokuValidator.isSolved(SudokuGrid.parse(PUZZLE)))
    }
}
