package com.kovalevskyi.sudoku.ui

import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.Button
import android.widget.GridLayout
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.os.LocaleListCompat
import com.kovalevskyi.sudoku.R
import com.kovalevskyi.sudoku.game.CheckResult
import com.kovalevskyi.sudoku.game.Difficulty
import com.kovalevskyi.sudoku.game.SudokuGame
import com.kovalevskyi.sudoku.game.SudokuGenerator
import com.kovalevskyi.sudoku.game.SudokuGrid
import timber.log.Timber

/**
 * Main screen: board, number pad, new game and check buttons.
 */
class MainActivity : AppCompatActivity() {

    private lateinit var board: SudokuBoardView
    private lateinit var game: SudokuGame
    private var difficulty = Difficulty.EASY
    private val generator = SudokuGenerator()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        board = findViewById(R.id.board)
        board.onCellSelected = { row, col ->
            game.select(row, col)
            board.invalidate()
        }
        createNumberPad(findViewById(R.id.number_pad))
        findViewById<Button>(R.id.button_erase).setOnClickListener { onValue(SudokuGrid.EMPTY) }
        findViewById<Button>(R.id.button_check).setOnClickListener { checkGame() }
        findViewById<Button>(R.id.button_new_game).setOnClickListener { startNewGame() }

        if (savedInstanceState != null) {
            restore(savedInstanceState)
        } else {
            startNewGame()
        }
    }

    private fun createNumberPad(pad: GridLayout) {
        for (value in 1..SudokuGrid.SIZE) {
            val button = Button(this).apply {
                text = value.toString()
                contentDescription = getString(R.string.enter_number, value)
                setOnClickListener { onValue(value) }
            }
            pad.addView(button, GridLayout.LayoutParams().apply {
                width = 0
                columnSpec = GridLayout.spec(GridLayout.UNDEFINED, 1f)
            })
        }
    }

    private fun onValue(value: Int) {
        if (game.enter(value)) {
            Timber.d("Cell %d set to %d", game.selectedCell, value)
            board.invalidate()
        } else {
            Timber.d("Cell %d cannot be changed", game.selectedCell)
        }
    }

    private fun startNewGame() {
        val started = System.currentTimeMillis()
        val puzzle = generator.generate(difficulty)
        Timber.i("Generated %s puzzle with %d givens in %d ms",
            difficulty, puzzle.puzzle.filledCount(), System.currentTimeMillis() - started)
        game = SudokuGame(puzzle.puzzle)
        board.game = game
        updateTitle()
    }

    private fun checkGame() {
        val message = when (val result = game.check()) {
            CheckResult.Solved -> getString(R.string.check_solved)
            is CheckResult.Errors -> resources.getQuantityString(
                R.plurals.check_errors, result.conflictingCells, result.conflictingCells)
            is CheckResult.Incomplete -> resources.getQuantityString(
                R.plurals.check_incomplete, result.emptyCells, result.emptyCells)
        }
        Timber.i("Check result: %s", game.check())
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }

    private fun updateTitle() {
        val name = getString(
            when (difficulty) {
                Difficulty.EASY -> R.string.difficulty_easy
                Difficulty.MEDIUM -> R.string.difficulty_medium
                Difficulty.HARD -> R.string.difficulty_hard
            }
        )
        title = getString(R.string.title_with_difficulty, getString(R.string.app_name), name)
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.main_menu, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        when (item.itemId) {
            R.id.difficulty_easy -> changeDifficulty(Difficulty.EASY)
            R.id.difficulty_medium -> changeDifficulty(Difficulty.MEDIUM)
            R.id.difficulty_hard -> changeDifficulty(Difficulty.HARD)
            R.id.language_en -> changeLanguage("en")
            R.id.language_uk -> changeLanguage("uk")
            R.id.language_de -> changeLanguage("de")
            else -> return super.onOptionsItemSelected(item)
        }
        return true
    }

    private fun changeDifficulty(newDifficulty: Difficulty) {
        Timber.i("Difficulty changed to %s", newDifficulty)
        difficulty = newDifficulty
        startNewGame()
    }

    private fun changeLanguage(tag: String) {
        Timber.i("Language changed to %s", tag)
        AppCompatDelegate.setApplicationLocales(LocaleListCompat.forLanguageTags(tag))
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putIntArray(KEY_PUZZLE, game.puzzle.toIntArray())
        outState.putIntArray(KEY_ENTRIES, game.grid.toIntArray())
        outState.putInt(KEY_SELECTED, game.selectedCell)
        outState.putString(KEY_DIFFICULTY, difficulty.name)
    }

    private fun restore(state: Bundle) {
        difficulty = Difficulty.valueOf(state.getString(KEY_DIFFICULTY, Difficulty.EASY.name))
        game = SudokuGame(
            SudokuGrid(requireNotNull(state.getIntArray(KEY_PUZZLE))),
            SudokuGrid(requireNotNull(state.getIntArray(KEY_ENTRIES))),
        )
        val selected = state.getInt(KEY_SELECTED, SudokuGame.NO_SELECTION)
        if (selected != SudokuGame.NO_SELECTION) {
            game.select(selected / SudokuGrid.SIZE, selected % SudokuGrid.SIZE)
        }
        board.game = game
        updateTitle()
        Timber.d("Game restored")
    }

    private companion object {
        const val KEY_PUZZLE = "puzzle"
        const val KEY_ENTRIES = "entries"
        const val KEY_SELECTED = "selected"
        const val KEY_DIFFICULTY = "difficulty"
    }
}
