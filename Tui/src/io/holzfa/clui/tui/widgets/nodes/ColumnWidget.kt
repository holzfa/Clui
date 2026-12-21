package io.holzfa.clui.tui.widgets.nodes

import io.holzfa.clui.tui.widgets.Rect
import io.holzfa.clui.tui.widgets.Size

internal class ColumnWidget(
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
            width = childSizes.maxOf { it.width },
            height = childSizes.sumOf { it.height } + totalGap,
        )
    }

    override fun layout(rect: Rect) {
        bounds = rect
        var cursorY = rect.y
        val maxY = rect.y + rect.height

        children.forEachIndexed { index, child ->
            val desiredH =
                childSizes.getOrElse(index) { Size.Zero }.height
            val h = minOf(desiredH, maxOf(0, maxY - cursorY))
            child.layout(
                Rect(
                    rect.x,
                    cursorY,
                    rect.width,
                    h
                )
            )
            cursorY += h + gap
        }
    }
}