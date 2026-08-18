package org.riezki.nutrisports

import androidx.compose.ui.window.ComposeUIViewController

fun MainViewController() = ComposeUIViewController(
    configure = { initializeKoin() }
) { App() }