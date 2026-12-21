package io.holzfa.clui.parser

import io.holzfa.clui.parser.annotations.Metadata
import kotlin.properties.ReadOnlyProperty
import kotlin.reflect.KProperty
import kotlin.reflect.full.findAnnotation

sealed class Option<T: Any> {
    protected abstract val default: T
    protected abstract val names: String
    protected abstract val isList: Boolean
    protected abstract val convert: (T, String) -> T


    operator fun provideDelegate(thisRef: Application, property: KProperty<*>): ReadOnlyProperty<Application, Param<T>> {
        val names = names.replace(" ", "").split(";")
        val optionProperty = OptionProperty(
            default,
            convert,
            default != Unit,
            isList,
            meta = property.findAnnotation<Metadata>()
        )

        for (name in names) {
            thisRef.options[name] = optionProperty
        }

        return optionProperty
    }

    /**
     *  @param names A semicolon separated list of allowed names(Spaces are completely removed). Example: "--clui; -t; clui"
     */
    data class Marker(
        override val names: String,
        val isFlag: Boolean = true
    ): Option<Unit>() {
        override val default: Unit = Unit
        override val isList = false
        override val convert = { _: Unit, _: String -> }
    }

    /**
     *  @param names A semicolon separated list of allowed names(Spaces are completely removed). Example: "--clui; -t; clui"
     */
    data class Value(
        override val names: String,
        val isFlag: Boolean = true,
        override val default: String = ""
    ): Option<String>() {
        override val isList = false
        override val convert = { _: String, value: String -> value }
    }

    /**
     *  @param names A semicolon separated list of allowed names(Spaces are completely removed). Example: "--clui; -t; clui"
     */
    data class Values(
        override val names: String,
        val isFlag: Boolean = true,
        override val default: List<String> = listOf()
    ): Option<List<String>>() {
        override val isList = true
        override val convert = { prop: List<String>, value: String -> prop + value }
    }
}