package io.holzfa.clui

import io.holzfa.clui.parser.Application
import io.holzfa.clui.parser.annotations.App
import io.holzfa.clui.terminal.Terminal
import io.holzfa.clui.terminal.style.colors.*
import io.holzfa.clui.terminal.style.*

fun main(args: Array<String>) = with(Terminal()) {
    Clui.parse(args)
}

@App("Clui", "0.4.1")
object Clui: Application() {

}