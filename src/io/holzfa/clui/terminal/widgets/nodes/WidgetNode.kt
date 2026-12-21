package io.holzfa.clui.terminal.widgets.nodes

sealed interface WidgetNode {
    val children: MutableList<WidgetNode>
}