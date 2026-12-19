package io.holzfa.clui

import io.holzfa.clui.parser.Application
import io.holzfa.clui.parser.Name
import io.holzfa.clui.parser.Option
import io.holzfa.clui.parser.annotations.App
import io.holzfa.clui.parser.annotations.Metadata
import io.holzfa.clui.terminal.Terminal

fun main(args: Array<String>) = with(Terminal()) {
    Clui.parse(args)

    println(Clui.run.value)
}

@App("Clui", "0.4.1")
object Clui: Application() {
    @Metadata("Runs the specified program")
    val run by Option.ValueFlag(Name("run", 'r'))
}