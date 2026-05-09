package ui.components

import androidx.compose.runtime.*
import connect4.model.Board
import connect4.model.CellState.*
import org.jetbrains.compose.web.dom.Div
import kotlinx.browser.window

@Composable
fun Board(
    board: Board,
    cols: Int,
    rows: Int,
    onDrop: (Int) -> Unit
) {
    var lastDroppedCell by remember { mutableStateOf<Pair<Int, Int>?>(null) }

    Div({ classes("game_board") }) {

        Div({
            classes("board")
            style {
                property("aspect-ratio", "$cols / $rows")
            }
        }) {

            for (col in 0 until cols) {

                Div({
                    classes("board_column")

                    onClick {

                        val landingRow = (rows - 1 downTo 0)
                            .firstOrNull { row ->
                                board.board[row][col] == EMPTY
                            }

                        if (landingRow != null) {

                            lastDroppedCell = Pair(landingRow, col)

                            onDrop(col)

                            window.setTimeout({
                                lastDroppedCell = null
                            }, 400)
                        }
                    }
                }) {

                    for (row in 0 until rows) {

                        val cell = board.board[row][col]
                        val isNewDrop = lastDroppedCell == Pair(row, col)

                        Div({
                            classes("board_cell")

                            when (cell) {

                                RED -> {
                                    classes("board_cell--red")

                                    if (isNewDrop) {
                                        classes("board_cell--falling")
                                    }
                                }

                                YELLOW -> {
                                    classes("board_cell--yellow")

                                    if (isNewDrop) {
                                        classes("board_cell--falling")
                                    }
                                }

                                EMPTY -> {}
                            }
                        })
                    }
                }
            }
        }
    }
}