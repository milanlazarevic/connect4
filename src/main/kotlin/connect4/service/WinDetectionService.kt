package connect4.service

import connect4.model.Board
import connect4.model.CellState
import connect4.model.Player
import connect4.utils.toCellState
import connect4.utils.toPlayer

/**
 * Service for detecting winning conditions.
 */
class WinDetectionService {

    /**
     * Checks if there's a winner on the board.
     * @return the winning player or null if no winner.
     */
    fun checkWinner(board: Board): Player? {
        // Check all possible winning lines
        board.asSequence().forEach { (row, col, cell) ->
            if (cell != CellState.EMPTY) {
                val player = cell.toPlayer()!!

                // Check horizontal
                if (checkLine(board, row, col, 0, 1, player)) return player

                // Check vertical
                if (checkLine(board, row, col, 1, 0, player)) return player

                // Check diagonal (down-right)
                if (checkLine(board, row, col, 1, 1, player)) return player

                // Check diagonal (down-left)
                if (checkLine(board, row, col, 1, -1, player)) return player
            }
        }

        return null
    }

    /**
     * Checks if there's a winning line starting from (row, col) in the given direction.
     */
    private fun checkLine(
        board: Board,
        startRow: Int,
        startCol: Int,
        deltaRow: Int,
        deltaCol: Int,
        player: Player
    ): Boolean {
        val targetState = player.toCellState()
        var count = 0

        var row = startRow
        var col = startCol

        // Count consecutive discs in the given direction
        while (row in 0 until board.rows && col in 0 until board.columns) {
            if (board[row, col] == targetState) {
                count++
                if (count >= board.connectN) return true
            } else {
                break
            }
            row += deltaRow
            col += deltaCol
        }

        return false
    }
}