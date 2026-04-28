package com.vaibhav.performance.baselineprofile

import android.content.ComponentName
import android.content.Intent
import androidx.benchmark.macro.junit4.BaselineProfileRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class BaselineProfileGenerator {
    @get:Rule
    val baselineProfileRule = BaselineProfileRule()

    @Test
    fun startupAndRenderingJourneys() {
        baselineProfileRule.collect(PACKAGE_NAME) {
            pressHome()
            startActivityAndWait(
                Intent().setComponent(
                    ComponentName(PACKAGE_NAME, "com.vaibhav.performance.MainActivity"),
                ),
            )

            startActivityAndWait(
                Intent().setComponent(
                    ComponentName(
                        PACKAGE_NAME,
                        "com.vaibhav.performance.lab.startup.OptimizedStartupActivity",
                    ),
                ),
            )

            startActivityAndWait(
                Intent()
                    .setComponent(
                        ComponentName(
                            PACKAGE_NAME,
                            "com.vaibhav.performance.lab.rendering.RenderingLabActivity",
                        ),
                    )
                    .putExtra("rendering_mode", "Optimized"),
            )

            val width = device.displayWidth
            val height = device.displayHeight
            repeat(3) {
                device.swipe(width / 2, height * 3 / 4, width / 2, height / 4, 24)
                device.waitForIdle()
            }
        }
    }
}
