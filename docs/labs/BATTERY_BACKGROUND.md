# Battery And Background Lab

## Problems

This lab covers:

- Duplicate WorkManager jobs.
- Unique constrained work.
- Polling loops.
- Partial wake locks.

Battery bugs usually come from frequency, duration, and background execution, not one isolated expensive method.

## Reproduce

Open `Battery/background: jobs and wakeups`.

Actions:

- `Enqueue duplicate WorkManager jobs`
- `Enqueue unique constrained work`
- `Start short polling loop`
- `Hold short wake lock`

## Tools

Use:

- WorkManager Inspector for duplicate and unique work.
- `adb shell dumpsys jobscheduler | grep -A 40 com.vaibhav.performance`
- `adb shell dumpsys batterystats`
- Battery Historian for longer sessions.
- Perfetto/System Trace for `battery_demo_sync_worker` and `battery_short_polling_tick`.

## What To Look For

- Duplicate jobs create hidden background CPU/network cost.
- Unique work prevents repeated equivalent work from piling up.
- Constraints let the system batch work more efficiently.
- Polling creates wakeups even when there is nothing new.
- Wake locks should be rare, short, and paired with guaranteed release.

## Fix Direction

- Use `enqueueUniqueWork` or `enqueueUniquePeriodicWork` where duplicates are harmful.
- Add network, charging, idle, and battery constraints when the task allows.
- Prefer event-driven updates over polling.
- Use exponential backoff for retries.
- Avoid wake locks unless the work truly must continue while the device sleeps.

## Code Entry Points

- `app/src/main/java/com/vaibhav/performance/lab/battery/BatteryBackgroundLabActivity.kt`
- `app/src/main/java/com/vaibhav/performance/lab/battery/BatteryBackgroundController.kt`
- `app/src/main/java/com/vaibhav/performance/lab/battery/BatteryBackgroundLabScreen.kt`
