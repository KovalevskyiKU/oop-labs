package com.kovalevskyi.sudoku.game

/**
 * State of one Sudoku game: the puzzle, the player's entries and the selected cell.
 */
class SudokuGame(puzzle: SudokuGrid, entries: SudokuGrid = puzzle) {

    private val givens: SudokuGrid = puzzle.copy()
    private val current: SudokuGrid = entries.copy()

    /** Selected cell index (`row * 9 + col`) or `-1` if nothing is selected. */
    var selectedCell: Int = NO_SELECTION
        private set

    init {
        for (row in 0 until SudokuGrid.SIZE) {
            for (col in 0 until SudokuGrid.SIZE) {
                require(givens.isEmpty(row, col) || givens[row, col] == current[row, col]) {
                    "Entries must keep the given cells"
                }
            }
        }
    }

    val grid: SudokuGrid
        get() = current.copy()

    val puzzle: SudokuGrid
        get() = givens.copy()

    fun valueAt(row: Int, col: Int): Int = current[row, col]

    fun isGiven(row: Int, col: Int): Boolean = !givens.isEmpty(row, col)

    fun select(row: Int, col: Int) {
        selectedCell = row * SudokuGrid.SIZE + col
    }

    /** Writes [value] into the selected cell. Returns `false` if nothing changed. */
    fun enter(value: Int): Boolean {
        if (selectedCell == NO_SELECTION) return false
        val row = selectedCell / SudokuGrid.SIZE
        val col = selectedCell % SudokuGrid.SIZE
        if (isGiven(row, col)) return false
        current[row, col] = value
        return true
    }

    /** Clears the selected cell. */
    fun erase(): Boolean = enter(SudokuGrid.EMPTY)

    fun conflicts(): Set<Int> = SudokuValidator.findConflicts(current)

    /** Checks the player's grid. */
    fun check(): CheckResult {
        val conflicts = conflicts()
        return when {
            conflicts.isNotEmpty() -> CheckResult.Errors(conflicts.size)
            current.isFull() -> CheckResult.Solved
            else -> CheckResult.Incomplete(SudokuGrid.CELL_COUNT - current.filledCount())
        }
    }

    companion object {
        const val NO_SELECTION = -1
    }
}

/**
 * Result of checking the player's grid.
 */
sealed class CheckResult {
    object Solved : CheckResult()
    data class Errors(val conflictingCells: Int) : CheckResult()
    data class Incomplete(val emptyCells: Int) : CheckResult()
}
