@file:Suppress("FunctionName")

package io.holzfa.clui.terminal.widgets

import io.holzfa.clui.terminal.widgets.nodes.BoxNode
import io.holzfa.clui.terminal.widgets.scopes.TerminalScope

fun RenderTui(content: TerminalScope.() -> Unit) {
    val root = BoxNode()
    val applier = Applier(root)
    TerminalScope(applier).content()

    
}