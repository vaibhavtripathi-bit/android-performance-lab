package com.vaibhav.performance.macrobenchmark

import android.content.ComponentName
import android.content.Intent
import androidx.benchmark.macro.CompilationMode
import androidx.benchmark.macro.FrameTimingMetric
import androidx.benchmark.macro.junit4.MacrobenchmarkRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class RenderingBenchmark {
    @get:Rule
    val benchmarkRule = MacrobenchmarkRule()

    @Test
    fun badRenderingScroll() = measureRendering(mode = "Bad")

    @Test
    fun optimizedRenderingScroll() = measureRendering(mode = "Optimized")

    private fun measureRendering(mode: String) {
        benchmarkRule.measureRepeated(
            packageName = PACKAGE_NAME,
            metrics = listOf(FrameTimingMetric()),
            compilationMode = CompilationMode.Partial(),
            iterations = 5,
            setupBlock = {
                pressHome()
                startActivityAndWait(
                    Intent()
                        .setComponent(
                            ComponentName(
                                PACKAGE_NAME,
                                "com.vaibhav.performance.lab.rendering.RenderingLabActivity",
                            ),
                        )
                        .putExtra("rendering_mode", mode),
                )
            },
        ) {
            val width = device.displayWidth
            val height = device.displayHeight
            repeat(4) {
                device.swipe(width / 2, height * 3 / 4, width / 2, height / 4, 24)
                device.waitForIdle()
            }
        }
    }
}
