# Lab Index

This project is now a practical Android performance workbench. The real learning flow is:

1. Open one lab.
2. Trigger the bad behavior.
3. Capture evidence with the named tool.
4. Compare with the optimized path.
5. Record what changed.

For the step-by-step self-learning workflow, read `docs/SELF_GUIDED_LEARNING.md` before running benchmarks or profilers.

## Branch Order

The branches are stacked in this order:

1. `lab/startup-rendering`
2. `lab/baseline-profile`
3. `lab/memory`
4. `lab/cpu-threading`
5. `lab/data-layer`
6. `lab/network`
7. `lab/battery-background`
8. `lab/app-size`
9. `lab/production-monitoring`

`lab/production-monitoring` currently contains the full accumulated project.

## Build Verification

Device-independent build check:

```bash
./gradlew :app:assembleDebug :app:assembleBenchmark :app:assembleRelease :macrobenchmark:assemble :baselineprofile:assemble :microbenchmark:assemble
```

Device-dependent checks for later:

```bash
./gradlew :macrobenchmark:connectedCheck
./gradlew :baselineprofile:connectedCheck
./gradlew :microbenchmark:connectedCheck
```

## Labs

| Lab | Branch | Main tool workflow |
| --- | --- | --- |
| Startup | `lab/startup-rendering` | Macrobenchmark, Perfetto/System Trace, StrictMode |
| Rendering/Jank | `lab/startup-rendering` | JankStats, FrameTimingMetric, Perfetto FrameTimeline |
| Baseline Profiles | `lab/baseline-profile` | BaselineProfileRule, Macrobenchmark comparison |
| Memory | `lab/memory` | LeakCanary, Memory Profiler, heap dump |
| CPU/Threading | `lab/cpu-threading` | CPU Profiler, System Trace, Microbenchmark |
| Data Layer | `lab/data-layer` | StrictMode, Database Inspector, trace sections |
| Network | `lab/network` | Network Inspector, OkHttp timing logs, CPU Profiler |
| Battery/Background | `lab/battery-background` | WorkManager Inspector, jobscheduler, batterystats |
| App Size | `lab/app-size` | APK Analyzer, R8/resource shrinking output |
| Production Monitoring | `lab/production-monitoring` | JankStats aggregation, Android vitals mapping, API 35+ profiling notes |

## Device Checklist

When the real device is connected:

1. Confirm device visibility:

```bash
adb devices
```

2. Install debug app:

```bash
./gradlew :app:installDebug
```

3. Run the app manually and trigger each lab once.

4. Run connected benchmarks:

```bash
./gradlew :macrobenchmark:connectedCheck
./gradlew :microbenchmark:connectedCheck
```

5. Generate Baseline Profiles:

```bash
./gradlew :baselineprofile:connectedCheck
```

6. Capture targeted Perfetto/System Trace sessions for startup, rendering, CPU/threading, and background work.

7. Record findings in the matching `docs/labs/*.md` file.

## Documentation Entry Points

- `docs/SELF_GUIDED_LEARNING.md`: how to use this project by yourself.
- `docs/TOOLS.md`: tool selection map.
- `docs/labs/STARTUP.md`: startup workflow.
- `docs/labs/RENDERING_JANK.md`: rendering and frame workflow.
- `docs/labs/MEMORY.md`: leak and heap workflow.
- `docs/labs/CPU_THREADING.md`: CPU/thread workflow.
- `docs/labs/DATA_LAYER.md`: DB/disk/parsing workflow.
- `docs/labs/NETWORK.md`: request/caching/retry workflow.
- `docs/labs/BATTERY_BACKGROUND.md`: background work and battery workflow.
- `docs/labs/APP_SIZE.md`: APK size workflow.
- `docs/labs/PRODUCTION_MONITORING.md`: vitals and real-user monitoring workflow.
