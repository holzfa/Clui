@file:Suppress("FunctionName")

package io.holzfa.clui.tui.widgets.scopes

import io.holzfa.clui.terminal.style.Style
import io.holzfa.clui.tui.widgets.WidgetApplier
import io.holzfa.clui.tui.widgets.annotations.WidgetDsl
import io.holzfa.clui.tui.widgets.nodes.ColumnWidget
import io.holzfa.clui.tui.widgets.nodes.FrameWidget
import io.holzfa.clui.tui.widgets.nodes.RowWidget
import io.holzfa.clui.tui.widgets.nodes.TextWidget
import io.holzfa.clui.tui.widgets.nodes.extra.FrameStyle

@WidgetDsl
open class TuiScope internal constructor(private val widgetApplier: WidgetApplier) {
    open fun Column(gap: Int = 1, content: ColumnScope.() -> Unit) {
        widgetApplier.emit(
            factory = { ColumnWidget(gap) },
            scopeFactory = ::ColumnScope,
            content = content,
        )
    }

    open fun Row(gap: Int = 1, content: RowScope.() -> Unit) {
        widgetApplier.emit(
            factory = { RowWidget(gap) },
            scopeFactory = ::RowScope,
            content = content,
        )
    }

    open fun Frame(
        title: String = "",
        gap: Int = 1,
        frame: FrameStyle = FrameStyle.Round,
        content: TuiScope.() -> Unit
    ) {
        widgetApplier.emit({ FrameWidget(title, gap, frame) }, content)
    }

    open fun Text(value: String, style: Style = Style.default) {
        widgetApplier.emit({ TextWidget(value, style) })
    }
}