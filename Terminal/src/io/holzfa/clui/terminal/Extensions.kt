@file:Suppress("NOTHING_TO_INLINE")

package io.holzfa.clui.terminal

import io.holzfa.clui.terminal.style.Style

val Int.ub get() = this.toUByte()

fun <T: Any> T?.ifNotNull(value: () -> T): T? = if (this != null) value() else null
fun Boolean.use(text: String): String = if (this) text else ""

fun indent(text: String, amount: Int = 4) = " ".repeat(amount) + text

inline fun Terminal.style(vararg styles: AnsiStyle): (String) -> String {
    val style = Style(*styles)
    return style::use
}