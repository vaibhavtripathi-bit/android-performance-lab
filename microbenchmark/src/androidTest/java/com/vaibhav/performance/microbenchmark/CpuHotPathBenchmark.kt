package com.vaibhav.performance.microbenchmark

import androidx.benchmark.junit4.BenchmarkRule
import androidx.benchmark.junit4.measureRepeated
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.vaibhav.performance.lab.cpu.CpuHotPath
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class CpuHotPathBenchmark {
    @get:Rule
    val benchmarkRule = BenchmarkRule()

    @Test
    fun scoreRecords() {
        benchmarkRule.measureRepeated {
            CpuHotPath.scoreRecords(1_000)
        }
    }
}
