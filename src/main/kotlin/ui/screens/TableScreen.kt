package ui.screens

import androidx.compose.runtime.*
import connect4.model.GameConfig
import connect4.model.GameState
import connect4.model.Player
import connect4.service.GameService
import org.jetbrains.compose.web.dom.*
import ui.components.Board
import ui.components.WinModal

@Composable
fun TableScreen(
    config: GameConfig,
    initialState: GameState,
    onUpdate: (GameState) -> Unit,
    onBack: () -> Unit,
    onReset: (GameState) -> Unit
) {
    val gameService = remember { GameService() }

    var gameState by remember { mutableStateOf(initialState) }
    var showWinModal by remember { mutableStateOf(false) }

    fun dropDisc(colIndex: Int) {
        gameService.applyMove(gameState, colIndex)?.let { newState ->
            gameState = newState
            onUpdate(newState)

            if (newState.isOver) {
                showWinModal = true
            }
        }
    }

    Div({ classes("game") }) {

        Div({ classes("game_topbar") }) {
            Button({
                classes("back_btn")
                onClick { onBack() }
            }) {
                Text("← Back")
            }
        }

        Div({ classes("game_status") }) {
            Div({
                classes(
                    "disc-indicator",
                    if (gameState.nextToPlay == Player.RED)
                        "disc-indicator--red"
                    else
                        "disc-indicator--yellow"
                )
            })

            Div({ classes("game_status-text") }) {
                val activeName =
                    if (gameState.nextToPlay == Player.RED)
                        config.player1Name
                    else
                        config.player2Name
                if (gameState.isOver)
                    Text("Game is over!")
                else
                    Text("$activeName's Turn")
            }
        }

        Board(
            board = gameState.board,
            cols = gameState.board.columns,
            rows = gameState.board.rows
        ) { col ->
            dropDisc(col)
        }

        Div({ classes("game_footer") }) {
            Button({
                classes("btn", "btn--secondary")
                onClick {
                    val reset = gameService.resetGame(gameState)
                    gameState = reset
                    onReset(reset)
                }
            }) {
                Text("Restart Game")
            }
        }
    }

    if (showWinModal) {
        WinModal(
            winner = gameState.winner,
            isDraw = gameState.isDraw,
            player1Name = config.player1Name,
            player2Name = config.player2Name,
            onPlayAgain = {
                val reset = gameService.resetGame(gameState)
                gameState = reset
                onUpdate(reset)
                showWinModal = false
            },
            onBackToConfig = {
                showWinModal = false
                onBack()
            }
        )
    }
}