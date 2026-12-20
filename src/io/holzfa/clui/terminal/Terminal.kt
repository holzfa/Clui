@file:Suppress("NOTHING_TO_INLINE")

package io.holzfa.clui.terminal

import io.holzfa.clui.terminal.style.Style

object Terminal {
    inline fun Terminal.reset(): Unit = print("\u001B[0m")
    inline fun Terminal.chime(): Unit = print("\u0007")

    inline fun Terminal.bold(text: String) = Style.bold.use(text)
    inline fun Terminal.dim(text: String) = Style.dim.use(text)
    inline fun Terminal.italic(text: String) = Style.italic.use(text)
    inline fun Terminal.underline(text: String) = Style.underline.use(text)
    inline fun Terminal.blink(text: String) = Style.blink.use(text)
    inline fun Terminal.inverse(text: String) = Style.inverse.use(text)
    inline fun Terminal.hidden(text: String) = Style.hidden.use(text)
    inline fun Terminal.strike(text: String) = Style.strike.use(text)

    inline fun Terminal.black(text: String) = Style.black.use(text)
    inline fun Terminal.red(text: String) = Style.red.use(text)
    inline fun Terminal.green(text: String) = Style.green.use(text)
    inline fun Terminal.yellow(text: String) = Style.yellow.use(text)
    inline fun Terminal.blue(text: String) = Style.blue.use(text)
    inline fun Terminal.magenta(text: String) = Style.magenta.use(text)
    inline fun Terminal.cyan(text: String) = Style.cyan.use(text)
    inline fun Terminal.white(text: String) = Style.white.use(text)
    inline fun Terminal.blackBg(text: String) = Style.blackBg.use(text)
    inline fun Terminal.redBg(text: String) = Style.redBg.use(text)
    inline fun Terminal.greenBg(text: String) = Style.greenBg.use(text)
    inline fun Terminal.yellowBg(text: String) = Style.yellowBg.use(text)
    inline fun Terminal.blueBg(text: String) = Style.blueBg.use(text)
    inline fun Terminal.magentaBg(text: String) = Style.magentaBg.use(text)
    inline fun Terminal.cyanBg(text: String) = Style.cyanBg.use(text)
    inline fun Terminal.whiteBg(text: String) = Style.whiteBg.use(text)
}