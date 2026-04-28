package com.vaibhav.performance.lab.monitoring

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun ProductionMonitoringLabScreen(
    reporter: PerformanceEventReporter,
    onRecordStartup: () -> Unit,
    onRecordMemoryWarning: () -> Unit,
    onRequestHeapProfile: () -> Unit,
) {
    var refresh by remember { mutableIntStateOf(0) }

    fun runAndRefresh(action: () -> Unit) {
        action()
        refresh++
    }

    val snapshot = reporter.snapshot(refresh)

    MaterialTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background,
        ) {
            Column(
                modifier = Modifier.padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Text("Production Monitoring Lab", style = MaterialTheme.typography.headlineSmall)
                Text(
                    "Aggregate performance events locally, then map them to Android vitals and profiling workflows.",
                    style = MaterialTheme.typography.bodyMedium,
                )
                Text(
                    "Frames=${snapshot.totalFrames}, jank=${snapshot.jankFrames}, maxFrameMs=${snapshot.maxFrameMs}",
                    style = MaterialTheme.typography.bodyLarge,
                )
                MonitoringButton("Record startup sample") { runAndRefresh(onRecordStartup) }
                MonitoringButton("Record memory warning") { runAndRefresh(onRecordMemoryWarning) }
                MonitoringButton("Request heap profile on API 35+") { runAndRefresh(onRequestHeapProfile) }
                LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(snapshot.events.takeLast(12).reversed()) { event ->
                        Text(event, style = MaterialTheme.typography.bodySmall)
                    }
                }
            }
        }
    }
}

@Composable
private fun MonitoringButton(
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
