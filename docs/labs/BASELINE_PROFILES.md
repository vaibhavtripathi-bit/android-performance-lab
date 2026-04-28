# Baseline Profiles

Baseline Profiles precompile critical app code before users run it. They are useful after you know the journeys that matter: startup, first screen, core navigation, and high-traffic scrolling paths.

## Current Generator

The `:baselineprofile` module records:

- Main app launch.
- Optimized startup screen.
- Optimized rendering list.
- A short scroll journey.

## Run

Use a real device later:

```bash
./gradlew :baselineprofile:connectedCheck
```

The generated profile output should be reviewed before committing it into the app. Do not blindly commit huge generated profiles; keep rules tied to critical journeys.

## Verify Impact

After adding a generated profile to the app:

1. Run startup macrobenchmarks with profile disabled.
2. Run startup macrobenchmarks with profile enabled.
3. Compare `StartupTimingMetric` and frame metrics.

## Code Entry Points

- `baselineprofile/src/main/java/com/vaibhav/performance/baselineprofile/BaselineProfileGenerator.kt`
- `macrobenchmark/src/main/java/com/vaibhav/performance/macrobenchmark/StartupBenchmark.kt`

## Tool Notes

- Baseline Profiles improve runtime compilation behavior.
- They are not a substitute for reducing launch-path work.
- If a bad startup path does disk I/O and parsing before first draw, a profile may help less than removing the work from startup.
