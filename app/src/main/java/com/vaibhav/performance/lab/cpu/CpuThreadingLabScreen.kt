package com.vaibhav.performance.lab.cpu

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
fun CpuThreadingLabScreen(
    onHotLoop: () -> Unit,
    onThreadExplosion: () -> Unit,
    onLockContention: () -> Unit,
    onCoroutineMisuse: () -> Unit,
    onOptimizedCoroutineWork: () -> Unit,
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
                Text("CPU And Threading Lab", style = MaterialTheme.typography.headlineSmall)
                Text(
                    "Create hot CPU work, excess threads, lock contention, and coroutine dispatcher misuse.",
                    style = MaterialTheme.typography.bodyMedium,
                )
                Text(result, style = MaterialTheme.typography.bodyLarge)
                CpuButton("Run CPU hot loop") { runAndRefresh(onHotLoop) }
                CpuButton("Start too many threads") { runAndRefresh(onThreadExplosion) }
                CpuButton("Run lock contention") { runAndRefresh(onLockContention) }
                CpuButton("Coroutine misuse on Default") { runAndRefresh(onCoroutineMisuse) }
                CpuButton("Optimized coroutine work") { runAndRefresh(onOptimizedCoroutineWork) }
            }
        }
    }
}

@Composable
private fun CpuButton(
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
