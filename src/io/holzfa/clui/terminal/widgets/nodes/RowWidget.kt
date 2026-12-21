package io.holzfa.clui.terminal.widgets.nodes

import io.holzfa.clui.terminal.widgets.Rect
import io.holzfa.clui.terminal.widgets.Size

internal class RowWidget(
    private val gap: Int,
) : Widget {
    override val children: MutableList<Widget> = mutableListOf()
    override var bounds: Rect = Rect.Zero
    private var childSizes: List<Size> = emptyList()

    override fun measure(): Size {
        if (children.isEmpty()) return Size.Zero
        childSizes = children.map { it.measure() }
        val totalGap = gap * (children.size - 1)
        return Size(
            width = childSizes.sumOf { it.width } + totalGap,
            height = childSizes.maxOf { it.height },
        )
    }

    override fun layout(rect: Rect) {
        bounds = rect
        var cursorX = rect.x
        val maxX = rect.x + rect.width

        children.forEachIndexed { index, child ->
            val desiredW = childSizes.getOrElse(index) { Size.Zero }.width
            val w = minOf(desiredW, maxOf(0, maxX - cursorX))
            child.layout(Rect(cursorX, rect.y, w, rect.height))
            cursorX += w + gap
        }
    }
}