package ui.components

import androidx.compose.runtime.*
import connect4.model.Player
import kotlinx.browser.window
import org.jetbrains.compose.web.dom.*
import ui.constants.BIG_CENTER_CONFETTI
import ui.constants.LEFT_CONFETTI
import ui.constants.RIGHT_CONFETTI

external fun confetti(options: dynamic)

@Composable
fun WinModal(
    winner: Player?,
    isDraw: Boolean,
    player1Name: String,
    player2Name: String,
    onPlayAgain: () -> Unit,
    onBackToConfig: () -> Unit
) {
    LaunchedEffect(Unit) {
        // BIG CENTER EXPLOSION
        confetti(
            js(BIG_CENTER_CONFETTI)
        )

        // SIDE CANNONS
        repeat(5) { i ->
            window.setTimeout({
                // LEFT
                confetti(
                    js(LEFT_CONFETTI)
                )
                // RIGHT
                confetti(
                    js(RIGHT_CONFETTI)
                )

            }, i * 180)
        }
    }
    Div({
        classes("modal-overlay")
        style {
            property("position", "fixed")
            property("inset", "0")
            property("background", "rgba(10, 14, 39, 0.85)")
            property("display", "flex")
            property("align-items", "center")
            property("justify-content", "center")
            property("z-index", "1500")
            property("backdrop-filter", "blur(4px)")
        }
    }) {
        Div({
            classes("modal-card")
            style {
                property("background", "var(--card-bg)")
                property("border-radius", "var(--radius-lg)")
                property("border", "2px solid var(--accent)")
                property("box-shadow", "var(--shadow)")
                property("padding", "40px 32px")
                property("max-width", "500px")
                property("text-align", "center")
                property("display", "flex")
                property("flex-direction", "column")
                property("gap", "24px")
                property("position", "relative")
                property("z-index", "1600")
            }
        })
         {
            H2({
                style {
                    property("font-size", "3rem")
                    property("font-weight", "900")
                    property("color", "var(--accent)")
                    property("text-transform", "uppercase")
                    property("letter-spacing", "3px")
                    property("text-shadow", "0 0 20px rgba(0, 217, 255, 0.8)")
                    property("margin", "0")
                }
            }) {
                Text(if (isDraw) "DRAW!" else "WINNER!")
            }

            if (!isDraw && winner != null) {
                Div({
                    style {
                        property("display", "flex")
                        property("align-items", "center")
                        property("justify-content", "center")
                        property("gap", "16px")
                    }
                }) {
                    Div({
                        classes("disc-indicator")
                        classes(if (winner == Player.RED) "disc-indicator--red" else "disc-indicator--yellow")
                        style {
                            property("width", "48px")
                            property("height", "48px")
                        }
                    })

                    Span({
                        style {
                            property("font-size", "2rem")
                            property("font-weight", "700")
                            property("color", "var(--text)")
                        }
                    }) {
                        val winnerName = if (winner == Player.RED) player1Name else player2Name
                        Text(winnerName)
                    }
                }
            }

            Div({
                style {
                    property("display", "flex")
                    property("gap", "12px")
                    property("margin-top", "16px")
                }
            }) {
                Button({
                    classes("btn", "btn--primary")
                    style {
                        property("flex", "1")
                    }
                    onClick { onPlayAgain() }
                }) {
                    Text("PLAY AGAIN")
                }

                Button({
                    classes("btn", "btn--secondary")
                    style {
                        property("flex", "1")
                    }
                    onClick { onBackToConfig() }
                }) {
                    Text("NEW GAME")
                }
            }
        }
    }
}