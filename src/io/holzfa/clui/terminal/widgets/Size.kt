package io.holzfa.clui.terminal.widgets

data class Size(val width: Int, val height: Int) {
    companion object {
        val Zero = Size(0, 0)
    }
}