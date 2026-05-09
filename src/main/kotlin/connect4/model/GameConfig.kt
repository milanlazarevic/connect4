package connect4.model

import kotlinx.serialization.Serializable

@Serializable
data class GameConfig(
    val player1Name: String = "",
    val player2Name: String = "",
    val boardWidth: Int = 7,
    val boardHeight: Int = 6,
    val winCondition: Int = 4
)