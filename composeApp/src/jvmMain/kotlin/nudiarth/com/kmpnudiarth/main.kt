package nudiarth.com.kmpnudiarth

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "Kmpnudiarth",
    ) {
        App()
    }
}