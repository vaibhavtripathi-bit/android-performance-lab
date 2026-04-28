package com.vaibhav.performance.lab.monitoring

import android.content.Context
import android.os.Build
import android.util.Log

class PerformanceEventReporter {
    private val events = mutableListOf<String>()
    private var totalFrames = 0
    private var jankFrames = 0
    private var maxFrameMs = 0L

    fun recordFrame(
        isJank: Boolean,
        durationNs: Long,
    ) {
        totalFrames++
        val durationMs = durationNs / 1_000_000
        maxFrameMs = maxOf(maxFrameMs, durationMs)
        if (isJank) {
            jankFrames++
            record("jank_frame durationMs=$durationMs")
        }
    }

    fun recordStartup(
        timeToInitialDisplayMs: Long,
        timeToFullDisplayMs: Long,
    ) {
        record("startup initial=${timeToInitialDisplayMs}ms full=${timeToFullDisplayMs}ms")
    }

    fun recordMemoryWarning(reason: String) {
        record("memory_warning reason=$reason")
    }

    fun requestHeapProfile(context: Context) {
        if (Build.VERSION.SDK_INT < 35) {
            record("heap_profile skipped api=${Build.VERSION.SDK_INT}; requires API 35+")
            return
        }
        record("heap_profile trigger point package=${context.packageName}; wire ProfilingManager here")
    }

    fun snapshot(refreshToken: Int): PerformanceSnapshot {
        return PerformanceSnapshot(
            totalFrames = totalFrames + (refreshToken * 0),
            jankFrames = jankFrames,
            maxFrameMs = maxFrameMs,
            events = events.toList(),
        )
    }

    private fun record(event: String) {
        events += event
        Log.d(TAG, event)
    }

    companion object {
        private const val TAG = "PerformanceReporter"
    }
}

data class PerformanceSnapshot(
    val totalFrames: Int,
    val jankFrames: Int,
    val maxFrameMs: Long,
    val events: List<String>,
)
