@file:Suppress("NOTHING_TO_INLINE")

package io.holzfa.clui.parser

import io.holzfa.clui.indent
import io.holzfa.clui.parser.annotations.App
import io.holzfa.clui.parser.annotations.commandOrName
import io.holzfa.clui.terminal.Terminal
import io.holzfa.clui.use
import kotlin.reflect.full.findAnnotation
import kotlin.text.startsWith

abstract class Application {
    val terminal = Terminal()

    val values: List<String>
        field = mutableListOf()

    val errors: List<String>
        field = mutableListOf()

    internal val options = mutableMapOf<String, OptionProperty<*>>()
    internal val groupedOptions get() = options.entries.groupBy { it.value }.map { it.value.map { name ->  name.key }.toSet() to it.key }.toMap()

    val meta = this::class.findAnnotation<App>() ?: App()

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

        if (errors.isNotEmpty()) with (terminal) {
            for (error in errors) {
                println(red(error))
            }
        }
    }

    fun anySet() = options.any { it.value.isSet }

    open val usageMessage: String = "Usage: ${meta.commandOrName()} [options]"

    val helpMessage: String get() {
        var result = (if (meta.showHeader) {
            if (meta.showVersion) "${meta.name} ${meta.version}"
            else meta.name
        } else "") + "\n"

        result += meta.showUsage.use("${usageMessage}\n")

        for ([names, option] in groupedOptions) {
            result += indent("${names.joinToString(separator = "/")}: ${option.meta?.helpMessage.orEmpty()}\n")
        }

        return result
    }


    private inline fun unknown(option: String): String = "Unknown option: '$option'"
    private inline fun missing(option: String): String = "Missing arguments for: '$option'"
    private inline fun comboFlag(option: String): String = "You cannot use combined flags: '$option'"
}