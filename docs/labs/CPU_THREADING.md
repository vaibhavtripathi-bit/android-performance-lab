# CPU And Threading Lab

## Problems

This lab covers:

- CPU hot paths.
- Too many short-lived threads.
- Lock contention.
- Coroutine dispatcher misuse.
- Separating blocking I/O from CPU-bound work.

## Reproduce

Open `CPU/threading: hot paths and contention`.

Run each action while watching:

- CPU usage in Android Studio CPU Profiler.
- Thread count in profiler/system trace.
- Trace section `cpu_hot_path_score_records`.
- Trace section `cpu_too_many_threads`.

## Tools

Use:

- Android Studio CPU Profiler for method-level or sampled CPU investigation.
- Perfetto/System Trace for thread scheduling, blocked threads, and lock symptoms.
- Microbenchmark for small repeatable CPU hot paths.

Run microbenchmark later on device:

```bash
./gradlew :microbenchmark:connectedCheck
```

## What To Look For

- A hot path is code that runs often enough that small inefficiency becomes visible.
- Too many threads create memory and scheduling overhead.
- Lock contention shows up as runnable/blocked work waiting instead of progressing.
- `Dispatchers.Default` is for CPU work; blocking waits should move to `Dispatchers.IO` or be replaced with suspend APIs.

## Fix Direction

- Reduce algorithmic work first.
- Avoid creating threads directly for repeated work.
- Narrow critical sections around locks.
- Use structured concurrency with the right dispatcher.
- Benchmark small pure hot paths before and after changes.

## Code Entry Points

- `app/src/main/java/com/vaibhav/performance/lab/cpu/CpuThreadingLabActivity.kt`
- `app/src/main/java/com/vaibhav/performance/lab/cpu/CpuThreadingRunner.kt`
- `microbenchmark/src/androidTest/java/com/vaibhav/performance/microbenchmark/CpuHotPathBenchmark.kt`
