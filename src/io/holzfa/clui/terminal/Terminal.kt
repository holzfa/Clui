@file:Suppress("NOTHING_TO_INLINE")

package io.holzfa.clui.terminal

import io.holzfa.clui.terminal.style.Style
import java.io.InputStream
import java.io.PrintStream

class Terminal(
    val input: InputStream = System.`in`,
    val output: PrintStream = System.out,
) {
    inline fun print(text: String) = output.print(text)
    inline fun print(c: Char) = output.print(c)
    inline fun println(text: String) = output.println(text)

    inline fun clear() = print("\u001B[2J\u001B[3J\u001B[1;1H")
    inline fun clearLine() = print("\u001B[2K")

    inline fun resetStyle(): Unit = print("\u001B[0m")
    inline fun chime(): Unit = print("\u0007")

    inline fun bold(text: String) = Style.bold.use(text)
    inline fun dim(text: String) = Style.dim.use(text)
    inline fun italic(text: String) = Style.italic.use(text)
    inline fun underline(text: String) = Style.underline.use(text)
    inline fun blink(text: String) = Style.blink.use(text)
    inline fun inverse(text: String) = Style.inverse.use(text)
    inline fun hidden(text: String) = Style.hidden.use(text)
    inline fun strike(text: String) = Style.strike.use(text)

    inline fun black(text: String) = Style.black.use(text)
    inline fun red(text: String) = Style.red.use(text)
    inline fun green(text: String) = Style.green.use(text)
    inline fun yellow(text: String) = Style.yellow.use(text)
    inline fun blue(text: String) = Style.blue.use(text)
    inline fun magenta(text: String) = Style.magenta.use(text)
    inline fun cyan(text: String) = Style.cyan.use(text)
    inline fun white(text: String) = Style.white.use(text)
    inline fun blackBg(text: String) = Style.blackBg.use(text)
    inline fun redBg(text: String) = Style.redBg.use(text)
    inline fun greenBg(text: String) = Style.greenBg.use(text)
    inline fun yellowBg(text: String) = Style.yellowBg.use(text)
    inline fun blueBg(text: String) = Style.blueBg.use(text)
    inline fun magentaBg(text: String) = Style.magentaBg.use(text)
    inline fun cyanBg(text: String) = Style.cyanBg.use(text)
    inline fun whiteBg(text: String) = Style.whiteBg.use(text)

    /** 0-Based coordinates */
    inline fun move(column: Int, line: Int) = print("\u001B[${line + 1};${column + 1}H") // Could also use 'f' instead of 'H'
    inline fun home() = print("\u001B[H")
}