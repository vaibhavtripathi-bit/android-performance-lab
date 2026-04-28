# Macrobenchmark Workflow

Macrobenchmark is for measuring whole app behavior: startup, scrolling, navigation, and other user journeys.

## When To Use

Use Macrobenchmark when the question is:

- How long does cold startup take?
- Did this change make scrolling janky?
- Did Baseline Profiles improve a critical journey?
- Did a release build regression appear across repeated runs?

Do not use Macrobenchmark for tiny pure Kotlin functions. Use Microbenchmark for that.

## Local Command

```bash
./gradlew :macrobenchmark:connectedCheck
```

For useful numbers:

- Use a physical device.
- Close unrelated apps.
- Keep the device cool.
- Run benchmarks against the `benchmark` build type.
- Compare before and after on the same device.

## Current Benchmarks

- `StartupBenchmark.badColdStartup`
- `StartupBenchmark.optimizedColdStartup`
- `RenderingBenchmark.badRenderingScroll`
- `RenderingBenchmark.optimizedRenderingScroll`

## Output

AndroidX Benchmark writes result JSON and trace artifacts under module build outputs. Keep interesting result summaries in future docs, but do not commit large trace files by default.
