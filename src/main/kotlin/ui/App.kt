package ui

import androidx.compose.runtime.*
import org.jetbrains.compose.web.dom.*
import ui.screens.ConfigurationScreen
import ui.screens.GameConfig
import ui.screens.TableScreen

@Composable
fun App() {
    var config: GameConfig? by remember { mutableStateOf(null) }

    if (config == null) {
        ConfigurationScreen { config = it }
    } else {
        TableScreen(config!!, onBack = {
            config = null
        })
    }
}