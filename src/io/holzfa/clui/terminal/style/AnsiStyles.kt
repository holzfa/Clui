@file:Suppress("NOTHING_TO_INLINE")

package io.holzfa.clui.terminal.style

import io.holzfa.clui.terminal.Terminal

inline fun Terminal.reset() = "\u001B[0m"
inline fun Terminal.bold(text: String) = Style.bold.use(text)
inline fun Terminal.dim(text: String) = Style.dim.use(text)
inline fun Terminal.italic(text: String) = Style.italic.use(text)
inline fun Terminal.underline(text: String) = Style.underline.use(text)
inline fun Terminal.blink(text: String) = Style.blink.use(text)
inline fun Terminal.inverse(text: String) = Style.inverse.use(text)
inline fun Terminal.hidden(text: String) = Style.hidden.use(text)
inline fun Terminal.strike(text: String) = Style.strike.use(text)