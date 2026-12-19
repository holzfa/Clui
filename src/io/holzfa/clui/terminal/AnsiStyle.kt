package io.holzfa.clui.terminal

interface AnsiStyle {
    val start: String

    val end: String get() = ""
}