package com.kovalevskyi.sudoku.game

/**
 * 9x9 Sudoku grid. Empty cells hold [EMPTY].
 */
class SudokuGrid(cells: IntArray = IntArray(CELL_COUNT)) {

    private val cells: IntArray = cells.copyOf()

    init {
        require(cells.size == CELL_COUNT) { "Grid must have $CELL_COUNT cells" }
        require(cells.all { it in EMPTY..SIZE }) { "Cell values must be in 0..$SIZE" }
    }

    operator fun get(row: Int, col: Int): Int = cells[index(row, col)]

    operator fun set(row: Int, col: Int, value: Int) {
        require(value in EMPTY..SIZE) { "Value must be in 0..$SIZE" }
        cells[index(row, col)] = value
    }

    fun isEmpty(row: Int, col: Int): Boolean = get(row, col) == EMPTY

    fun isFull(): Boolean = cells.none { it == EMPTY }

    fun filledCount(): Int = cells.count { it != EMPTY }

    /** Checks whether [value] can be placed at the cell without breaking Sudoku rules. */
    fun canPlace(row: Int, col: Int, value: Int): Boolean {
        for (i in 0 until SIZE) {
            if (i != col && get(row, i) == value) return false
            if (i != row && get(i, col) == value) return false
        }
        val boxRow = row / BOX * BOX
        val boxCol = col / BOX * BOX
        for (r in boxRow until boxRow + BOX) {
            for (c in boxCol until boxCol + BOX) {
                if ((r != row || c != col) && get(r, c) == value) return false
            }
        }
        return true
    }

    fun copy(): SudokuGrid = SudokuGrid(cells)

    fun toIntArray(): IntArray = cells.copyOf()

    override fun equals(other: Any?): Boolean = other is SudokuGrid && cells.contentEquals(other.cells)

    override fun hashCode(): Int = cells.contentHashCode()

    override fun toString(): String = cells.toList().chunked(SIZE).joinToString("\n") { it.joinToString("") }

    companion object {
        const val SIZE = 9
        const val BOX = 3
        const val CELL_COUNT = SIZE * SIZE
        const val EMPTY = 0

        private fun index(row: Int, col: Int): Int {
            require(row in 0 until SIZE && col in 0 until SIZE) { "Cell ($row, $col) is outside the grid" }
            return row * SIZE + col
        }

        /** Parses a grid from 81 characters, where digits are values and '0' or '.' are empty cells. */
        fun parse(text: String): SudokuGrid {
            val digits = text.filterNot { it.isWhitespace() }
            require(digits.length == CELL_COUNT) { "Expected $CELL_COUNT cells, got ${digits.length}" }
            return SudokuGrid(IntArray(CELL_COUNT) { i ->
                val ch = digits[i]
                if (ch == '.') EMPTY else ch.digitToInt()
            })
        }
    }
}
