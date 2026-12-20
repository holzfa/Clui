@file:Suppress("NOTHING_TO_INLINE")

package io.holzfa.clui.parser

import io.holzfa.clui.terminal.Terminal
import kotlin.text.startsWith

abstract class Application {
    val values: List<String>
        field = mutableListOf()

    val errors: List<String>
        field = mutableListOf()

    internal val options = mutableMapOf<String, OptionProperty<*>>()

    fun parse(args: Array<String>) {
        var idx = 0

        fun setOption(arg: String, option: OptionProperty<*>) {
            option.isSet = true

            if (option.isList) {
                var arg: String
                while (idx < args.size) {
                    arg = args[idx]

                    if (arg.startsWith('-') || options[arg] != null) {
                        break
                    } else {
                        option.set(arg)
                        idx++
                    }
                }
            } else if (option.takesArg) {
                if (idx < args.size) {
                    val inner = args[idx]

                    if (inner.startsWith('-') || options[arg] != null) {
                        errors.add(missing(arg))
                        return
                    } else {
                        option.set(inner)
                        idx++
                    }
                } else {
                    errors.add(missing(arg))
                    return
                }
            }
        }

        while (idx < args.size) {
            val arg = args[idx++]
            // The argument is a Flag
            if (arg.startsWith('-')) {
                val isLong = arg.startsWith("--")

                if (!isLong && arg.length != 2) {
                    errors.add(comboFlag(arg))
                    continue
                }

                val option = options[arg]
                if (option == null) {
                    errors.add(unknown(arg))
                    continue
                }

                setOption(arg, option)
            } else {
                // The argument is a command or value
                val option = options[arg]

                if (option != null) {
                    setOption(arg, option)
                } else {
                    values.add(arg)
                }
            }
        }

        if (errors.isNotEmpty()) with (Terminal) {
            for (error in errors) {
                println(red(error))
            }
        }
    }

    private inline fun unknown(option: String): String = "Unknown option: '$option'"
    private inline fun missing(option: String): String = "Missing arguments for: '$option'"
    private inline fun comboFlag(option: String): String = "You cannot use combined flags: '$option'"
}