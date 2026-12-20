package io.holzfa.clui.terminal.style.colors.rgb

data class Rgb(val r: UByte, val g: UByte, val b: UByte) {
    val fg get() = FgRgb(this)
    val bg get() = FgRgb(this)
}