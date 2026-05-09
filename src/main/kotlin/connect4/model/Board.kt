package connect4.model

import kotlinx.serialization.Serializable

@Serializable
class Board (
    val board: List<List<CellState>>,
    val connectN: Int = 4
)
    {
        val rows = board.size

        val columns = board[0].size


        operator fun get(row: Int, column: Int): CellState {
            require(row in 0..<rows && column in 0..<columns)
            { IllegalArgumentException("Position ($row, $column) invalid for board size: ($rows, $columns)") }
            return board[row][column]
        }

        /**
         * Iterates over all slots on the board.
         *
         * @param action A function called for each slot with (row, column, slot) parameters
         */
        fun forEach(action: (row: Int, col: Int, slot: CellState) -> Unit) {
            board.forEachIndexed { row, rowCells ->
                rowCells.forEachIndexed { col, slot ->
                    action(row, col, slot)
                }
            }
        }

        /**
         * Returns a sequence of all board slots with their positions.
         *
         * @return A sequence of triples containing (row, column, slot)
         */
        fun asSequence(): Sequence<Triple<Int, Int, CellState>> = sequence {
            board.forEachIndexed { row, rowCells ->
                rowCells.forEachIndexed { col, slot ->
                    yield(Triple(row, col, slot))
                }
            }
        }

        fun isColumnFull(column: Int): Boolean = this[0, column] != CellState.EMPTY
}