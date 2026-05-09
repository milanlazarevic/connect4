package connect4.service

import connect4.model.GameState
import connect4.model.Player
import connect4.utils.opponent

class GameService (
    private val boardService: BoardService = BoardService(),
    private val winDetectionService: WinDetectionService = WinDetectionService()
) {
    fun createInitialGameState(rows: Int, columns: Int, connectN: Int): GameState {
        val board = boardService.createEmptyBoard(rows, columns, connectN)
        return GameState(
            board = board,
            nextToPlay = Player.RED,
            isOver = false,
            isDraw = false,
            winner = null
        )
    }

    /**
     * Applies a move (drops a disc) to the current game state.
     * @return a new GameState after the move, or null if the move is invalid.
     */
    fun applyMove(gameState: GameState, column: Int): GameState? {
        if (!gameState.isValidMove(column)) return null
        val nextToPlay = gameState.nextToPlay ?: return null

        val newBoard = boardService.dropDisc(gameState.board, column, nextToPlay) ?: return null

        val winner = winDetectionService.checkWinner(newBoard)

        val isDraw = winner == null && boardService.isFull(newBoard)

        val isOver = winner != null || isDraw

        val nextPlayer = if (isOver) null else nextToPlay.opponent()
        return GameState(
            board = newBoard,
            nextToPlay = nextPlayer,
            isOver = isOver,
            isDraw = isDraw,
            winner = winner
        )
    }

    fun resetGame(currentState: GameState): GameState {
        return createInitialGameState(
            rows = currentState.board.rows,
            columns = currentState.board.columns,
            connectN = currentState.board.connectN
        )
    }
}