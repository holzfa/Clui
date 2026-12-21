package io.holzfa.clui.terminal.style.colors.rgb

import io.holzfa.clui.terminal.AnsiStyle

data class BgRgb(val color: Rgb):
    AnsiStyle {
    override val start: String = "48;2;${color.r};${color.g};${color.b}"
    override val end: String = "49"
}