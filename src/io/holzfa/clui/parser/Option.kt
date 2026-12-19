package io.holzfa.clui.parser

import io.holzfa.clui.parser.annotations.Metadata
import kotlin.properties.ReadOnlyProperty
import kotlin.reflect.KProperty

sealed class Option<T: Any> {
    val value: T? = null
    abstract val default: T
    abstract val name: Name

    operator fun provideDelegate(thisRef: Application, property: KProperty<*>): ReadOnlyProperty<Application, Param<T>> {
        val annotations = property.annotations.filterIsInstance<Metadata>()

        val optionProperty = OptionProperty(
            value,
            default,
            name,
            meta = annotations.singleOrNull()
        )
        thisRef.options[name] = optionProperty

        return optionProperty
    }

    data class Flag(
        override val name: Name,
        override val default: Boolean = false
    ): Option<Boolean>()

    data class ValueFlag(
        override val name: Name,
        override val default: String = ""
    ): Option<String>()

    data class Command(
        val cmd: String,
        override val default: Boolean = false
    ): Option<Boolean>() {
        override val name: Name = Name(cmd)
    }

    data class ValueCommand(
        val cmd: String,
        override val default: String = ""
    ): Option<String>() {
        override val name: Name = Name(cmd)
    }
}