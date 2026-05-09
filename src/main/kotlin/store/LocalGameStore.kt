package store


import kotlinx.browser.localStorage
import kotlinx.serialization.json.Json

/**
 * A [GameStore] implementation using browser's LocalStorage.
 */
class LocalGameStore : GameStore {
    private val key = "connect_four_state"

    override fun save(game: SavedGame) {
        localStorage.setItem(key, Json.encodeToString(SavedGame.serializer(), game))
    }

    override fun load(): SavedGame? = try {
        localStorage.getItem(key)?.let { Json.decodeFromString(SavedGame.serializer(), it) }
    } catch (_: Exception) {
        null
    }

    override fun clear() {
        localStorage.removeItem(key)
    }
}