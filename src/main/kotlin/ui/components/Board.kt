package ui.components

import androidx.compose.runtime.Composable
import connect4.model.Board
import connect4.model.CellState.*
import org.jetbrains.compose.web.dom.Div

@Composable
fun Board(board: Board, cols: Int, rows: Int, onDrop: (Int) -> Unit) {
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
                    if (board.board[0][col] != EMPTY) {
                        classes("board_column--invalid")
                    } else {
                        onClick { onDrop(col) }
                    }
                }) {
                    for (row in 0 until rows) {
                        val cell = board.board[row][col]
                        Div({
                            classes("board_cell")
                            when (cell) {
                                RED -> classes("board_cell--red")
                                YELLOW -> classes("board_cell--yellow")
                                EMPTY -> {}
                            }
                        })
                    }
                }
            }
        }
    }

}