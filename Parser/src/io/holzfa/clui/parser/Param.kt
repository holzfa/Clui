package io.holzfa.clui.parser

import io.holzfa.clui.parser.annotations.Metadata

data class Param<T: Any>(
    val value: T,
    val isSet: Boolean,
    val meta: Metadata? = null,
)