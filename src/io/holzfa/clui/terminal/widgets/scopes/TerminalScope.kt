@file:Suppress("FunctionName")

package io.holzfa.clui.terminal.widgets.scopes

import io.holzfa.clui.terminal.widgets.Applier
import io.holzfa.clui.terminal.widgets.annotations.WidgetDsl
import io.holzfa.clui.terminal.widgets.nodes.BoxNode
import io.holzfa.clui.terminal.widgets.nodes.TextNode

@WidgetDsl
class TerminalScope(private val applier: Applier) {
    fun Box(content: TerminalScope.() -> Unit) {
        applier.emit(::BoxNode) { TerminalScope(this).content() }
    }

    fun Text(text: String) {
        applier.emit(::BoxNode) { TextNode(text) }
    }
}