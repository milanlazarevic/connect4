package connect4.service

import connect4.model.CellState
import connect4.model.Player
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNotNull
import kotlin.test.assertNull
import kotlin.test.assertTrue

class BoardServiceTest {

    private val boardService = BoardService()

    @Test
    fun `createEmptyBoard creates correct dimensions`() {
        val board = boardService.createEmptyBoard(6, 7, 4)

        assertEquals(6, board.rows)
        assertEquals(7, board.columns)
        assertEquals(4, board.connectN)
    }

    @Test
    fun `createEmptyBoard fills all cells with EMPTY`() {
        val board = boardService.createEmptyBoard(3, 3, 4)

        for (r in 0 until board.rows) {
            for (c in 0 until board.columns) {
                assertEquals(CellState.EMPTY, board[r, c])
            }
        }
    }

    @Test
    fun `getDropRow returns bottom row on empty column`() {
        val board = boardService.createEmptyBoard(6, 7, 4)

        val row = boardService.getDropRow(board, 0)

        assertEquals(5, row)
    }

    @Test
    fun `dropDisc places disc in lowest available row`() {
        val board = boardService.createEmptyBoard(6, 7, 4)

        val newBoard = boardService.dropDisc(board, 0, Player.RED)

        assertNotNull(newBoard)
        assertEquals(CellState.RED, newBoard[5, 0])
    }

    @Test
    fun `dropDisc returns null if column is full`() {
        val board = boardService.createEmptyBoard(1, 1, 4)

        val first = boardService.dropDisc(board, 0, Player.RED)
        val second = boardService.dropDisc(first!!, 0, Player.YELLOW)

        assertNull(second)
    }

    @Test
    fun `isFull returns true when all columns are full`() {
        val board = boardService.createEmptyBoard(1, 2, 4)

        val b1 = boardService.dropDisc(board, 0, Player.RED)!!
        val b2 = boardService.dropDisc(b1, 1, Player.YELLOW)!!

        assertTrue(boardService.isFull(b2))
    }

    @Test
    fun `isFull returns false when at least one column is not full`() {
        val board = boardService.createEmptyBoard(2, 2, 4)

        boardService.dropDisc(board, 0, Player.RED)

        assertFalse(boardService.isFull(board))
    }
}