package com.vaibhav.performance.lab.memory

import android.app.Activity
import android.graphics.Bitmap
import android.util.Log
import androidx.tracing.trace
import java.lang.ref.WeakReference
import kotlin.math.max

object MemoryPressureStore {
    private const val TAG = "MemoryLab"
    private const val MaxCacheEntries = 5

    private val leakedActivities = mutableListOf<Activity>()
    private val byteCache = linkedMapOf<Int, ByteArray>()
    private val bitmaps = mutableListOf<Bitmap>()
    private var lastWeakActivity: WeakReference<Activity>? = null

    fun leakActivity(activity: Activity) {
        leakedActivities += activity
        lastWeakActivity = WeakReference(activity)
        Log.d(TAG, "Leaked Activity reference count=${leakedActivities.size}")
    }

    fun clearLeakedActivities() {
        leakedActivities.clear()
        System.gc()
        Log.d(TAG, "Cleared leaked Activity references; weakAlive=${lastWeakActivity?.get() != null}")
    }

    fun growUnboundedCache() = trace("memory_unbounded_cache_growth") {
        val start = byteCache.size
        repeat(8) { index ->
            byteCache[start + index] = ByteArray(512 * 1024) { (it % 251).toByte() }
        }
        Log.d(TAG, "Cache grew to ${byteCache.size} entries")
    }

    fun trimToBoundedCache() {
        while (byteCache.size > MaxCacheEntries) {
            val firstKey = byteCache.keys.first()
            byteCache.remove(firstKey)
        }
        bitmaps.forEach { it.recycle() }
        bitmaps.clear()
        System.gc()
        Log.d(TAG, "Trimmed cache to ${byteCache.size} entries")
    }

    fun runAllocationChurn() = trace("memory_allocation_churn") {
        var retained = 0L
        repeat(1_000) { outer ->
            val temporary = List(250) { index -> "row-$outer-$index-${index * outer}" }
            retained += temporary.sumOf { it.length }
        }
        Log.d(TAG, "Allocation churn score=$retained")
    }

    fun allocateBitmapPressure() = trace("memory_bitmap_pressure") {
        repeat(3) {
            bitmaps += Bitmap.createBitmap(900, 900, Bitmap.Config.ARGB_8888)
        }
        Log.d(TAG, "Bitmap pressure count=${bitmaps.size}")
    }

    fun stats(): MemoryStats {
        val runtime = Runtime.getRuntime()
        val usedHeapMb = (runtime.totalMemory() - runtime.freeMemory()) / (1024 * 1024)
        return MemoryStats(
            leakedActivities = leakedActivities.size,
            cacheEntries = byteCache.size,
            bitmaps = bitmaps.size,
            usedHeapMb = max(0, usedHeapMb).toInt(),
        )
    }
}

data class MemoryStats(
    val leakedActivities: Int,
    val cacheEntries: Int,
    val bitmaps: Int,
    val usedHeapMb: Int,
)
