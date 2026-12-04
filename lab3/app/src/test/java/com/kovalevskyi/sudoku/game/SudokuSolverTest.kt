package com.kovalevskyi.sudoku.game

import com.kovalevskyi.sudoku.game.SudokuGridTest.Companion.PUZZLE
import com.kovalevskyi.sudoku.game.SudokuGridTest.Companion.SOLUTION
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import kotlin.random.Random

class SudokuSolverTest {

    private val solver = SudokuSolver()

    @Test
    fun solvesClassicPuzzle() {
        assertEquals(SudokuGrid.parse(SOLUTION), solver.solve(SudokuGrid.parse(PUZZLE)))
    }

    @Test
    fun puzzleHasUniqueSolution() {
        assertEquals(1, solver.countSolutions(SudokuGrid.parse(PUZZLE)))
    }

    @Test
    fun emptyGridHasManySolutions() {
        assertEquals(2, solver.countSolutions(SudokuGrid()))
        assertEquals(5, solver.countSolutions(SudokuGrid(), limit = 5))
    }

    @Test
    fun randomSolverFillsEmptyGrid() {
        val solved = SudokuSolver(Random(1)).solve(SudokuGrid())!!
        assertTrue(SudokuValidator.isSolved(solved))
    }

    @Test
    fun returnsNothingForContradictoryGrid() {
        val grid = SudokuGrid.parse(PUZZLE)
        grid[0, 2] = 5
        assertNull(solver.solve(grid))
        assertEquals(0, solver.countSolutions(grid))
    }

    @Test
    fun returnsNothingForUnsolvableGrid() {
        // No conflicts yet, but cell (0, 8) has no possible value.
        val grid = SudokuGrid.parse("12345678." + ".".repeat(9) + "........9" + ".".repeat(54))
        assertNull(solver.solve(grid))
    }
}
