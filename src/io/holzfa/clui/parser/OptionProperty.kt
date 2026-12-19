package io.holzfa.clui.parser

import io.holzfa.clui.parser.annotations.Metadata
import kotlin.properties.ReadOnlyProperty
import kotlin.reflect.KProperty

data class OptionProperty<T: Any>(
    var value: T?,
    val defaultValue: T,
    val name: Name,
    val meta: Metadata? = null,
): ReadOnlyProperty<Application, Param<T>> {
    var isSet: Boolean = false

    override fun getValue(thisRef: Application, property: KProperty<*>): Param<T> = Param(value ?: defaultValue, isSet, name, meta)
}
