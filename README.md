# Connect Four

A browser Connect Four game made with [Compose HTML](https://github.com/JetBrains/compose-multiplatform) (Kotlin/JS). Two players share a device, dropping pieces into a customizable grid until someone gets enough in a row or the board fills.

## Highlights

- **Customizable board** – pick rows, columns (4–20), and win length (3–10) before starting
- **Realistic stacking** – pieces fall to the lowest open slot in a column
- **Win / draw logic** – checks rows, columns, and diagonals
- **Auto‑save** – game state stored in `localStorage`, restored on page refresh
- **Responsive** – works on desktop and mobile

## Run

Needs JDK 11+.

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

- **`connect4/`** — game engine that calculates the winner

- **`storage/`** — `GameStore` interface with a `LocalStorageGameStore` implementation that serializes game state to JSON via `kotlinx.serialization`.

- **`ui/`** — Compose HTML components. Two screens: Configuration and Table screen for the table setup and gameplay.


## Further improvements

- Optimize **WinDetectionService**
- Work on better animations
- More precise testing
- Think about better responsibility tactics to improve UI/UX
