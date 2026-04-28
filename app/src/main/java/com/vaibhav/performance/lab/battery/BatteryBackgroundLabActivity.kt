package com.vaibhav.performance.lab.battery

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent

class BatteryBackgroundLabActivity : ComponentActivity() {
    private lateinit var controller: BatteryBackgroundController

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        controller = BatteryBackgroundController(this)
        setContent {
            BatteryBackgroundLabScreen(
                onDuplicateWork = { controller.enqueueDuplicateWork() },
                onUniqueConstrainedWork = { controller.enqueueUniqueConstrainedWork() },
                onStartPolling = { controller.startPolling() },
                onStopPolling = { controller.stopPolling() },
                onWakeLock = { controller.holdShortWakeLock() },
                resultProvider = { controller.lastResult },
            )
        }
    }

    override fun onDestroy() {
        controller.stopPolling()
        super.onDestroy()
    }
}
