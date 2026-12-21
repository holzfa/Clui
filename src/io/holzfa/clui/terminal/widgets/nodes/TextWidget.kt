package io.holzfa.clui.terminal.widgets.nodes

import io.holzfa.clui.terminal.style.Style
import io.holzfa.clui.terminal.widgets.Cell
import io.holzfa.clui.terminal.widgets.FrameBuffer
import io.holzfa.clui.terminal.widgets.Rect
import io.holzfa.clui.terminal.widgets.Size

internal class TextWidget(
    var text: String,
    var style: Style,
) : Widget {
    override val children: MutableList<Widget> = mutableListOf()
    override var bounds: Rect = Rect.Zero

    override fun measure(): Size = Size(text.length, 1)

    override fun layout(rect: Rect) {
        bounds = rect
    }

    override fun render(frame: FrameBuffer) {
        val maxChars = minOf(text.length, bounds.width)
        if (bounds.height <= 0 || maxChars <= 0) return
        for (i in 0 ..< maxChars) {
            frame.set(bounds.x + i, bounds.y, Cell(text[i], style))
        }
    }
}