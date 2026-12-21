package io.holzfa.clui.terminal.widgets.nodes.extra

enum class FrameStyle(private val charset: Array<Char>) {
    None(Array(6) { ' ' }),
    Round(arrayOf('╭', '╮', '╰', '╯', '│', '─')),
    Cross(arrayOf('╆', '╅', '╄', '╃', '┃', '━')),
    ThickBoxy(arrayOf('┏', '┓', '┗', '┛', '┃', '━')),
    DoubleBoxy(arrayOf('╔', '╗', '╚', '╝', '═', '║')),
    Boxy(arrayOf('┌', '┐', '└', '┘', '│', '─'));

    val topLeft = charset[0]
    val topRight = charset[1]
    val bottomLeft = charset[2]
    val bottomRight = charset[3]

    val vertical = charset[4]
    val horizontal = charset[5]
}