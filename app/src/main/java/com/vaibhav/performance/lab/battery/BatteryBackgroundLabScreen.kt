package com.vaibhav.performance.lab.battery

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
fun BatteryBackgroundLabScreen(
    onDuplicateWork: () -> Unit,
    onUniqueConstrainedWork: () -> Unit,
    onStartPolling: () -> Unit,
    onStopPolling: () -> Unit,
    onWakeLock: () -> Unit,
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
                Text("Battery And Background Lab", style = MaterialTheme.typography.headlineSmall)
                Text(
                    "Compare duplicate background work with unique constrained work, polling, and wake locks.",
                    style = MaterialTheme.typography.bodyMedium,
                )
                Text(result, style = MaterialTheme.typography.bodyLarge)
                BatteryButton("Enqueue duplicate WorkManager jobs") { runAndRefresh(onDuplicateWork) }
                BatteryButton("Enqueue unique constrained work") { runAndRefresh(onUniqueConstrainedWork) }
                BatteryButton("Start short polling loop") { runAndRefresh(onStartPolling) }
                BatteryButton("Stop polling loop") { runAndRefresh(onStopPolling) }
                BatteryButton("Hold short wake lock") { runAndRefresh(onWakeLock) }
            }
        }
    }
}

@Composable
private fun BatteryButton(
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
