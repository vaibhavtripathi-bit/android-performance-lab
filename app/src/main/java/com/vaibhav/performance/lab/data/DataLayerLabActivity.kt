package com.vaibhav.performance.lab.data

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.lifecycleScope

class DataLayerLabActivity : ComponentActivity() {
    private lateinit var repository: DataLayerRepository

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        repository = DataLayerRepository(this)
        setContent {
            DataLayerLabScreen(
                onSeed = { repository.seedData(lifecycleScope) },
                onBadQuery = { repository.runBadMainThreadQuery() },
                onOptimizedQuery = { repository.runOptimizedQuery(lifecycleScope) },
                onParseLargePayload = { repository.parseLargePayload(lifecycleScope) },
                resultProvider = { repository.lastResult },
            )
        }
    }
}
