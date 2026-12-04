package com.kovalevskyi.sudoku.game

import kotlin.random.Random

/**
 * Generated puzzle together with its unique solution.
 */
data class Puzzle(val puzzle: SudokuGrid, val solution: SudokuGrid)

/**
 * Generates Sudoku puzzles that have exactly one solution.
 *
 * A random full grid is built first, then cells are removed in random order
 * as long as the puzzle still has a unique solution and more givens than required.
 */
class SudokuGenerator(private val random: Random = Random.Default) {

    fun generate(difficulty: Difficulty): Puzzle {
        val solution = checkNotNull(SudokuSolver(random).solve(SudokuGrid())) { "Empty grid must be solvable" }
        val puzzle = solution.copy()
        val checker = SudokuSolver()
        for (cell in (0 until SudokuGrid.CELL_COUNT).shuffled(random)) {
            if (puzzle.filledCount() <= difficulty.givens) break
            val row = cell / SudokuGrid.SIZE
            val col = cell % SudokuGrid.SIZE
            val removed = puzzle[row, col]
            puzzle[row, col] = SudokuGrid.EMPTY
            if (checker.countSolutions(puzzle) != 1) {
                puzzle[row, col] = removed
            }
        }
        return Puzzle(puzzle, solution)
    }
}
