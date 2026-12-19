package io.holzfa.clui.parser

data class Name(val long: String, val short: Char) {
    constructor(name: String): this(name, '\u0000')


    override fun hashCode(): Int {
        var result = short.hashCode()
        result = 31 * result + long.hashCode()
        return result
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (javaClass != other?.javaClass) return false

        other as Name

        if (short != other.short) return false
        if (long != other.long) return false

        return true
    }
}