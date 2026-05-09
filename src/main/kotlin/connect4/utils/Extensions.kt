package connect4.utils

import connect4.model.CellState
import connect4.model.Player

fun Player.toCellState(): CellState = when (this) {
    Player.RED -> CellState.RED
    Player.YELLOW -> CellState.YELLOW
}

fun CellState.toPlayer(): Player? = when (this) {
    CellState.RED -> Player.RED
    CellState.YELLOW -> Player.YELLOW
    CellState.EMPTY -> null
}

fun Player.opponent(): Player = when (this) {
    Player.RED -> Player.YELLOW
    Player.YELLOW -> Player.RED
}

fun Player.getName(player1Name: String, player2Name: String): String = when (this) {
    Player.RED -> player1Name
    Player.YELLOW -> player2Name
}