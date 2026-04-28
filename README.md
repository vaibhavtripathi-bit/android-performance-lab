# Android Performance Lab

Android Performance Lab is a hands-on project for learning Android performance by creating real problems, measuring them with the right tool, fixing them, and proving the improvement.

The app UI stays intentionally small. Most value lives in repeatable labs, benchmark tests, traces, and notes.

## Current Branches

- `main`: stable project scaffold and documentation.
- `lab/startup-rendering`: first practical labs for startup cost and rendering/jank.

Future branches should stay focused:

- `lab/memory`
- `lab/cpu-threading`
- `lab/data-layer`
- `lab/network`
- `lab/battery-background`
- `lab/app-size`
- `lab/production-monitoring`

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
