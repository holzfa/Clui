@file:Suppress("NOTHING_TO_INLINE")

package io.holzfa.clui

import io.holzfa.clui.parser.Param
import io.holzfa.clui.terminal.AnsiStyle
import io.holzfa.clui.terminal.Terminal
import io.holzfa.clui.terminal.style.Style

val Int.ub get() = this.toUByte()

fun <T: Any> T?.ifNotNull(value: () -> T): T? = if (this != null) value() else null
fun Boolean.use(text: String): String = if (this) text else ""

fun indent(text: String, amount: Int = 4) = " ".repeat(amount) + text

fun <T: Any> Param<T>.ifSet(then: (T) -> Unit) {
    if (this.isSet) then(this.value)
}

fun <T: Any> Param<T>.ifNotSet(then: (T) -> Unit) {
    if (!this.isSet) then(this.value)
}

inline fun Terminal.style(vararg styles: AnsiStyle): (String) -> String {
    val style = Style(*styles)
    return style::use
}