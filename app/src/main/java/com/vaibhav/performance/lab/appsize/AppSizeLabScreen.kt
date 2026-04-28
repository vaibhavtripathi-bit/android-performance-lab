package com.vaibhav.performance.lab.appsize

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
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
fun AppSizeLabScreen(reportProvider: () -> AppSizeReport) {
    var report by remember { mutableStateOf(reportProvider()) }

    MaterialTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background,
        ) {
            Column(
                modifier = Modifier.padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Text("App Size Lab", style = MaterialTheme.typography.headlineSmall)
                Text(
                    "Use this screen as a runtime reminder; real size work happens with APK Analyzer, R8 reports, and dependency review.",
                    style = MaterialTheme.typography.bodyMedium,
                )
                Text("APK path: ${report.apkPath}", style = MaterialTheme.typography.bodyMedium)
                Text("APK file size: ${report.apkSizeKb} KB", style = MaterialTheme.typography.bodyLarge)
                Text("Native library dir: ${report.nativeLibraryDir}", style = MaterialTheme.typography.bodyMedium)
                Text("Refresh by reopening this screen after installing another build.", style = MaterialTheme.typography.bodySmall)
            }
        }
    }
}
