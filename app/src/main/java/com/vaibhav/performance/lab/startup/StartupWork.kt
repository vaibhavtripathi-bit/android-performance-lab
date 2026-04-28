package com.vaibhav.performance.lab.startup

import android.content.Context
import android.util.Log
import androidx.tracing.trace
import java.io.File
import kotlin.math.sqrt

object StartupWork {
    private const val TAG = "StartupLab"

    fun runBadLaunchPath(context: Context) {
        trace("bad_startup_main_thread_work") {
            val payload = loadPayloadFromDisk(context)
            val checksum = parseAndScorePayload(payload)
            Thread.sleep(140)
            Log.d(TAG, "Bad launch path finished checksum=$checksum")
        }
    }

    fun runDeferredNonCriticalWork(context: Context) {
        trace("optimized_startup_deferred_work") {
            val payload = loadPayloadFromDisk(context)
            val checksum = parseAndScorePayload(payload)
            Log.d(TAG, "Deferred noncritical work finished checksum=$checksum")
        }
    }

    private fun loadPayloadFromDisk(context: Context): String {
        val file = File(context.cacheDir, "startup_payload.csv")
        if (!file.exists()) {
            file.writeText(buildPayload())
        }
        return file.readText()
    }

    private fun buildPayload(): String = buildString {
        repeat(5_000) { index ->
            append(index)
            append(',')
            append(index * 17)
            append(',')
            append(index % 37)
            append('\n')
        }
    }

    private fun parseAndScorePayload(payload: String): Long {
        var score = 0L
        payload.lineSequence()
            .filter { it.isNotBlank() }
            .forEach { line ->
                val columns = line.split(',')
                val first = columns[0].toInt()
                val second = columns[1].toInt()
                val third = columns[2].toInt()
                score += sqrt((first + second + third).toDouble()).toLong()
            }
        return score
    }
}
