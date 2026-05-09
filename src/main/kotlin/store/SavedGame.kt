package store


import connect4.model.GameConfig
import connect4.model.GameState
import kotlinx.serialization.Serializable

@Serializable
data class SavedGame(
    val config: GameConfig,
    val gameState: GameState,
)