package ui.components

import androidx.compose.runtime.Composable
import org.jetbrains.compose.web.attributes.InputType
import org.jetbrains.compose.web.dom.Div
import org.jetbrains.compose.web.dom.Input
import org.jetbrains.compose.web.dom.Text

@Composable
fun PlayerInput(name: String, playerColor: String, onChange: (String) -> Unit) {
    Div({ classes("player-input", playerColor) }) {
        Text("Player 1")
        Input(InputType.Text) {
            classes("player-input_field")
            value(name)
            onInput { event -> onChange(event.value) }
            attr("placeholder", "Enter name")
            attr("maxlength", "20")
        }
    }
}