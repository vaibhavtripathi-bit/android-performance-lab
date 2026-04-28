package com.vaibhav.performance.lab.rendering

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.metrics.performance.JankStats

class RenderingLabActivity : ComponentActivity() {
    private var jankStats: JankStats? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val mode = intent.getStringExtra(EXTRA_MODE)
            ?.let(RenderingMode::valueOf)
            ?: RenderingMode.Bad

        jankStats = JankStats.createAndTrack(window) { frameData ->
            if (frameData.isJank) {
                Log.d(
                    "RenderingLab",
                    "Jank frame durationNs=${frameData.frameDurationUiNanos} states=${frameData.states}",
                )
            }
        }

        setContent {
            RenderingLabScreen(mode = mode)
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

    companion object {
        const val EXTRA_MODE = "rendering_mode"
    }
}

enum class RenderingMode {
    Bad,
    Optimized,
}
