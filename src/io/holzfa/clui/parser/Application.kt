package io.holzfa.clui.parser

abstract class Application {
    internal val options = mutableMapOf<Name, OptionProperty<*>>()

    fun parse(args: Array<String>) {
        
    }
}