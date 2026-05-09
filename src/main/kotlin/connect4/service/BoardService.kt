package connect4.service

import connect4.model.Board
import connect4.model.CellState
import connect4.model.Player
import connect4.utils.toCellState

class BoardService {
    fun createEmptyBoard(rows: Int, columns: Int, connectN: Int = 4): Board {
        val cells = List(rows) {
                MutableList(columns) { CellState.EMPTY }
            }
        return Board(cells, connectN)
    }

    /**
     * Drops a disc into the specified column.
     * @return a new Board with the disc placed, or null if the column is full.
     */
    fun dropDisc(board: Board, column: Int, player: Player): Board? {
        if (board.isColumnFull(column)) return null

        val targetRow = getDropRow(board, column)
        console.log("$targetRow, $column")

        val newBoard = board.board.mapIndexed { rowIndex, rowCells ->
            if (rowIndex == targetRow) {
                rowCells.mapIndexed { colIndex, cell ->
                    if (colIndex == column) player.toCellState() else cell
                }
            } else {
                rowCells
            }
        }

        return Board(newBoard, board.connectN)
    }

    /**
     * Returns the row where a disc would land if dropped in the given column.
     * @return null if the column is full.
     */
    fun getDropRow(board: Board, column: Int): Int? {
        if (column !in 0 until board.columns || board.isColumnFull(column)) {
            return null
        }

        for (row in board.rows - 1 downTo 0) {
            if (board[row, column] == CellState.EMPTY) {
                return row
            }
        }

        return null
    }

    fun isFull(board: Board): Boolean {
        return (0 until board.columns).all { col -> board.isColumnFull(col) }
    }
}