package io.holzfa.clui.tui.widgets

data class Size(val width: Int, val height: Int) {
    companion object {
        val Zero = Size(0, 0)
    }
}