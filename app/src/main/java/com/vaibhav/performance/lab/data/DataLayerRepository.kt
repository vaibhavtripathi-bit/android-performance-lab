package com.vaibhav.performance.lab.data

import android.content.Context
import android.util.Log
import androidx.lifecycle.LifecycleCoroutineScope
import androidx.sqlite.db.SupportSQLiteDatabase
import androidx.sqlite.db.SupportSQLiteOpenHelper
import androidx.sqlite.db.framework.FrameworkSQLiteOpenHelperFactory
import androidx.tracing.trace
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import kotlin.system.measureTimeMillis

class DataLayerRepository(context: Context) {
    private val database: SupportSQLiteDatabase = FrameworkSQLiteOpenHelperFactory()
        .create(
            SupportSQLiteOpenHelper.Configuration.builder(context)
                .name("performance_lab.db")
                .callback(DatabaseCallback())
                .build(),
        )
        .writableDatabase

    var lastResult: String = "Seed the local database first"
        private set

    fun seedData(scope: LifecycleCoroutineScope) {
        scope.launch(Dispatchers.IO) {
            val elapsed = measureTimeMillis {
                trace("data_seed_database") {
                    database.beginTransaction()
                    try {
                        database.execSQL("DELETE FROM events")
                        repeat(12_000) { index ->
                            database.execSQL(
                                "INSERT INTO events(type, created_at, payload) VALUES (?, ?, ?)",
                                arrayOf(
                                    if (index % 4 == 0) "purchase" else "screen",
                                    index,
                                    "payload-$index-${index % 31}",
                                ),
                            )
                        }
                        database.setTransactionSuccessful()
                    } finally {
                        database.endTransaction()
                    }
                }
            }
            updateResult("Seeded 12,000 rows in ${elapsed}ms")
        }
    }

    fun runBadMainThreadQuery() {
        var count = 0
        val elapsed = measureTimeMillis {
            count = trace("data_bad_main_thread_query") {
                var matchCount = 0
                database.query("SELECT * FROM events WHERE payload LIKE '%payload-99%'")
                    .use { cursor ->
                        while (cursor.moveToNext()) {
                            cursor.getLong(0)
                            cursor.getString(1)
                            cursor.getLong(2)
                            cursor.getString(3)
                            matchCount++
                        }
                    }
                matchCount
            }
        }
        updateResult("Bad main-thread query found $count rows in ${elapsed}ms")
        Log.d(TAG, "Bad query elapsed=${elapsed}ms")
    }

    fun runOptimizedQuery(scope: LifecycleCoroutineScope) {
        scope.launch {
            var count = 0
            val elapsed = measureTimeMillis {
                count = withContext(Dispatchers.IO) {
                    trace("data_optimized_indexed_query") {
                        database.query(
                            "SELECT id, created_at FROM events WHERE type = ? ORDER BY created_at DESC LIMIT 50",
                            arrayOf("purchase"),
                        ).use { cursor ->
                            var matchCount = 0
                            while (cursor.moveToNext()) {
                                cursor.getLong(0)
                                cursor.getLong(1)
                                matchCount++
                            }
                            matchCount
                        }
                    }
                }
            }
            updateResult("Optimized query returned $count rows in ${elapsed}ms")
            Log.d(TAG, "Optimized query elapsed=${elapsed}ms")
        }
    }

    fun parseLargePayload(scope: LifecycleCoroutineScope) {
        scope.launch {
            var total = 0L
            val elapsed = measureTimeMillis {
                total = withContext(Dispatchers.Default) {
                    trace("data_large_payload_parse") {
                        buildPayload().lineSequence()
                            .filter { it.isNotBlank() }
                            .sumOf { row ->
                                val parts = row.split(',')
                                parts[1].toLong() + parts[2].length
                        }
                    }
                }
            }
            updateResult("Parsed large payload score=$total in ${elapsed}ms")
            Log.d(TAG, "Payload parse elapsed=${elapsed}ms")
        }
    }

    private fun buildPayload(): String = buildString {
        repeat(20_000) { index ->
            append(index)
            append(',')
            append(index * 13L)
            append(',')
            append("value-$index")
            append('\n')
        }
    }

    private fun updateResult(value: String) {
        lastResult = value
        Log.d(TAG, value)
    }

    private class DatabaseCallback : SupportSQLiteOpenHelper.Callback(1) {
        override fun onCreate(db: SupportSQLiteDatabase) {
            db.execSQL(
                """
                CREATE TABLE IF NOT EXISTS events(
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    type TEXT NOT NULL,
                    created_at INTEGER NOT NULL,
                    payload TEXT NOT NULL
                )
                """.trimIndent(),
            )
            db.execSQL("CREATE INDEX IF NOT EXISTS index_events_type_created_at ON events(type, created_at)")
        }

        override fun onUpgrade(
            db: SupportSQLiteDatabase,
            oldVersion: Int,
            newVersion: Int,
        ) = Unit
    }

    companion object {
        private const val TAG = "DataLayerLab"
    }
}
