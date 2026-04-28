# Performance Lab Roadmap

## Phase 1: Startup And Rendering

- Startup cold/warm behavior.
- Expensive launch-path initialization.
- Compose list jank and recomposition pressure.
- Macrobenchmark startup and frame timing.
- Perfetto/System Trace capture notes.

## Phase 2: Memory

- Activity/context leak.
- Unbounded cache.
- Bitmap memory pressure.
- Allocation churn.
- Heap dump and LeakCanary workflow.

## Phase 3: CPU And Threading

- CPU hot loop.
- Too many threads.
- Lock contention.
- Coroutine dispatcher misuse.
- CPU Profiler and Microbenchmark workflow.

## Phase 4: Data And Network

- Slow Room query.
- Missing index.
- Large JSON parse.
- Duplicate network requests.
- Retry storm and caching fixes.

## Phase 5: Battery And Background Work

- Duplicate WorkManager jobs.
- Bad constraints.
- Wake lock misuse.
- Polling vs event-driven work.
- Battery Historian and `dumpsys` workflow.

## Phase 6: Regression Control

- Baseline Profiles.
- Startup budgets.
- Jank budgets.
- CI benchmark output.
- Android vitals and production monitoring.
