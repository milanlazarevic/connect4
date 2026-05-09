package store


/**
 * An abstraction for a storage mechanism allowing persistent state across multiple sessions.
 */
interface GameStore {
    /**
     * Save game state to a persistent store so that it can be restored later.
     *
     * @param game The game state to save
     */
    fun save(game: SavedGame)

    /**
     * Load the saved game state from the store.
     * Return null if nothing has been saved yet.
     *
     * @return Saved game state or null if nothing is saved
     */
    fun load(): SavedGame?

    /** Remove any saved state from the store, for a clean new start */
    fun clear()
}