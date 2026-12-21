package io.holzfa.clui.tui.widgets

data class FrameBuffer(val size: Size) {
    private val cells: Array<Cell> =
        Array(size.width * size.height) { Cell() }

    fun set(x: Int, y: Int, cell: Cell) {
        if (x !in 0..<size.width || y !in 0..<size.height) return
        cells[y * size.width + x] = cell
    }

    fun get(x: Int, y: Int): Cell {
        return if (x in 0..<size.width && y in 0..<size.height) {
            cells[y * size.width + x]
        } else Cell()
    }
}