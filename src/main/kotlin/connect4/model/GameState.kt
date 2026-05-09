package connect4.model

import kotlinx.serialization.Serializable

@Serializable
data class GameState(
    val board: Board,
    val nextToPlay: Player?,
    val isOver: Boolean,
    val isDraw: Boolean,
    val winner: Player?,
) {
    /**
     * Checks if a move (disc drop) at the given column would be valid.
     *
     * A move is valid if the game is not over and the column is not full.
     *
     * @param column The column to check
     * @return true if dropping a disc at this column would be a legal move
     */
    fun isValidMove(column: Int): Boolean {
        if (isOver) return false
        if (column < 0 || column >= board.columns) return false
        if (board.isColumnFull(column)) return false
        return true
    }

    /**
     * Returns all columns where dropping a disc is a valid move.
     *
     * @return A list of all non-full columns, or an empty list if the game is over
     */
    fun getAvailableMoves(): List<Int> {
        if (isOver) return emptyList()
        return (0..<board.columns).filter { !board.isColumnFull(it) }
    }

}