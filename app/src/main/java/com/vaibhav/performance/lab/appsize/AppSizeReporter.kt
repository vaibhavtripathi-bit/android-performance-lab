package com.vaibhav.performance.lab.appsize

import android.content.Context
import java.io.File

object AppSizeReporter {
    fun report(context: Context): AppSizeReport {
        val appInfo = context.applicationInfo
        val sourceApk = File(appInfo.sourceDir)
        return AppSizeReport(
            apkPath = sourceApk.absolutePath,
            apkSizeKb = sourceApk.length() / 1024,
            nativeLibraryDir = appInfo.nativeLibraryDir.orEmpty(),
        )
    }
}

data class AppSizeReport(
    val apkPath: String,
    val apkSizeKb: Long,
    val nativeLibraryDir: String,
)
