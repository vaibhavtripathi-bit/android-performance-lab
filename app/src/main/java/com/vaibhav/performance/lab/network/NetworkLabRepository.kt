package com.vaibhav.performance.lab.network

import android.util.Log
import androidx.lifecycle.LifecycleCoroutineScope
import androidx.tracing.trace
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.Request
import kotlin.system.measureTimeMillis

class NetworkLabRepository {
    private val client = OkHttpClient.Builder()
        .addInterceptor { chain ->
            val start = System.nanoTime()
            val response = chain.proceed(chain.request())
            val elapsedMs = (System.nanoTime() - start) / 1_000_000
            Log.d(TAG, "HTTP ${chain.request().url} code=${response.code} elapsed=${elapsedMs}ms")
            response
        }
        .build()

    private val memoryCache = linkedMapOf<String, String>()

    var lastResult: String = "No network action yet"
        private set

    fun runDuplicateCalls(scope: LifecycleCoroutineScope) {
        scope.launch {
            val elapsed = measureTimeMillis {
                withContext(Dispatchers.IO) {
                    trace("network_duplicate_calls") {
                        repeat(5) {
                            fetchPayload("https://www.google.com/generate_204")
                        }
                    }
                }
            }
            updateResult("Duplicate calls finished in ${elapsed}ms")
        }
    }

    fun runCachedCalls(scope: LifecycleCoroutineScope) {
        scope.launch {
            val elapsed = measureTimeMillis {
                withContext(Dispatchers.IO) {
                    trace("network_cached_calls") {
                        repeat(5) {
                            fetchPayloadCached("https://www.google.com/generate_204")
                        }
                    }
                }
            }
            updateResult("Cached calls finished in ${elapsed}ms cache=${memoryCache.size}")
        }
    }

    fun runRetryStorm(scope: LifecycleCoroutineScope) {
        scope.launch {
            val elapsed = measureTimeMillis {
                withContext(Dispatchers.IO) {
                    trace("network_retry_storm") {
                        repeat(8) { attempt ->
                            runCatching {
                                fetchPayload("https://10.255.255.1/retry-$attempt")
                            }
                            Thread.sleep(20)
                        }
                    }
                }
            }
            updateResult("Retry storm attempted 8 calls in ${elapsed}ms")
        }
    }

    fun parseLargePayload(scope: LifecycleCoroutineScope) {
        scope.launch {
            var total = 0L
            val elapsed = measureTimeMillis {
                total = withContext(Dispatchers.Default) {
                    trace("network_large_payload_parse") {
                        buildLargePayload().lineSequence()
                            .sumOf { line ->
                                val parts = line.split('|')
                                parts[0].length + parts[1].toLong()
                            }
                    }
                }
            }
            updateResult("Parsed payload score=$total in ${elapsed}ms")
        }
    }

    private fun fetchPayload(url: String): String {
        val request = Request.Builder().url(url).build()
        return client.newCall(request).execute().use { response ->
            response.body?.string().orEmpty()
        }
    }

    private fun fetchPayloadCached(url: String): String {
        memoryCache[url]?.let { return it }
        return fetchPayload(url).also { memoryCache[url] = it }
    }

    private fun buildLargePayload(): String = buildString {
        repeat(25_000) { index ->
            append("item-$index")
            append('|')
            append(index * 19L)
            append('|')
            append("payload-value-$index")
            append('\n')
        }
    }

    private fun updateResult(value: String) {
        lastResult = value
        Log.d(TAG, value)
    }

    companion object {
        private const val TAG = "NetworkLab"
    }
}
