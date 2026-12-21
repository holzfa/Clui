package io.holzfa.clui.tui.widgets

data class Rect(val x: Int, val y: Int, val width: Int, val height: Int) {
    companion object {
        val Zero = Rect(0, 0, 0, 0)
    }
}