package io.holzfa.clui.tui

import io.holzfa.clui.terminal.Terminal
import io.holzfa.clui.terminal.style.Style
import io.holzfa.clui.tui.widgets.Cell
import io.holzfa.clui.tui.widgets.FrameBuffer
import io.holzfa.clui.tui.widgets.Rect
import io.holzfa.clui.tui.widgets.Size
import io.holzfa.clui.tui.widgets.scopes.TuiScope
import java.io.InputStream
import java.io.PrintStream

class Tui(
    var size: Size = Size(
        80,
        60
    ),
    input: InputStream = System.`in`,
    output: PrintStream = System.out
) {
    private val terminal: Terminal =
        Terminal(input, output)

    private var lastFrame: FrameBuffer? = null

    fun render(content: TuiScope.() -> Unit) {
        val root = _root_ide_package_.io.holzfa.clui.tui.widgets.nodes.BoxWidget()
        val widgetApplier = _root_ide_package_.io.holzfa.clui.tui.widgets.WidgetApplier(root)
        TuiScope(widgetApplier).content()

        root.measure()
        root.layout(
            Rect(
                0,
                0,
                size.width,
                size.height
            )
        )

        val next = FrameBuffer(size)
        root.render(next)

        flushDiff(next)
        lastFrame = next
    }

    fun resize(newSize: Size) {
        size = newSize
        lastFrame = null // Invalidate the last frame
    }


    private fun flushDiff(nextFrame: FrameBuffer) {
        val prevFrame = lastFrame
        if (prevFrame == null) {
            // Frame was invalidated, so we draw the whole frame
            terminal.clear()
        }

        for (y in 0 until size.height) {
            var runStartX = -1
            var runStyle: Style? = null
            val runCells = ArrayList<Cell>()

            fun flushRun() {
                if (runCells.isEmpty()) return
                renderCells(runCells, runStartX, y)
                runCells.clear()
                runStyle = null
                runStartX = -1
            }

            for (x in 0 until size.width) {
                val nextCell = nextFrame.get(x, y)
                val isDirty = prevFrame == null ||
                        prevFrame.size != nextFrame.size ||
                        prevFrame.get(x, y) != nextCell

                if (!isDirty) {
                    flushRun()
                    continue
                }

                // Break the run if style changes or x jumped (defensive for non-contiguous runs)
                if (runCells.isNotEmpty() && runStyle != nextCell.style) {
                    flushRun()
                }

                if (runCells.isEmpty()) {
                    runStartX = x
                    runStyle = nextCell.style
                }
                runCells.add(nextCell)
            }

            flushRun()
        }
    }

    private fun renderCell(cell: Cell, x: Int, y: Int) {
        terminal.move(x, y)
        val style = cell.style
        terminal.print(style.start)
        terminal.print(cell.c)
        terminal.print(style.end)
    }

    private fun renderCells(cells: List<Cell>, x: Int, y: Int) {
        if (cells.isEmpty()) return
        val style = cells.first().style

        terminal.move(x, y)
        terminal.print(style.start)
        for (cell in cells) {
            terminal.print(cell.c)
        }
        terminal.print(style.end)
    }
}