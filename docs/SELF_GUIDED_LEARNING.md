# Self-Guided Learning Workflow

This document is intentionally written for you to do the work yourself. The goal is not to let an assistant run the profiler and tell you the answer. The goal is for you to build the habit:

1. Form a hypothesis.
2. Reproduce the issue.
3. Capture evidence.
4. Explain the evidence.
5. Fix or compare.
6. Record what you learned.

## Ground Rules

- Do the device/profiler steps yourself.
- Do not start with optimization. Start with a symptom and evidence.
- Do not trust one run. Repeat measurements.
- Use the same device, same build type, and same steps when comparing.
- Write findings in your own words in the matching `docs/labs/*.md` file.
- Keep traces and screenshots local unless they are small and intentionally useful.

## Recommended Branch

Use the accumulated branch first:

```bash
git switch lab/production-monitoring
```

This branch contains all labs. Later, if you want to study history topic by topic, switch to a smaller branch:

```bash
git switch lab/startup-rendering
git switch lab/memory
git switch lab/cpu-threading
```

## First-Time Setup

1. Open the project in Android Studio:

```text
/Users/vaibhavtripathi/Development/Android/git_vaibhav/android_performance_lab
```

2. Let Gradle sync finish.

3. Connect your real Android device.

4. Confirm adb sees it:

```bash
adb devices
```

5. Build and install debug:

```bash
./gradlew :app:installDebug
```

6. Open the app named `Performance Lab`.

## Daily Study Session Template

Use one lab per study session.

1. Pick one lab from the app.
2. Read its matching `docs/labs/*.md`.
3. Run the bad action first.
4. Capture profiler/tool evidence.
5. Write what you think is happening.
6. Run the optimized action.
7. Capture the same evidence again.
8. Write the before/after difference.
9. Commit only your notes or small intentional code changes.

## Notes Template

Paste this into the bottom of the matching lab doc when you study a lab:

```md
## My Run - YYYY-MM-DD

Device:
Android version:
Build type:
Lab action:

Hypothesis:

Steps:
1.
2.
3.

Tool used:

Evidence:
- 

What I think caused it:

Fix or optimized comparison:

Before:
After:

Question to investigate next:
```

## Startup Lab

Read:

- `docs/labs/STARTUP.md`
- `docs/labs/MACROBENCHMARK.md`

Run manually:

1. Open `Startup: bad launch path`.
2. Open `Startup: optimized launch path`.
3. Watch logcat for `StartupLab`.

Use StrictMode:

1. Run debug build.
2. Open logcat.
3. Filter for `StrictMode`.
4. Confirm bad startup reports disk work on the main thread.

Use Android Studio Profiler:

1. Open **View > Tool Windows > Profiler**.
2. Select your device and app process.
3. Start a CPU/System Trace recording.
4. Launch the bad startup screen.
5. Stop recording.
6. Search for `bad_startup_main_thread_work`.
7. Repeat with optimized startup and search for `optimized_startup_deferred_work`.

Run benchmark later:

```bash
./gradlew :macrobenchmark:connectedCheck
```

Look for:

- `timeToInitialDisplayMs`
- `timeToFullDisplayMs`
- Main thread blocked before first draw
- Difference between bad and optimized startup

Your explanation should answer:

- What work was on the startup path?
- Was that work required before first draw?
- Did the optimized version remove work or only move it?

## Rendering And Jank Lab

Read:

- `docs/labs/RENDERING_JANK.md`

Run manually:

1. Open `Rendering: janky Compose list`.
2. Scroll aggressively.
3. Open `Rendering: optimized Compose list`.
4. Scroll the same way.

Use logcat:

```text
RenderingLab
```

Use Android Studio:

1. Use Layout Inspector to inspect Compose recomposition behavior.
2. Use Profiler/System Trace while scrolling.
3. Search for `bad_rendering_row_score`.
4. Compare bad and optimized traces.

Run benchmark later:

```bash
./gradlew :macrobenchmark:connectedCheck
```

Look for:

- Frame p50, p90, p95, p99
- Janky frames
- Main thread work during scroll
- Repeated row computation

Your explanation should answer:

- What work happened on the frame path?
- Which state caused broad recomposition?
- Why does precomputed stable row data help?

## Baseline Profile Lab

Read:

- `docs/labs/BASELINE_PROFILES.md`

Generate profile later:

```bash
./gradlew :baselineprofile:connectedCheck
```

Study flow:

1. Generate the profile.
2. Inspect the generated output.
3. Run startup macrobenchmarks without relying on the profile.
4. Add/use the profile.
5. Run the same benchmarks again.

Your explanation should answer:

- Which journeys were recorded?
- Did startup improve?
- Did the profile hide bad startup work, or did it genuinely help compiled code paths?

## Memory Lab

Read:

- `docs/labs/MEMORY.md`

Run manually:

1. Open `Memory: leaks, cache, pressure`.
2. Tap `Leak this Activity instance`.
3. Leave the screen.
4. Wait for LeakCanary.
5. Tap cache/bitmap/allocation actions and observe heap trend.

Use Memory Profiler:

1. Open Android Studio Profiler.
2. Choose Memory.
3. Record allocations while tapping `Run allocation churn`.
4. Take a heap dump after leaking the Activity.
5. Inspect retained objects and dominator tree.

Look for:

- Retained `Activity`
- Growing heap after repeated actions
- Frequent GC during allocation churn
- Difference between heap and total process memory for bitmap pressure

Your explanation should answer:

- Is this a leak, high memory usage, or allocation churn?
- Which object owns the retained memory?
- What lifecycle boundary was violated?

## CPU And Threading Lab

Read:

- `docs/labs/CPU_THREADING.md`

Run manually:

1. Open `CPU/threading: hot paths and contention`.
2. Run `CPU hot loop`.
3. Run `Start too many threads`.
4. Run `Run lock contention`.
5. Compare coroutine misuse and optimized coroutine work.

Use CPU Profiler:

1. Record a sampled CPU trace.
2. Trigger `CPU hot loop`.
3. Find `cpu_hot_path_score_records`.
4. Inspect which method consumes time.

Use System Trace:

1. Trigger thread explosion.
2. Inspect thread count and scheduling.
3. Trigger lock contention.
4. Inspect blocked/runnable work.

Run microbenchmark later:

```bash
./gradlew :microbenchmark:connectedCheck
```

Your explanation should answer:

- Is the issue algorithmic CPU, scheduling overhead, lock waiting, or dispatcher misuse?
- Did the thread count help throughput or hurt it?
- Which dispatcher should own the work?

## Data Layer Lab

Read:

- `docs/labs/DATA_LAYER.md`

Run manually:

1. Open `Data layer: DB, disk, parsing`.
2. Tap `Seed local database`.
3. Tap `Bad query on main thread`.
4. Tap `Optimized indexed query`.
5. Tap `Parse large payload off main`.

Use tools:

1. Use logcat for `DataLayerLab`.
2. Use Database Inspector to inspect the `events` table and index.
3. Use StrictMode logs for main-thread disk/database work.
4. Use System Trace and search for:
   - `data_bad_main_thread_query`
   - `data_optimized_indexed_query`
   - `data_large_payload_parse`

Your explanation should answer:

- Was the problem query shape, thread choice, payload size, or parsing?
- Did the optimized query fetch less data?
- Why does an index help this query?

## Network Lab

Read:

- `docs/labs/NETWORK.md`

Run manually:

1. Open `Network: duplication, cache, retry`.
2. Run duplicate calls.
3. Run cached calls.
4. Run retry storm.
5. Run large payload parsing.

Use Network Inspector:

1. Open Android Studio App Inspection.
2. Select Network Inspector.
3. Trigger duplicate calls.
4. Count requests and compare cached calls.

Use logcat:

```text
NetworkLab
```

Your explanation should answer:

- Was the issue request latency or request count?
- Did caching reduce calls or only hide UI delay?
- Is retry behavior bounded and cancellable?
- Is parse cost separate from network cost?

## Battery And Background Lab

Read:

- `docs/labs/BATTERY_BACKGROUND.md`

Run manually:

1. Open `Battery/background: jobs and wakeups`.
2. Enqueue duplicate WorkManager jobs.
3. Enqueue unique constrained work.
4. Start and stop polling.
5. Hold short wake lock.

Use WorkManager Inspector:

1. Open Android Studio App Inspection.
2. Select WorkManager Inspector.
3. Compare duplicate work with unique work.

Use adb:

```bash
adb shell dumpsys jobscheduler | grep -A 40 com.vaibhav.performance
adb shell dumpsys batterystats
```

Your explanation should answer:

- Is the app doing background work too often?
- Are duplicate jobs accumulating?
- Are constraints helping batching?
- Is polling necessary or should it be event-driven?

## App Size Lab

Read:

- `docs/labs/APP_SIZE.md`

Run:

```bash
./gradlew :app:assembleDebug :app:assembleRelease
```

Use APK Analyzer:

1. Open Android Studio.
2. Select **Build > Analyze APK**.
3. Open `app/build/outputs/apk/debug/app-debug.apk`.
4. Open `app/build/outputs/apk/release/app-release.apk`.
5. Compare `classes.dex`, `res`, native libraries, and resources.

Your explanation should answer:

- What is the largest part of the APK?
- Did R8/resource shrinking reduce release size?
- Which dependency or resource would you question first?

## Production Monitoring Lab

Read:

- `docs/labs/PRODUCTION_MONITORING.md`

Run manually:

1. Open `Production monitoring: vitals and profiling`.
2. Interact with the screen.
3. Record startup sample.
4. Record memory warning.
5. Try heap profile trigger on API 35+ later.

Study Android vitals mapping:

- Slow startup maps to startup metrics.
- Jank maps to slow/frozen frames.
- Main thread stalls can become ANRs.
- Background misuse maps to excessive wakeups and battery complaints.
- Memory pressure maps to OOM and low-memory crashes.

Your explanation should answer:

- Which local lab symptom would show up in production?
- What metric would prove it?
- What local trace would explain it?
- What budget should prevent regression?

## How To Ask For Help Without Losing Learning

When you get stuck, ask for help in this format:

```text
I ran <lab name>.
My hypothesis was <hypothesis>.
I used <tool>.
The evidence I saw was <evidence>.
My interpretation is <interpretation>.
I am confused about <specific gap>.
```

That keeps you in control of the investigation while still getting guidance.

## What Not To Do

- Do not ask someone else to run the profiler first.
- Do not paste a trace and ask for a full answer before writing your own hypothesis.
- Do not optimize based only on intuition.
- Do not compare debug and release numbers as if they are equivalent.
- Do not compare emulator and physical-device results as if they are equivalent.
- Do not use average frame time alone; look at tail latency.

## Completion Criteria

You understand a lab when you can explain:

- The user-visible symptom.
- The exact code path that creates it.
- The tool that proves it.
- The metric that changed.
- The tradeoff in the fix.
- How the same issue would appear in a production app.
