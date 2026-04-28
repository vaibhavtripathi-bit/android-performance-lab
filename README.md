# Android Performance Lab

Android Performance Lab is a hands-on project for learning Android performance by creating real problems, measuring them with the right tool, fixing them, and proving the improvement.

The app UI stays intentionally small. Most value lives in repeatable labs, benchmark tests, traces, and notes.

## Current Branches

- `main`: stable project scaffold and documentation.
- `lab/startup-rendering`: first practical labs for startup cost and rendering/jank.
- `lab/baseline-profile`: Baseline Profile generator for startup and scroll journeys.
- `lab/memory`: leak, cache, allocation churn, and bitmap pressure labs.
- `lab/cpu-threading`: CPU hot path, thread, lock, and coroutine labs.
- `lab/data-layer`: SQLite, disk, query, and parsing labs.
- `lab/network`: duplicate call, cache, retry, and payload parsing labs.
- `lab/battery-background`: WorkManager, polling, and wake lock labs.
- `lab/app-size`: APK size and dependency footprint lab.
- `lab/production-monitoring`: JankStats aggregation, vitals mapping, and profiling trigger notes.

Future branches should stay focused:

- `lab/native-memory`
- `lab/webview`
- `lab/media-camera`
- `lab/compose-deep-dive`

## Learning Loop

Every lab follows the same workflow:

1. Reproduce the bad behavior.
2. Capture evidence with the right Android tool.
3. Explain the bottleneck from the evidence.
4. Apply the smallest meaningful fix.
5. Re-run the same measurement and compare.

## Modules

- `:app`: the Android app and lab screens.
- `:macrobenchmark`: startup and user-journey benchmarks. Added in lab branches.
- `:microbenchmark`: focused Kotlin/JVM or Android hot-path benchmarks. Added when CPU/data labs need it.
- `:baselineprofile`: Baseline Profile generation for startup and core scroll journeys.

## Useful Commands

```bash
./gradlew :app:assembleDebug
./gradlew :app:installDebug
./gradlew :macrobenchmark:connectedCheck
./gradlew :baselineprofile:connectedCheck
```

Use a physical device whenever possible for performance work. Emulator results are useful for workflow validation, but device thermals, CPU scheduling, and rendering behavior are closer to reality on real hardware.

## Lab Index

Start with [docs/LAB_INDEX.md](docs/LAB_INDEX.md). It lists each lab, the code entry points, and the tool workflow to run once a real device is connected.

For self-learning, use [docs/SELF_GUIDED_LEARNING.md](docs/SELF_GUIDED_LEARNING.md). It explains how to run the labs, capture evidence, interpret the tools, and write your own findings without relying on someone else to do the investigation.
