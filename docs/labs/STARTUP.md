# Startup Lab

## Problem

The bad startup activity blocks the first draw with disk I/O, parsing, CPU work, and an artificial wait. This simulates common launch-path mistakes: eager SDK initialization, config parsing, cache warmup, and file reads before the first usable screen.

The optimized startup activity draws first and moves the same noncritical work to `Dispatchers.Default`.

## Reproduce

Run the app and open:

- `Startup: bad launch path`
- `Startup: optimized launch path`

Watch logcat for:

- `StartupLab`
- StrictMode disk read/write logs in debug builds
- Trace section names `bad_startup_main_thread_work` and `optimized_startup_deferred_work`

## Measure With Macrobenchmark

Use a physical device when possible:

```bash
./gradlew :macrobenchmark:connectedCheck
```

The benchmark compares:

- `badColdStartup`
- `optimizedColdStartup`

Primary metric:

- `StartupTimingMetric`

## Measure With Perfetto Or Android Studio

1. Open Android Studio Profiler.
2. Start a System Trace.
3. Launch `BadStartupActivity`.
4. Search the trace for `bad_startup_main_thread_work`.
5. Confirm the main thread is busy before first draw.
6. Repeat for `OptimizedStartupActivity`.

What you should learn:

- Startup optimization is mostly launch-path reduction.
- Moving work off the main thread is useful only if the first screen does not need that work.
- `reportFullyDrawn()` helps mark when the first screen is actually usable.

## Code Entry Points

- `app/src/main/java/com/vaibhav/performance/lab/startup/BadStartupActivity.kt`
- `app/src/main/java/com/vaibhav/performance/lab/startup/OptimizedStartupActivity.kt`
- `app/src/main/java/com/vaibhav/performance/lab/startup/StartupWork.kt`
- `macrobenchmark/src/main/java/com/vaibhav/performance/macrobenchmark/StartupBenchmark.kt`
