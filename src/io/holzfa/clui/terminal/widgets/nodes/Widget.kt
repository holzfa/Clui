package io.holzfa.clui.terminal.widgets.nodes

import io.holzfa.clui.terminal.widgets.FrameBuffer
import io.holzfa.clui.terminal.widgets.Rect
import io.holzfa.clui.terminal.widgets.Size

internal sealed interface Widget {
    val children: MutableList<Widget>
    var bounds: Rect

    fun measure(): Size {
        if (children.isEmpty()) return Size.Zero
        var maxW = 0
        var maxH = 0
        for (child in children) {
            (val width, val height) = child.measure()
            if (width > maxW) maxW = width
            if (height > maxH) maxH = height
        }
        return Size(maxW, maxH)
    }

    fun layout(rect: Rect) {
        bounds = rect
        children.forEach { it.layout(rect) }
    }

    fun render(frame: FrameBuffer) {
        children.forEach { it.render(frame) }
    }
}