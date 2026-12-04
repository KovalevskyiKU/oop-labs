package com.kovalevskyi.sudoku.game

import com.kovalevskyi.sudoku.game.SudokuGridTest.Companion.PUZZLE
import com.kovalevskyi.sudoku.game.SudokuGridTest.Companion.SOLUTION
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class SudokuGameTest {

    private val game = SudokuGame(SudokuGrid.parse(PUZZLE))

    @Test
    fun nothingIsSelectedAtStart() {
        assertEquals(SudokuGame.NO_SELECTION, game.selectedCell)
        assertFalse(game.enter(4))
    }

    @Test
    fun entersAndErasesValuesInEmptyCells() {
        game.select(0, 2)
        assertEquals(2, game.selectedCell)
        assertTrue(game.enter(4))
        assertEquals(4, game.valueAt(0, 2))
        assertTrue(game.erase())
        assertEquals(SudokuGrid.EMPTY, game.valueAt(0, 2))
    }

    @Test
    fun givenCellsCannotBeChanged() {
        game.select(0, 0)
        assertTrue(game.isGiven(0, 0))
        assertFalse(game.enter(1))
        assertEquals(5, game.valueAt(0, 0))
        assertEquals(SudokuGrid.parse(PUZZLE), game.puzzle)
    }

    @Test
    fun checkReportsIncompleteGrid() {
        assertEquals(CheckResult.Incomplete(51), game.check())
    }

    @Test
    fun checkReportsConflicts() {
        game.select(0, 2)
        game.enter(5)
        assertEquals(setOf(0, 2), game.conflicts())
        assertEquals(CheckResult.Errors(2), game.check())
    }

    @Test
    fun checkReportsSolvedGrid() {
        val solved = SudokuGame(SudokuGrid.parse(PUZZLE), SudokuGrid.parse(SOLUTION))
        assertEquals(CheckResult.Solved, solved.check())
        assertEquals(SudokuGrid.parse(SOLUTION), solved.grid)
    }

    @Test(expected = IllegalArgumentException::class)
    fun entriesMustKeepGivens() {
        val entries = SudokuGrid.parse(PUZZLE)
        entries[0, 0] = 1
        SudokuGame(SudokuGrid.parse(PUZZLE), entries)
    }
}
