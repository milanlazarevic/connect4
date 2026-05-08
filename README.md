# Connect Four

A web-based Connect Four game built with [Compose HTML](https://github.com/JetBrains/compose-multiplatform) (Kotlin/JS). Two players take turns on the same device, dropping discs into a configurable grid until one connects enough in a row or the board fills up.

## Features

- **Configurable board** — set rows, columns (4–20), and the win condition (Connect 3–10) before each game
- **Standard gravity** — discs stack from the bottom of each column
- **Win & draw detection** — horizontal, vertical, and diagonal
- **Disc fall animation** — CSS transition as each piece drops into place
- **Session persistence** — game state is saved to `localStorage` and restored automatically on page refresh
- **Responsive layout** — playable on both desktop and mobile browsers

## Running

Requires JDK 11+.

**Development (hot reload):**
```
./gradlew jsBrowserDevelopmentRun
```

**Production build** (output in `build/dist`):
```
./gradlew jsBrowserProductionWebpack
```

**Tests:**
```
./gradlew jsTest
```

## Architecture

The project is split into three layers:

- **`connect4/`** — pure game engine with no UI dependencies. `Game` holds board state and enforces rules. `GameDriver` orchestrates turns using coroutines and emits `GameEvent`s to a listener. Configuration lives in `GameConfig`. A small DSL (`connect4Game { ... }`) wires everything together.

- **`storage/`** — `GameStore` interface with a `LocalStorageGameStore` implementation that serializes game state to JSON via `kotlinx.serialization`.

- **`ui/`** — Compose HTML components. `GameViewModel` bridges the engine and UI, running the game loop in a coroutine scope and exposing `GameUiState` as reactive state. Screens: `SetupScreen` (configure and name players) and `GameScreen` (board + status).
