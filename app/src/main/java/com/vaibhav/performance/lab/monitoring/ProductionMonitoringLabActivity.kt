package com.vaibhav.performance.lab.monitoring

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.metrics.performance.JankStats

class ProductionMonitoringLabActivity : ComponentActivity() {
    private val reporter = PerformanceEventReporter()
    private var jankStats: JankStats? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        jankStats = JankStats.createAndTrack(window) { frameData ->
            reporter.recordFrame(frameData.isJank, frameData.frameDurationUiNanos)
        }
        setContent {
            ProductionMonitoringLabScreen(
                reporter = reporter,
                onRecordStartup = { reporter.recordStartup(420, 680) },
                onRecordMemoryWarning = { reporter.recordMemoryWarning("cache_trimmed") },
                onRequestHeapProfile = { reporter.requestHeapProfile(this) },
            )
        }
    }

    override fun onResume() {
        super.onResume()
        jankStats?.isTrackingEnabled = true
    }

    override fun onPause() {
        jankStats?.isTrackingEnabled = false
        super.onPause()
    }
}
