package connect4.service

import connect4.model.Player
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertNull

class GameServiceTest {

    private val gameService = GameService()

    @Test
    fun `createInitialGameState creates empty board and red starts`() {
        val state = gameService.createInitialGameState(6, 7, 4)

        assertEquals(Player.RED, state.nextToPlay)
        assertEquals(false, state.isOver)
        assertEquals(false, state.isDraw)
        assertNull(state.winner)
        assertEquals(6, state.board.rows)
        assertEquals(7, state.board.columns)
    }

    @Test
    fun `applyMove returns null for invalid column`() {
        val state = gameService.createInitialGameState(6, 7, 4)

        val result = gameService.applyMove(state, -1)

        assertNull(result)
    }

    @Test
    fun `applyMove switches player after valid move`() {
        val state = gameService.createInitialGameState(6, 7, 4)

        val newState = gameService.applyMove(state, 0)

        assertNotNull(newState)
        assertEquals(Player.YELLOW, newState.nextToPlay)
    }

    @Test
    fun `resetGame resets to initial state`() {
        val state = gameService.createInitialGameState(6, 7, 4)
        val afterMove = gameService.applyMove(state, 0)!!

        val reset = gameService.resetGame(afterMove)

        assertEquals(6, reset.board.rows)
        assertEquals(7, reset.board.columns)
        assertEquals(Player.RED, reset.nextToPlay)
        assertEquals(false, reset.isOver)
    }
}