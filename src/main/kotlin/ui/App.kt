package ui

import androidx.compose.runtime.*
import org.jetbrains.compose.web.dom.*

@Composable
fun App() {
    var text by remember { mutableStateOf("Click the button") }

    Div {
        P (attrs = { classes("setup_section-title") }){
            Text(text)
        }

        Button(attrs = {
            onClick {
                text = "Hello World"
            }
        }) {
            Text("Click me")
        }
    }
}