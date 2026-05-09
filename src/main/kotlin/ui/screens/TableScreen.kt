package ui.screens

import androidx.compose.runtime.*
import connect4.model.Player
import connect4.service.GameService
import org.jetbrains.compose.web.dom.*
import ui.components.Board
import ui.components.WinModal


@Composable
fun TableScreen(config: GameConfig, onBack: () -> Unit) {
    val gameService = remember { GameService() }
    var gameState by remember {
        mutableStateOf(gameService.createInitialGameState(
            config.boardHeight, config.boardWidth, config.winCondition))
    }
    console.log("OVdje sam dobro odradio!")
    val rows = gameState.board.rows
    val cols = gameState.board.columns
    var showWinModal by remember { mutableStateOf(false) }

    fun dropDisc(colIndex: Int) {
        gameService.applyMove(gameState, colIndex)?.let { newState ->
            gameState = newState
            if (newState.isOver) {
                showWinModal = true
            }
        }
    }

    Div({ classes("game") }) {
        Div({ classes("game_topbar") }) {

            Button({
                classes("back_btn")

                onClick {
                    onBack()
                }
            }) {
                Text("← Back")
            }
        }
        Div({ classes("game_status") }) {
            Div({
                classes(
                    "disc-indicator",
                    if (gameState.nextToPlay == Player.RED) "disc-indicator--red" else "disc-indicator--yellow"
                )
            })

            Div({ classes("game_status-text") }) {
                val activeName = if (gameState.nextToPlay == Player.RED) config.player1Name else config.player2Name
                Text("$activeName's Turn")
            }
        }
        Board(gameState.board, cols, rows) { dropDisc(it) }

        Div({ classes("game_footer") }) {
            Button({
                classes("btn", "btn--secondary")
                onClick {
                    gameService.resetGame(gameState)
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
                gameState = gameService.resetGame(gameState)
                showWinModal = false
            },
            onBackToConfig = {
                showWinModal = false
                onBack()
            }
        )
    }
}