package io.holzfa.clui

import io.holzfa.clui.terminal.Terminal
import io.holzfa.clui.parser.*
import io.holzfa.clui.parser.annotations.*
import io.holzfa.clui.terminal.Terminal.chime

fun main(args: Array<String>) {
    Clui.parse(args)

    if (Clui.errors.none()) {
        Terminal.chime()

        Clui.compile.ifSet { println(it) }
    }
}

@App("Clui", "0.4.1")
object Clui: Application() {
    @Metadata("Runs the specified project.")
    val run by Option.Value("--run; -r")

    @Metadata("Compiles the specified project into an executable or library.")
    val compile by Option.Values("--compile; -c; build")
}