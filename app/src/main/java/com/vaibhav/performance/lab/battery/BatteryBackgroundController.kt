package com.vaibhav.performance.lab.battery

import android.content.Context
import android.os.PowerManager
import android.util.Log
import androidx.tracing.trace
import androidx.work.Constraints
import androidx.work.CoroutineWorker
import androidx.work.ExistingWorkPolicy
import androidx.work.NetworkType
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.WorkerParameters
import kotlinx.coroutines.Job
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.util.concurrent.TimeUnit

class BatteryBackgroundController(private val context: Context) {
    private val workManager = WorkManager.getInstance(context)
    private val scope = MainScope()
    private var pollingJob: Job? = null

    var lastResult: String = "No background action yet"
        private set

    fun enqueueDuplicateWork() {
        repeat(5) {
            val request = OneTimeWorkRequestBuilder<DemoSyncWorker>()
                .setInitialDelay(it.toLong(), TimeUnit.SECONDS)
                .build()
            workManager.enqueue(request)
        }
        updateResult("Enqueued 5 duplicate one-time work requests")
    }

    fun enqueueUniqueConstrainedWork() {
        val constraints = Constraints.Builder()
            .setRequiredNetworkType(NetworkType.CONNECTED)
            .setRequiresBatteryNotLow(true)
            .build()
        val request = OneTimeWorkRequestBuilder<DemoSyncWorker>()
            .setConstraints(constraints)
            .build()
        workManager.enqueueUniqueWork(
            "demo-sync",
            ExistingWorkPolicy.REPLACE,
            request,
        )
        updateResult("Enqueued unique constrained work named demo-sync")
    }

    fun startPolling() {
        if (pollingJob?.isActive == true) {
            updateResult("Polling already active")
            return
        }
        pollingJob = scope.launch {
            repeat(20) { tick ->
                trace("battery_short_polling_tick") {
                    Log.d(TAG, "Polling tick=$tick")
                }
                delay(500)
            }
            updateResult("Polling finished")
        }
        updateResult("Started short polling loop")
    }

    fun stopPolling() {
        pollingJob?.cancel()
        pollingJob = null
        updateResult("Stopped polling loop")
    }

    fun holdShortWakeLock() {
        val powerManager = context.getSystemService(PowerManager::class.java)
        val wakeLock = powerManager.newWakeLock(
            PowerManager.PARTIAL_WAKE_LOCK,
            "AndroidPerformanceLab:ShortWakeLock",
        )
        wakeLock.acquire(2_000)
        updateResult("Held partial wake lock for up to 2 seconds")
    }

    private fun updateResult(value: String) {
        lastResult = value
        Log.d(TAG, value)
    }

    companion object {
        private const val TAG = "BatteryBackgroundLab"
    }
}

class DemoSyncWorker(
    appContext: Context,
    workerParams: WorkerParameters,
) : CoroutineWorker(appContext, workerParams) {
    override suspend fun doWork(): Result {
        trace("battery_demo_sync_worker") {
            Log.d("BatteryBackgroundLab", "DemoSyncWorker running id=$id")
        }
        delay(500)
        return Result.success()
    }
}
