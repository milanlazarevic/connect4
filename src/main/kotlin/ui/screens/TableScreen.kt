package ui.screens

import androidx.compose.runtime.*
import org.jetbrains.compose.web.dom.*
import ui.components.Board

enum class CellState {
    EMPTY,
    RED,
    YELLOW
}

@Composable
fun TableScreen(config: GameConfig, onBack: () -> Unit) {

    val rows = config.boardHeight
    val cols = config.boardWidth

    var currentPlayer by remember { mutableStateOf(CellState.RED) }

    var board by remember {
        mutableStateOf(
            List(cols) {
                MutableList(rows) { CellState.EMPTY }
            }
        )
    }

    fun dropDisc(colIndex: Int) {
        val column = board[colIndex]

        // Top of the board is index 0, bottom is rows - 1
        for (row in rows - 1 downTo 0) {
            if (column[row] == CellState.EMPTY) {
                // Deep copy board to trigger recomposition
                val updatedBoard = board.map { it.toMutableList() }
                updatedBoard[colIndex][row] = currentPlayer

                board = updatedBoard
                currentPlayer = if (currentPlayer == CellState.RED) CellState.YELLOW else CellState.RED
                break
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
                    if (currentPlayer == CellState.RED) "disc-indicator--red" else "disc-indicator--yellow"
                )
            })

            Div({ classes("game_status-text") }) {
                val activeName = if (currentPlayer == CellState.RED) config.player1Name else config.player2Name
                Text("$activeName's Turn")
            }
        }
        Board(board, cols, rows) { dropDisc(it) }

        Div({ classes("game_footer") }) {
            Button({
                classes("btn", "btn--secondary")
                onClick {
                    board = List(cols) { MutableList(rows) { CellState.EMPTY } }
                    currentPlayer = CellState.RED
                }
            }) {
                Text("Restart Game")
            }
        }
    }
}