@file:Suppress("NOTHING_TO_INLINE")

package io.holzfa.clui.terminal.style.colors

import io.holzfa.clui.terminal.AnsiStyle
import io.holzfa.clui.terminal.Terminal
import io.holzfa.clui.terminal.style.Style

enum class Colors: AnsiStyle {
    Black { override val start = "30"; override val end = "39" },
    Red { override val start = "31"; override val end = "39" },
    Green { override val start = "32"; override val end = "39" },
    Yellow { override val start = "33"; override val end = "39" },
    Blue { override val start = "34"; override val end = "39" },
    Magenta { override val start = "35"; override val end = "39" },
    Cyan { override val start = "36"; override val end = "39" },
    White { override val start = "37"; override val end = "39" },
    Default { override val start = "39" },
    BlackBg { override val start = "40"; override val end = "49" },
    RedBg { override val start = "41"; override val end = "49" },
    GreenBg { override val start = "42"; override val end = "49" },
    YellowBg { override val start = "43"; override val end = "49" },
    BlueBg { override val start = "44"; override val end = "49" },
    MagentaBg { override val start = "45"; override val end = "49" },
    CyanBg { override val start = "46"; override val end = "49" },
    WhiteBg { override val start = "47"; override val end = "49" },
    DefaultBg { override val start = "49" };
}