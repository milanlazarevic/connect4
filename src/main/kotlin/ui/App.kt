package ui

import androidx.compose.runtime.*
import connect4.model.GameConfig
import connect4.service.GameService
import store.LocalGameStore
import store.SavedGame
import ui.screens.ConfigurationScreen
import ui.screens.TableScreen

@Composable
fun App() {
    val store = remember { LocalGameStore() }
    val gameService = remember { GameService() }

    var savedGame by remember { mutableStateOf<SavedGame?>(null) }
    var initialized by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        savedGame = store.load()
        initialized = true
    }

    if (!initialized) return

    if (savedGame == null) {

        ConfigurationScreen { config ->
            startNewGame(config, gameService, store) { newGame ->
                savedGame = newGame
            }
        }

    } else {

        TableScreen(
            config = savedGame!!.config,
            initialState = savedGame!!.gameState,
            onUpdate = { store.save(savedGame!!.copy(gameState = it)) },
            onBack = {
                store.clear()
                savedGame = null
            },
            onReset = { store.save(savedGame!!.copy(gameState = it)) }
        )
    }
}

private fun startNewGame(
    config: GameConfig,
    gameService: GameService,
    store: LocalGameStore,
    onCreated: (SavedGame) -> Unit
) {
    val initialState = gameService.createInitialGameState(
        config.boardHeight,
        config.boardWidth,
        config.winCondition
    )

    val newGame = SavedGame(
        config = config,
        gameState = initialState
    )

    store.save(newGame)
    onCreated(newGame)
}