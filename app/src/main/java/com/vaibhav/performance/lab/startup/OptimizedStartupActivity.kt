package com.vaibhav.performance.lab.startup

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class OptimizedStartupActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            StartupLabScreen(
                title = "Optimized startup",
                body = "This screen draws first and moves noncritical work away from the launch path.",
            )
        }
        window.decorView.post { reportFullyDrawn() }
        lifecycleScope.launch(Dispatchers.Default) {
            StartupWork.runDeferredNonCriticalWork(this@OptimizedStartupActivity)
        }
    }
}
