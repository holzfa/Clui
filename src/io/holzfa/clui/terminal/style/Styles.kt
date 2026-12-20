@file:Suppress("NOTHING_TO_INLINE")

package io.holzfa.clui.terminal.style

import io.holzfa.clui.terminal.AnsiStyle
import io.holzfa.clui.terminal.Terminal

enum class Styles: AnsiStyle {
    Bold { override val start = "1"; override val end = "22" },
    Dim { override val start = "2"; override val end = "22" },
    Italic { override val start = "3"; override val end = "23" },
    Underline { override val start = "4"; override val end = "24" },
    Blink { override val start = "5"; override val end = "25" },
    Inverse { override val start = "7"; override val end = "27" },
    Hidden { override val start = "8"; override val end = "28" },
    Strike { override val start = "9"; override val end = "29" };
}