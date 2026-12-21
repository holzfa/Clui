package io.holzfa.clui.terminal.widgets

import io.holzfa.clui.terminal.widgets.nodes.BoxNode
import io.holzfa.clui.terminal.widgets.nodes.WidgetNode

class Applier(val root: BoxNode) {
    private val stack = ArrayDeque<WidgetNode>().apply { addLast(root) }
    val current: WidgetNode get() = stack.last()

    fun <T: WidgetNode> emit(factory: () -> T, content: (Applier.() -> Unit)? = null): T {
        val node = factory()
        current.children.add(node)

        if (content != null) {
            stack.addLast(node)

            try {
                content()
            } finally {
                stack.removeLast()
            }
        }

        return node
    }
}