package com.vaibhav.performance.lab.startup

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent

class BadStartupActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        StartupWork.runBadLaunchPath(this)
        super.onCreate(savedInstanceState)
        setContent {
            StartupLabScreen(
                title = "Bad startup",
                body = "This screen blocks the launch path with disk I/O, parsing, CPU work, and a sleep before first draw.",
            )
        }
        window.decorView.post { reportFullyDrawn() }
    }
}
