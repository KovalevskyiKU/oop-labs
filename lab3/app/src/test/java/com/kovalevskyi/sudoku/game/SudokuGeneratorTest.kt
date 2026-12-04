package com.kovalevskyi.sudoku.game

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import kotlin.random.Random

class SudokuGeneratorTest {

    @Test
    fun generatesUniquePuzzlesForEveryDifficulty() {
        for (difficulty in Difficulty.values()) {
            val (puzzle, solution) = SudokuGenerator(Random(difficulty.ordinal)).generate(difficulty)

            assertTrue(SudokuValidator.isSolved(solution))
            assertTrue(puzzle.filledCount() >= difficulty.givens)
            assertEquals(1, SudokuSolver().countSolutions(puzzle))
            assertEquals(solution, SudokuSolver().solve(puzzle))
            for (row in 0 until SudokuGrid.SIZE) {
                for (col in 0 until SudokuGrid.SIZE) {
                    assertTrue(puzzle.isEmpty(row, col) || puzzle[row, col] == solution[row, col])
                }
            }
        }
    }

    @Test
    fun easyPuzzleHasExactlyRequiredGivens() {
        val puzzle = SudokuGenerator(Random(7)).generate(Difficulty.EASY).puzzle
        assertEquals(Difficulty.EASY.givens, puzzle.filledCount())
    }

    @Test
    fun harderPuzzlesHaveFewerGivens() {
        val easy = SudokuGenerator(Random(3)).generate(Difficulty.EASY).puzzle.filledCount()
        val hard = SudokuGenerator(Random(3)).generate(Difficulty.HARD).puzzle.filledCount()
        assertTrue(hard < easy)
    }

    @Test
    fun differentSeedsGiveDifferentPuzzles() {
        assertNotEquals(
            SudokuGenerator(Random(1)).generate(Difficulty.MEDIUM),
            SudokuGenerator(Random(2)).generate(Difficulty.MEDIUM),
        )
    }
}
