package io.holzfa.clui.terminal.style

import io.holzfa.clui.terminal.style.colors.Colors
import io.holzfa.clui.terminal.AnsiStyle

class Style(vararg val styles: AnsiStyle) {
    val start: String = "\u001B[${styles.mapNotNull { val c = it.start; c.ifBlank { null } }.joinToString(";")}m"
    val end: String = "\u001B[${styles.mapNotNull { val c = it.end; c.ifBlank { null } }.joinToString(";")}m"

    fun use(text: String) = "$start$text$end"

    override fun toString(): String = "\u001B[${
        styles.mapNotNull { 
            val c = it.start; c.ifBlank { null } 
        }.joinToString(";")
    }m"

    companion object {
        val black get() = Style(Colors.Black)
        val red get() = Style(Colors.Red)
        val green get() = Style(Colors.Green)
        val yellow get() = Style(Colors.Yellow)
        val blue get() = Style(Colors.Blue)
        val magenta get() = Style(Colors.Magenta)
        val cyan get() = Style(Colors.Cyan)
        val white get() = Style(Colors.White)
        val default get() = Style(Colors.Default, Colors.DefaultBg)

        val blackBg get() = Style(Colors.BlackBg)
        val redBg get() = Style(Colors.RedBg)
        val greenBg get() = Style(Colors.GreenBg)
        val yellowBg get() = Style(Colors.YellowBg)
        val blueBg get() = Style(Colors.BlueBg)
        val magentaBg get() = Style(Colors.MagentaBg)
        val cyanBg get() = Style(Colors.CyanBg)
        val whiteBg get() = Style(Colors.WhiteBg)


        val bold = Style(Styles.Bold)
        val dim = Style(Styles.Dim)
        val italic = Style(Styles.Italic)
        val underline = Style(Styles.Underline)
        val blink = Style(Styles.Blink)
        val inverse = Style(Styles.Inverse)
        val hidden = Style(Styles.Hidden)
        val strike = Style(Styles.Strike)
    }
}