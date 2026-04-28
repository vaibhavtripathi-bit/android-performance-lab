# Production Monitoring Lab

## Problems

Local profiling is not enough. Production performance work needs signals from real devices, real networks, real sessions, and real usage.

This lab covers:

- JankStats-style frame aggregation.
- Startup and memory event reporting.
- Android vitals mapping.
- API 35+ app-triggered profiling through AndroidX `Profiling`.

## Reproduce

Open `Production monitoring: vitals and profiling`.

Actions:

- Scroll or interact to let `JankStats` record frame data.
- Tap `Record startup sample`.
- Tap `Record memory warning`.
- Tap `Request heap profile on API 35+`.

On API below 35, heap profiling is skipped and recorded as an event.

## Tools

Use:

- Android vitals for ANR, crash, startup, excessive wakeups, and rendering signals.
- JankStats for app-side frame aggregation.
- Perfetto/System Trace for root cause investigation.
- AndroidX `Profiling` / platform `ProfilingManager` for app-triggered traces on supported devices.

## What To Look For

- Aggregate symptoms first: slow startup, jank frames, ANR clusters, memory warnings, battery wakeups.
- Use local profiler traces to explain a production signal, not as a replacement for production signal.
- Segment metrics by device class, OS version, screen, app version, and network state.

## Fix Direction

- Define budgets for startup, frame time, memory, background work, and request count.
- Add release checks for Macrobenchmark and Baseline Profiles.
- Keep trace tags around critical paths.
- Record lightweight event metadata, not heavy raw traces by default.
- Use API 35+ profiling requests only for targeted diagnostics and privacy-safe workflows.

## Code Entry Points

- `app/src/main/java/com/vaibhav/performance/lab/monitoring/ProductionMonitoringLabActivity.kt`
- `app/src/main/java/com/vaibhav/performance/lab/monitoring/PerformanceEventReporter.kt`
- `app/src/main/java/com/vaibhav/performance/lab/monitoring/ProductionMonitoringLabScreen.kt`
