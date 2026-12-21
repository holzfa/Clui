package io.holzfa.clui.parser

import io.holzfa.clui.parser.annotations.App
import kotlin.text.ifEmpty

fun <T: Any> Param<T>.ifSet(then: (T) -> Unit) {
    if (this.isSet) then(this.value)
}

fun <T: Any> Param<T>.ifNotSet(then: (T) -> Unit) {
    if (!this.isSet) then(this.value)
}

fun App.commandOrName() = command.ifEmpty { name }