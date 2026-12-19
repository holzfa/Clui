@file:Suppress("NOTHING_TO_INLINE")

package io.holzfa.clui.terminal.style.colors

import io.holzfa.clui.terminal.Terminal
import io.holzfa.clui.terminal.style.Style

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