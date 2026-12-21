package io.holzfa.clui

import io.holzfa.clui.parser.*
import io.holzfa.clui.parser.annotations.*
import io.holzfa.clui.terminal.Tui
import io.holzfa.clui.terminal.style.Style
import io.holzfa.clui.terminal.widgets.nodes.extra.FrameStyle

/*
fun main(args: Array<String>) = with(Clui.terminal) {
    Clui.parse(args)

    if (Clui.errors.none()) {
        if (Clui.help.isSet || !Clui.anySet()) {
            println(Clui.helpMessage)
        }
    }
}
*/

fun main() {
    val tui = Tui()

    tui.render {
        Frame("Big Dude") {
            Column {
                Frame {
                    Text("Test", Style.green)
                }
                Text("WoW", Style.italic)
            }
        }
    }
}

@App("Clui", "clui", "0.2.1")
object Clui: Application() {
    @Metadata("Compiles the specified project into an executable or library.")
    val compile by Option.Values("--compile; -c")

    @Metadata("Shows this help message.")
    val help by Option.Values("--help; -h")
}