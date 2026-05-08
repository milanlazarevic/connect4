package ui.components

import androidx.compose.runtime.Composable
import org.jetbrains.compose.web.attributes.InputType
import org.jetbrains.compose.web.dom.Div
import org.jetbrains.compose.web.dom.Input
import org.jetbrains.compose.web.dom.Span
import org.jetbrains.compose.web.dom.Text

@Composable
fun Slider(
    label: String,
    value: Int,
    min: Int,
    max: Int,
    onChange: (Int) -> Unit
) {
    Div({ classes("slider-control") }) {
        Div({ classes("setup_section-title") }) {
            Text(label)
            Span({ classes("slider-control_value") }) {
                Text(" $value")
            }
        }
        Input(InputType.Range) { classes("slider-control_range")
            value(value.toString())
            attr("min", min.toString())
            attr("max", max.toString())
            attr("step", "1")
            onInput { event -> onChange(event.value?.toInt() ?: 7) }
        }
    }
}