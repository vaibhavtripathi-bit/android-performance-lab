package com.vaibhav.performance.lab.memory

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent

class MemoryLabActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MemoryLabScreen(
                onLeakActivity = { MemoryPressureStore.leakActivity(this) },
                onClearLeaks = { MemoryPressureStore.clearLeakedActivities() },
                onGrowUnboundedCache = { MemoryPressureStore.growUnboundedCache() },
                onTrimCache = { MemoryPressureStore.trimToBoundedCache() },
                onAllocationChurn = { MemoryPressureStore.runAllocationChurn() },
                onBitmapPressure = { MemoryPressureStore.allocateBitmapPressure() },
                statsProvider = { MemoryPressureStore.stats() },
            )
        }
    }
}
