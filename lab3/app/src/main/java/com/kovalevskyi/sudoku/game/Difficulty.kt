package com.kovalevskyi.sudoku.game

/**
 * Puzzle difficulty defined by the number of given (pre-filled) cells.
 */
enum class Difficulty(val givens: Int) {
    EASY(40),
    MEDIUM(32),
    HARD(26)
}
