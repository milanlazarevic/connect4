package ui.screens

import androidx.compose.runtime.*
import org.jetbrains.compose.web.dom.Button
import org.jetbrains.compose.web.dom.Div
import org.jetbrains.compose.web.dom.H1
import org.jetbrains.compose.web.dom.Text
import ui.components.PlayerInput
import ui.components.Slider

data class GameConfig(
    val player1Name: String = "",
    val player2Name: String = "",
    val boardWidth: Int = 7,
    val boardHeight: Int = 6,
    val winCondition: Int = 4
)

@Composable
fun ConfigurationScreen(
    onStartGame: (GameConfig) -> Unit = {}
) {
    var player1Name by remember { mutableStateOf("a") }
    var player2Name by remember { mutableStateOf("b") }
    var boardWidth by remember { mutableStateOf(7) }
    var boardHeight by remember { mutableStateOf(6) }
    var winCondition by remember { mutableStateOf(4) }

    val maxConnect = minOf(10, minOf(boardHeight, boardWidth))
    val effectiveConnectN = winCondition.coerceIn(3, maxConnect)

    val isValid = player1Name.isNotBlank() &&
            player2Name.isNotBlank() &&
            winCondition <= minOf(boardWidth, boardHeight)

    Div({ classes("setup") }) {
        Div({ classes("setup_card") }) {
            H1({ classes("setup_title") }) {
                Text("CONNECT $winCondition")
            }

            Div({ classes("setup_section") }) {
                Div({ classes("setup_section-title") }) {
                    Text("PLAYERS")
                }

                Div({ classes("setup_players") }) {
                    PlayerInput(player1Name, "player-input--red") { player1Name = it }

                    PlayerInput(player2Name, "player-input--yellow") { player2Name = it }
                }
            }

            Div({ classes("setup_section") }) {
                Div({ classes("setup_section-title") }) {
                    Text("BOARD SIZE")
                }
                Slider("Width", boardWidth, 4, 25) { boardWidth = it }
                Slider("Height", boardHeight, 4, 25) { boardHeight = it }
                Slider("Connect to win", effectiveConnectN, 3, maxConnect) { winCondition = it }
            }




            Div({ classes("setup_preview") }) {
                Text("Board: $boardWidth x $boardHeight | Win: Connect $winCondition")
            }

            Div({ classes("setup_actions") }) {
                Button({ classes("btn", "btn--primary")
                    if (!isValid) {
                        attr("disabled", "true")
                    }
                    onClick {
                        if (isValid) {
                            onStartGame(
                                GameConfig(
                                    player1Name = player1Name.trim(),
                                    player2Name = player2Name.trim(),
                                    boardWidth = boardWidth,
                                    boardHeight = boardHeight,
                                    winCondition = winCondition
                                )
                            )
                        }
                    }
                }) {
                    Text("START GAME")
                }
            }
        }
    }
}