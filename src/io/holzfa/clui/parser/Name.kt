package io.holzfa.clui.parser

data class Name(val long: String, val short: Char) {
    constructor(name: String): this(name, '\u0000')
    constructor(name: Char): this("\u0000", name)

    override fun hashCode(): Int {
        var result = short.hashCode()
        result = 31 * result + long.hashCode()
        return result
    }

    /** Equals if both objects are Names and either the short or long names match */
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (javaClass != other?.javaClass) return false

        other as Name

        return long == other.long || short == other.short
    }
}