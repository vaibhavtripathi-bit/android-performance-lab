package com.vaibhav.performance.lab.network

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.lifecycleScope

class NetworkLabActivity : ComponentActivity() {
    private val repository = NetworkLabRepository()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            NetworkLabScreen(
                onDuplicateCalls = { repository.runDuplicateCalls(lifecycleScope) },
                onCachedCalls = { repository.runCachedCalls(lifecycleScope) },
                onRetryStorm = { repository.runRetryStorm(lifecycleScope) },
                onLargePayloadParse = { repository.parseLargePayload(lifecycleScope) },
                resultProvider = { repository.lastResult },
            )
        }
    }
}
