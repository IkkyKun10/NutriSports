package org.riezki.nutrisports

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.riezki.nutrisports.navigation.SetupNavGraph

@Composable
@Preview
fun App() {
    MaterialTheme {
        SetupNavGraph()
    }
}