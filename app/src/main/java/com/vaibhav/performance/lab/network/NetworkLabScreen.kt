package com.vaibhav.performance.lab.network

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
fun NetworkLabScreen(
    onDuplicateCalls: () -> Unit,
    onCachedCalls: () -> Unit,
    onRetryStorm: () -> Unit,
    onLargePayloadParse: () -> Unit,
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
                Text("Network Lab", style = MaterialTheme.typography.headlineSmall)
                Text(
                    "Simulate duplicate calls, cache hits, retry storms, and payload parsing cost.",
                    style = MaterialTheme.typography.bodyMedium,
                )
                Text(result, style = MaterialTheme.typography.bodyLarge)
                NetworkButton("Run duplicate calls") { runAndRefresh(onDuplicateCalls) }
                NetworkButton("Run cached calls") { runAndRefresh(onCachedCalls) }
                NetworkButton("Run retry storm") { runAndRefresh(onRetryStorm) }
                NetworkButton("Parse large payload") { runAndRefresh(onLargePayloadParse) }
            }
        }
    }
}

@Composable
private fun NetworkButton(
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
