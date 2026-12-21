package io.holzfa.clui.parser.annotations

annotation class App(
    val name: String = "",
    val command: String = "",
    val version: String = "",
    val showHeader: Boolean = false,
    val showVersion: Boolean = false,
    val showUsage: Boolean = true,
)

fun App.commandOrName() = command.ifEmpty { name }