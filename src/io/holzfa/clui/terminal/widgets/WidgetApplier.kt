package io.holzfa.clui.terminal.widgets

import io.holzfa.clui.terminal.widgets.nodes.Widget
import io.holzfa.clui.terminal.widgets.scopes.TuiScope

internal class WidgetApplier(val root: Widget) {
    private val stack = ArrayDeque<Widget>().apply { addLast(root) }
    val current: Widget get() = stack.last()

    fun <T : Widget> emit(
        factory: () -> T,
        content: (TuiScope.() -> Unit)? = null,
    ): T = emit(factory, ::TuiScope, content)

    fun <T : Widget, S : TuiScope> emit(
        factory: () -> T,
        scopeFactory: (WidgetApplier) -> S,
        content: (S.() -> Unit)? = null,
    ): T {
        val node = factory()
        current.children.add(node)
        if (content != null) {
            stack.addLast(node)
            try {
                val scope = scopeFactory(this)
                scope.content()
            } finally {
                stack.removeLast()
            }
        }
        return node
    }
}