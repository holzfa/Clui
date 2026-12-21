package io.holzfa.clui.terminal.widgets.nodes

class TextNode(val text: String): WidgetNode {
    override val children: MutableList<WidgetNode> get() = mutableListOf()
}