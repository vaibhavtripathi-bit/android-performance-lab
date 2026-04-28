package com.vaibhav.performance.lab.data

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun DataLayerLabScreen(
    onSeed: () -> Unit,
    onBadQuery: () -> Unit,
    onOptimizedQuery: () -> Unit,
    onParseLargePayload: () -> Unit,
    resultProvider: () -> String,
) {
    var result by remember { mutableStateOf(resultProvider()) }

    fun runAndRefresh(action: () -> Unit) {
        action()
        result = resultProvider()
    }

    MaterialTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background,
        ) {
            Column(
                modifier = Modifier.padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Text("Data Layer Lab", style = MaterialTheme.typography.headlineSmall)
                Text(
                    "Compare main-thread DB/disk work with indexed, bounded, background data access.",
                    style = MaterialTheme.typography.bodyMedium,
                )
                Text(result, style = MaterialTheme.typography.bodyLarge)
                DataButton("Seed local database") { runAndRefresh(onSeed) }
                DataButton("Bad query on main thread") { runAndRefresh(onBadQuery) }
                DataButton("Optimized indexed query") { runAndRefresh(onOptimizedQuery) }
                DataButton("Parse large payload off main") { runAndRefresh(onParseLargePayload) }
            }
        }
    }
}

@Composable
private fun DataButton(
    text: String,
    onClick: () -> Unit,
) {
    Button(
        modifier = Modifier.fillMaxWidth(),
        onClick = onClick,
    ) {
        Text(text)
    }
}
