package com.kovalevskyi.sudoku.game

/**
 * Checks Sudoku rules.
 */
object SudokuValidator {

    /** Returns cells (as `row * 9 + col`) whose values repeat in a row, column or box. */
    fun findConflicts(grid: SudokuGrid): Set<Int> {
        val conflicts = mutableSetOf<Int>()
        for (row in 0 until SudokuGrid.SIZE) {
            for (col in 0 until SudokuGrid.SIZE) {
                val value = grid[row, col]
                if (value != SudokuGrid.EMPTY && !grid.canPlace(row, col, value)) {
                    conflicts += row * SudokuGrid.SIZE + col
                }
            }
        }
        return conflicts
    }

    /** A grid is solved when it is full and has no conflicts. */
    fun isSolved(grid: SudokuGrid): Boolean = grid.isFull() && findConflicts(grid).isEmpty()
}
