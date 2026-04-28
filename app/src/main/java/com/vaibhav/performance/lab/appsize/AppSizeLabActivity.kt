package com.vaibhav.performance.lab.appsize

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent

class AppSizeLabActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AppSizeLabScreen(reportProvider = { AppSizeReporter.report(this) })
        }
    }
}
