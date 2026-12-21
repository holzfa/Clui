package io.holzfa.clui.terminal.style.colors.rgb

import io.holzfa.clui.terminal.AnsiStyle

data class FgRgb(val color: Rgb):
    AnsiStyle {
    override val start: String = "38;2;${color.r};${color.g};${color.b}"
    override val end: String = "39"
}