package com.kovalevskyi.sudoku.ui

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Typeface
import android.util.AttributeSet
import android.view.MotionEvent
import android.view.View
import com.kovalevskyi.sudoku.game.SudokuGame
import com.kovalevskyi.sudoku.game.SudokuGrid

/**
 * Draws the Sudoku board and reports taps on cells.
 */
class SudokuBoardView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
) : View(context, attrs) {

    var game: SudokuGame? = null
        set(value) {
            field = value
            invalidate()
        }

    var onCellSelected: ((row: Int, col: Int) -> Unit)? = null

    private var cellSize = 0f

    private val thinLine = Paint().apply { color = Color.GRAY; strokeWidth = 2f }
    private val thickLine = Paint().apply { color = Color.BLACK; strokeWidth = 6f }
    private val selectedFill = Paint().apply { color = Color.rgb(187, 222, 251) }
    private val conflictFill = Paint().apply { color = Color.rgb(255, 205, 210) }
    private val givenText = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.BLACK
        typeface = Typeface.DEFAULT_BOLD
        textAlign = Paint.Align.CENTER
    }
    private val enteredText = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.rgb(21, 101, 192)
        textAlign = Paint.Align.CENTER
    }

    override fun onMeasure(widthMeasureSpec: Int, heightMeasureSpec: Int) {
        val size = minOf(MeasureSpec.getSize(widthMeasureSpec), MeasureSpec.getSize(heightMeasureSpec))
        setMeasuredDimension(size, size)
    }

    override fun onSizeChanged(w: Int, h: Int, oldw: Int, oldh: Int) {
        cellSize = w / SudokuGrid.SIZE.toFloat()
        givenText.textSize = cellSize * TEXT_SCALE
        enteredText.textSize = cellSize * TEXT_SCALE
    }

    override fun onDraw(canvas: Canvas) {
        val current = game ?: return
        val conflicts = current.conflicts()
        for (row in 0 until SudokuGrid.SIZE) {
            for (col in 0 until SudokuGrid.SIZE) {
                val index = row * SudokuGrid.SIZE + col
                val left = col * cellSize
                val top = row * cellSize
                when (index) {
                    current.selectedCell -> canvas.drawRect(left, top, left + cellSize, top + cellSize, selectedFill)
                    in conflicts -> canvas.drawRect(left, top, left + cellSize, top + cellSize, conflictFill)
                }
                val value = current.valueAt(row, col)
                if (value != SudokuGrid.EMPTY) {
                    val paint = if (current.isGiven(row, col)) givenText else enteredText
                    val baseline = top + cellSize / 2 - (paint.descent() + paint.ascent()) / 2
                    canvas.drawText(value.toString(), left + cellSize / 2, baseline, paint)
                }
            }
        }
        for (i in 0..SudokuGrid.SIZE) {
            val paint = if (i % SudokuGrid.BOX == 0) thickLine else thinLine
            val position = i * cellSize
            canvas.drawLine(position, 0f, position, width.toFloat(), paint)
            canvas.drawLine(0f, position, width.toFloat(), position, paint)
        }
    }

    override fun onTouchEvent(event: MotionEvent): Boolean {
        if (event.action == MotionEvent.ACTION_DOWN && cellSize > 0) {
            val row = (event.y / cellSize).toInt().coerceIn(0, SudokuGrid.SIZE - 1)
            val col = (event.x / cellSize).toInt().coerceIn(0, SudokuGrid.SIZE - 1)
            onCellSelected?.invoke(row, col)
            performClick()
            return true
        }
        return super.onTouchEvent(event)
    }

    override fun performClick(): Boolean = super.performClick()

    private companion object {
        const val TEXT_SCALE = 0.6f
    }
}
