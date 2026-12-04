package com.kovalevskyi.sudoku.game

import kotlin.random.Random

/**
 * Backtracking Sudoku solver.
 */
class SudokuSolver(private val random: Random? = null) {

    /** Returns a solved copy of [grid], or `null` if it has no solution. */
    fun solve(grid: SudokuGrid): SudokuGrid? {
        if (!isConsistent(grid)) return null
        val work = grid.copy()
        return if (fill(work)) work else null
    }

    /** Counts solutions of [grid], stopping as soon as [limit] solutions are found. */
    fun countSolutions(grid: SudokuGrid, limit: Int = 2): Int {
        if (!isConsistent(grid)) return 0
        return count(grid.copy(), limit)
    }

    private fun fill(grid: SudokuGrid): Boolean {
        val cell = findEmpty(grid) ?: return true
        val (row, col) = cell
        for (value in candidates()) {
            if (grid.canPlace(row, col, value)) {
                grid[row, col] = value
                if (fill(grid)) return true
                grid[row, col] = SudokuGrid.EMPTY
            }
        }
        return false
    }

    private fun count(grid: SudokuGrid, limit: Int): Int {
        val cell = findEmpty(grid) ?: return 1
        val (row, col) = cell
        var found = 0
        for (value in 1..SudokuGrid.SIZE) {
            if (grid.canPlace(row, col, value)) {
                grid[row, col] = value
                found += count(grid, limit - found)
                grid[row, col] = SudokuGrid.EMPTY
                if (found >= limit) break
            }
        }
        return found
    }

    private fun candidates(): List<Int> {
        val values = (1..SudokuGrid.SIZE).toList()
        return if (random == null) values else values.shuffled(random)
    }

    private fun findEmpty(grid: SudokuGrid): Pair<Int, Int>? {
        for (row in 0 until SudokuGrid.SIZE) {
            for (col in 0 until SudokuGrid.SIZE) {
                if (grid.isEmpty(row, col)) return row to col
            }
        }
        return null
    }

    private fun isConsistent(grid: SudokuGrid): Boolean = SudokuValidator.findConflicts(grid).isEmpty()
}
