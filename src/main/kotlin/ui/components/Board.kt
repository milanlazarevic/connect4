package ui.components

import androidx.compose.runtime.Composable
import org.jetbrains.compose.web.dom.Div
import ui.screens.CellState
import ui.screens.CellState.*

@Composable
fun Board(board: List<MutableList<CellState>>, cols: Int, rows: Int, onDrop: (Int) -> Unit) {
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
                    if (board[col][0] != EMPTY) {
                        classes("board_column--invalid")
                    } else {
                        onClick { onDrop(col) }
                    }
                }) {
                    for (row in 0 until rows) {
                        val cell = board[col][row]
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