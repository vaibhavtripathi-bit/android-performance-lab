# Performance Lab Roadmap

## Phase 1: Startup And Rendering

- Startup cold/warm behavior.
- Expensive launch-path initialization.
- Compose list jank and recomposition pressure.
- Macrobenchmark startup and frame timing.
- Perfetto/System Trace capture notes.

Status: implemented in `lab/startup-rendering`.

## Phase 2: Baseline Profiles

- Baseline Profile generation module.
- Startup and scroll journeys.
- Profile impact verification through Macrobenchmark.

Status: implemented in `lab/baseline-profile`.

## Phase 3: Memory

- Activity/context leak.
- Unbounded cache.
- Bitmap memory pressure.
- Allocation churn.
- Heap dump and LeakCanary workflow.

Status: implemented in `lab/memory`.

## Phase 4: CPU And Threading

- CPU hot loop.
- Too many threads.
- Lock contention.
- Coroutine dispatcher misuse.
- CPU Profiler and Microbenchmark workflow.

Status: implemented in `lab/cpu-threading`.

## Phase 5: Data And Network

- Slow Room query.
- Missing index.
- Large JSON parse.
- Duplicate network requests.
- Retry storm and caching fixes.

Status: implemented as SQLite/data parsing in `lab/data-layer` and network behavior in `lab/network`. Room-specific lab remains a good future branch.

## Phase 6: Battery And Background Work

- Duplicate WorkManager jobs.
- Bad constraints.
- Wake lock misuse.
- Polling vs event-driven work.
- Battery Historian and `dumpsys` workflow.

Status: implemented in `lab/battery-background`.

## Phase 7: App Size

- APK Analyzer workflow.
- R8/resource shrinking.
- Installed APK size report.
- Dependency footprint review.

Status: implemented in `lab/app-size`.

## Phase 8: Regression Control And Production Monitoring

- Baseline Profiles.
- Startup budgets.
- Jank budgets.
- CI benchmark output.
- Android vitals and production monitoring.

Status: implemented in `lab/production-monitoring`; real metric capture waits for a device.
