package io.holzfa.clui.terminal.widgets

data class Rect(val x: Int, val y: Int, val width: Int, val height: Int){
    companion object {
        val Zero = Rect(0, 0, 0, 0)
    }
}