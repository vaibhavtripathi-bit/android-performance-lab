package com.vaibhav.performance

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Box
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.vaibhav.performance.lab.appsize.AppSizeLabActivity
import com.vaibhav.performance.lab.battery.BatteryBackgroundLabActivity
import com.vaibhav.performance.lab.cpu.CpuThreadingLabActivity
import com.vaibhav.performance.lab.data.DataLayerLabActivity
import com.vaibhav.performance.lab.memory.MemoryLabActivity
import com.vaibhav.performance.lab.network.NetworkLabActivity
import com.vaibhav.performance.lab.monitoring.ProductionMonitoringLabActivity
import com.vaibhav.performance.lab.rendering.RenderingLabActivity
import com.vaibhav.performance.lab.rendering.RenderingMode
import com.vaibhav.performance.lab.startup.BadStartupActivity
import com.vaibhav.performance.lab.startup.OptimizedStartupActivity

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PerformanceLabApp()
        }
    }
}

@Composable
fun PerformanceLabApp() {
    val context = LocalContext.current
    MaterialTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background,
        ) {
            Box(contentAlignment = Alignment.Center) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(24.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    Text(
                        text = "Android Performance Lab",
                        style = MaterialTheme.typography.headlineMedium,
                    )
                    Text(
                        text = "Pick a lab, reproduce the bad case, capture evidence, then compare with the optimized case.",
                        style = MaterialTheme.typography.bodyLarge,
                    )
                    LabButton("Startup: bad launch path") {
                        context.startActivity(Intent(context, BadStartupActivity::class.java))
                    }
                    LabButton("Startup: optimized launch path") {
                        context.startActivity(Intent(context, OptimizedStartupActivity::class.java))
                    }
                    LabButton("Rendering: janky Compose list") {
                        context.startActivity(
                            Intent(context, RenderingLabActivity::class.java)
                                .putExtra(RenderingLabActivity.EXTRA_MODE, RenderingMode.Bad.name),
                        )
                    }
                    LabButton("Rendering: optimized Compose list") {
                        context.startActivity(
                            Intent(context, RenderingLabActivity::class.java)
                                .putExtra(RenderingLabActivity.EXTRA_MODE, RenderingMode.Optimized.name),
                        )
                    }
                    LabButton("Memory: leaks, cache, pressure") {
                        context.startActivity(Intent(context, MemoryLabActivity::class.java))
                    }
                    LabButton("CPU/threading: hot paths and contention") {
                        context.startActivity(Intent(context, CpuThreadingLabActivity::class.java))
                    }
                    LabButton("Data layer: DB, disk, parsing") {
                        context.startActivity(Intent(context, DataLayerLabActivity::class.java))
                    }
                    LabButton("Network: duplication, cache, retry") {
                        context.startActivity(Intent(context, NetworkLabActivity::class.java))
                    }
                    LabButton("Battery/background: jobs and wakeups") {
                        context.startActivity(Intent(context, BatteryBackgroundLabActivity::class.java))
                    }
                    LabButton("App size: APK and dependency footprint") {
                        context.startActivity(Intent(context, AppSizeLabActivity::class.java))
                    }
                    LabButton("Production monitoring: vitals and profiling") {
                        context.startActivity(Intent(context, ProductionMonitoringLabActivity::class.java))
                    }
                }
            }
        }
    }
}

@Composable
private fun LabButton(
    text: String,
    onClick: () -> Unit,
) {
    Button(
        modifier = Modifier.fillMaxWidth(),
        onClick = onClick,
    ) {
        Text(text = text)
    }
}
