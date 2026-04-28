package com.vaibhav.performance.lab.cpu

import android.util.Log
import androidx.lifecycle.LifecycleCoroutineScope
import androidx.tracing.trace
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.util.concurrent.ExecutorService
import java.util.concurrent.Executors
import java.util.concurrent.TimeUnit
import kotlin.concurrent.thread
import kotlin.math.sqrt
import kotlin.system.measureTimeMillis

class CpuThreadingRunner {
    private val lock = Any()
    private val threadPool: ExecutorService = Executors.newFixedThreadPool(4)

    var lastResult: String = "No CPU/threading action yet"
        private set

    fun runCpuHotLoop() {
        val elapsed = measureTimeMillis {
            val score = CpuHotPath.scoreRecords(12_000)
            lastResult = "CPU hot loop score=$score"
        }
        Log.d(TAG, "$lastResult elapsed=${elapsed}ms")
    }

    fun startTooManyThreads() {
        trace("cpu_too_many_threads") {
            repeat(48) { index ->
                thread(name = "lab-extra-thread-$index") {
                    Thread.sleep(2_000)
                }
            }
        }
        lastResult = "Started 48 short-lived threads"
        Log.d(TAG, lastResult)
    }

    fun runLockContention() {
        val elapsed = measureTimeMillis {
            repeat(12) { workerIndex ->
                threadPool.execute {
                    repeat(3_000) {
                        synchronized(lock) {
                            Thread.sleep(1)
                            CpuHotPath.smallCalculation(workerIndex + it)
                        }
                    }
                }
            }
        }
        lastResult = "Queued lock contention work in ${elapsed}ms"
        Log.d(TAG, lastResult)
    }

    fun runCoroutineMisuse(scope: LifecycleCoroutineScope) {
        scope.launch(Dispatchers.Default) {
            val elapsed = measureTimeMillis {
                repeat(1_000) {
                    Thread.sleep(2)
                }
            }
            lastResult = "Coroutine misuse blocked Default worker for ${elapsed}ms"
            Log.d(TAG, lastResult)
        }
    }

    fun runOptimizedCoroutineWork(scope: LifecycleCoroutineScope) {
        scope.launch {
            val elapsed = measureTimeMillis {
                withContext(Dispatchers.IO) {
                    repeat(20) {
                        Thread.sleep(5)
                    }
                }
                withContext(Dispatchers.Default) {
                    CpuHotPath.scoreRecords(1_000)
                }
            }
            lastResult = "Separated IO and CPU work in ${elapsed}ms"
            Log.d(TAG, lastResult)
        }
    }

    fun shutdown() {
        threadPool.shutdownNow()
        threadPool.awaitTermination(250, TimeUnit.MILLISECONDS)
    }

    companion object {
        private const val TAG = "CpuThreadingLab"
    }
}

object CpuHotPath {
    fun scoreRecords(recordCount: Int): Long = trace("cpu_hot_path_score_records") {
        var total = 0L
        repeat(recordCount) { record ->
            total += smallCalculation(record)
        }
        total
    }

    fun smallCalculation(seed: Int): Long {
        var value = 0.0
        repeat(350) { step ->
            value += sqrt((seed + step + 1).toDouble())
        }
        return value.toLong()
    }
}
