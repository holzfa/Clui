package io.holzfa.clui.tui.widgets

import io.holzfa.clui.terminal.style.Style

data class Cell(val c: Char = ' ', val style: Style = Style.default)