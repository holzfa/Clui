package io.holzfa.clui.terminal.style.colors

import io.holzfa.clui.terminal.AnsiStyle

data class Rgb(val r: UByte, val g: UByte, val b: UByte) {
    val fg get() = ForegroundRgb(this)
    val bg get() = ForegroundRgb(this)
}

data class ForegroundRgb(val color: Rgb): AnsiStyle {
    override val start: String = "38;2;${color.r};${color.g};${color.b}"
    override val end: String = "39"
}

data class BackgroundRgb(val color: Rgb): AnsiStyle {
    override val start: String = "48;2;${color.r};${color.g};${color.b}"
    override val end: String = "49"
}