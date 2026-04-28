package com.vaibhav.performance.macrobenchmark

import android.content.ComponentName
import android.content.Intent
import androidx.benchmark.macro.BaselineProfileMode
import androidx.benchmark.macro.CompilationMode
import androidx.benchmark.macro.StartupMode
import androidx.benchmark.macro.StartupTimingMetric
import androidx.benchmark.macro.junit4.MacrobenchmarkRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class StartupBenchmark {
    @get:Rule
    val benchmarkRule = MacrobenchmarkRule()

    @Test
    fun badColdStartup() = measureStartup("com.vaibhav.performance.lab.startup.BadStartupActivity")

    @Test
    fun optimizedColdStartup() = measureStartup("com.vaibhav.performance.lab.startup.OptimizedStartupActivity")

    private fun measureStartup(activityClass: String) {
        benchmarkRule.measureRepeated(
            packageName = PACKAGE_NAME,
            metrics = listOf(StartupTimingMetric()),
            compilationMode = CompilationMode.Partial(BaselineProfileMode.Disable, 0),
            startupMode = StartupMode.COLD,
            iterations = 5,
        ) {
            pressHome()
            startActivityAndWait(
                Intent().setComponent(ComponentName(PACKAGE_NAME, activityClass)),
            )
        }
    }
}
