package com.vaibhav.performance.lab.memory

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
fun MemoryLabScreen(
    onLeakActivity: () -> Unit,
    onClearLeaks: () -> Unit,
    onGrowUnboundedCache: () -> Unit,
    onTrimCache: () -> Unit,
    onAllocationChurn: () -> Unit,
    onBitmapPressure: () -> Unit,
    statsProvider: () -> MemoryStats,
) {
    var stats by remember { mutableStateOf(statsProvider()) }

    fun runAndRefresh(action: () -> Unit) {
        action()
        stats = statsProvider()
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
                Text("Memory Lab", style = MaterialTheme.typography.headlineSmall)
                Text(
                    "Create leaks and pressure, then inspect with LeakCanary, Memory Profiler, and heap dumps.",
                    style = MaterialTheme.typography.bodyMedium,
                )
                Text(
                    "Leaks=${stats.leakedActivities}, cache=${stats.cacheEntries}, bitmaps=${stats.bitmaps}, heap=${stats.usedHeapMb} MB",
                    style = MaterialTheme.typography.bodyLarge,
                )
                MemoryButton("Leak this Activity instance") { runAndRefresh(onLeakActivity) }
                MemoryButton("Clear leaked Activity references") { runAndRefresh(onClearLeaks) }
                MemoryButton("Grow unbounded ByteArray cache") { runAndRefresh(onGrowUnboundedCache) }
                MemoryButton("Trim cache to bounded size") { runAndRefresh(onTrimCache) }
                MemoryButton("Run allocation churn") { runAndRefresh(onAllocationChurn) }
                MemoryButton("Allocate bitmap pressure") { runAndRefresh(onBitmapPressure) }
            }
        }
    }
}

@Composable
private fun MemoryButton(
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
