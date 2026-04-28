package com.vaibhav.performance.lab.cpu

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.lifecycleScope

class CpuThreadingLabActivity : ComponentActivity() {
    private val runner = CpuThreadingRunner()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CpuThreadingLabScreen(
                onHotLoop = { runner.runCpuHotLoop() },
                onThreadExplosion = { runner.startTooManyThreads() },
                onLockContention = { runner.runLockContention() },
                onCoroutineMisuse = { runner.runCoroutineMisuse(lifecycleScope) },
                onOptimizedCoroutineWork = { runner.runOptimizedCoroutineWork(lifecycleScope) },
                resultProvider = { runner.lastResult },
            )
        }
    }

    override fun onDestroy() {
        runner.shutdown()
        super.onDestroy()
    }
}
