package io.holzfa.clui.tui.widgets.nodes

import io.holzfa.clui.tui.widgets.Rect
import io.holzfa.clui.tui.widgets.Size

internal class BoxWidget(
    private val padding: Int = 0,
) : Widget {
    override val children: MutableList<Widget> = mutableListOf()
    override var bounds: Rect = Rect.Zero
    private var contentSize: Size = Size.Zero

    override fun measure(): Size {
        val inner = super.measure()
        contentSize = inner
        return Size(
            inner.width + padding * 2,
            inner.height + padding * 2
        )
    }

    override fun layout(rect: Rect) {
        bounds = rect
        val innerRect = Rect(
            x = rect.x + padding,
            y = rect.y + padding,
            width = maxOf(0, rect.width - padding * 2),
            height = maxOf(0, rect.height - padding * 2),
        )
        children.forEach { it.layout(innerRect) }
    }
}