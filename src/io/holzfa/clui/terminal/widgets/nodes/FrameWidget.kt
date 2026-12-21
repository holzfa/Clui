package io.holzfa.clui.terminal.widgets.nodes

import io.holzfa.clui.terminal.widgets.Cell
import io.holzfa.clui.terminal.widgets.FrameBuffer
import io.holzfa.clui.terminal.widgets.Rect
import io.holzfa.clui.terminal.widgets.Size
import io.holzfa.clui.terminal.widgets.nodes.extra.FrameStyle

internal class FrameWidget(
    private val title: String,
    padding: Int,
    private val style: FrameStyle,
): Widget {


    override val children: MutableList<Widget> = mutableListOf()
    override var bounds: Rect = Rect.Zero
    private var contentSize: Size = Size.Zero

    private val realPadding = if (style != FrameStyle.None) {
        padding + 1
    } else padding

    override fun measure(): Size {
        val inner = super.measure()
        contentSize = inner
        return Size(inner.width + realPadding * 2, inner.height + realPadding * 2)
    }

    override fun layout(rect: Rect) {
        bounds = rect
        val innerRect = Rect(
            x = rect.x + realPadding,
            y = rect.y + realPadding,
            width = maxOf(0, rect.width - realPadding * 2),
            height = maxOf(0, rect.height - realPadding * 2),
        )
        children.forEach { it.layout(innerRect) }
    }

    override fun render(frame: FrameBuffer) {
        val vert = Cell(style.vertical)
        val hor = Cell(style.horizontal)

        // Draw the corners
        frame.set(bounds.x, bounds.y, Cell(style.topLeft))
        frame.set(bounds.x + bounds.width - 1, bounds.y, Cell(style.topRight))
        frame.set(bounds.x, bounds.y + bounds.height - 1, Cell(style.bottomLeft))
        frame.set(bounds.x + bounds.width - 1, bounds.y + bounds.height - 1, Cell(style.bottomRight))

        // Draw the horizontal bars
        val titleStart = bounds.x + (bounds.width / 2) - (title.length / 2)
        val titleRange = titleStart - 1 ..< titleStart + title.length + 1
        for (x in 1 ..< bounds.width - 1) {
            val cell = if (title.isNotEmpty() && x in titleRange) {
                val d = x - titleStart
                val c = if (d == -1 || d == title.length) ' '
                else title[d]

                Cell(c)
            } else hor

            frame.set(bounds.x + x, bounds.y, cell)
            frame.set(bounds.x + x, bounds.y + bounds.height - 1, hor)
        }

        // Draw the vertical bars
        for (y in 1 ..< bounds.height - 1) {
            frame.set(bounds.x, bounds.y + y, vert)
            frame.set(bounds.x + bounds.width - 1, bounds.y + y, vert)
        }

        super.render(frame)
    }
}