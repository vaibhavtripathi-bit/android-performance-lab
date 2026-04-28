# Android Performance Tool Map

Use the lightest tool that can prove or disprove the current hypothesis.

| Problem | First tools | Deeper tools |
| --- | --- | --- |
| Slow startup | Macrobenchmark `StartupTimingMetric`, logcat startup logs | Perfetto/System Trace, Baseline Profiles, App Startup inspection |
| Jank or frozen frames | Layout Inspector, Profile GPU Rendering, Macrobenchmark `FrameTimingMetric` | Perfetto FrameTimeline, JankStats aggregation |
| Main-thread disk/network work | StrictMode, logcat | Perfetto thread slices, CPU profiler |
| ANR | Main-thread stack, ANR traces | Perfetto/System Trace, Play Console Android vitals |
| Memory leak | LeakCanary | Heap dump, Memory Profiler dominator tree |
| High memory or OOM | Memory Profiler, heap dump | Native memory / Perfetto heapprofd |
| CPU hot path | CPU Profiler, method trace | Microbenchmark, simpleperf |
| Thread contention | System Trace, CPU Profiler | Perfetto lock/thread scheduling analysis |
| Slow Room/SQLite | Query logs, Database Inspector | Perfetto disk I/O, microbenchmarks |
| Network waste | Network Inspector, request counters | OkHttp event timing, packet-size/payload analysis |
| Battery/background drain | WorkManager Inspector, `dumpsys jobscheduler` | `dumpsys batterystats`, Battery Historian, Perfetto power rails where available |
| App size bloat | APK Analyzer | R8 reports, dependency analysis |

## Official References

- Performance inspection: https://developer.android.com/topic/performance/inspecting-overview
- Macrobenchmark: https://developer.android.com/topic/performance/benchmarking/macrobenchmark-overview
- Microbenchmark: https://developer.android.com/topic/performance/benchmarking/microbenchmark-overview
- Baseline Profiles: https://developer.android.com/topic/performance/baselineprofiles
- Compose performance: https://developer.android.com/develop/ui/compose/performance
- Android vitals ANR: https://developer.android.com/topic/performance/vitals/anr
- Android vitals slow rendering: https://developer.android.com/topic/performance/vitals/render
- Perfetto: https://perfetto.dev/docs/
