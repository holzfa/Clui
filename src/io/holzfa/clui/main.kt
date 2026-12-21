package io.holzfa.clui

import io.holzfa.clui.terminal.Terminal
import io.holzfa.clui.parser.*
import io.holzfa.clui.parser.annotations.*
import io.holzfa.clui.terminal.Terminal.chime
import io.holzfa.clui.terminal.widgets.RenderTui

fun main(args: Array<String>) = with(Terminal) {
    Clui.parse(args)

    if (Clui.errors.none()) {
        if (Clui.help.isSet || !Clui.anySet()) {
            println(Clui.helpMessage)
        }

        RenderTui {
            Text("WoW")
        }
    }
}

@App("Clui", "clui", "0.4.1")
object Clui: Application() {
    @Metadata("Compiles the specified project into an executable or library.")
    val compile by Option.Values("--compile; -c")

    @Metadata("Shows this help message.")
    val help by Option.Values("--help; -h")
}