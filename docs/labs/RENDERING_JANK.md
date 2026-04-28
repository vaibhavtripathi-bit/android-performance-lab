# Rendering And Jank Lab

## Problem

The bad rendering screen updates state roughly every frame. Visible rows read that fast-changing state and run expensive CPU work during composition, so scrolling competes with unnecessary recomposition and calculation.

The optimized screen uses stable precomputed row data. Fast-changing state is kept away from row composition.

## Reproduce

Run the app and open:

- `Rendering: janky Compose list`
- `Rendering: optimized Compose list`

Scroll both screens. In logcat, filter:

```text
RenderingLab
```

`JankStats` logs frames where Android marks the frame as janky.

## Measure With Macrobenchmark

Use:

```bash
./gradlew :macrobenchmark:connectedCheck
```

The benchmark compares:

- `badRenderingScroll`
- `optimizedRenderingScroll`

Primary metric:

- `FrameTimingMetric`

Look at p50, p90, p95, and p99 frame timing. Do not rely only on average frame time.

## Measure With Perfetto Or Android Studio

1. Open Android Studio Profiler.
2. Capture a System Trace while scrolling.
3. Inspect frame timeline and main-thread slices.
4. Search for `bad_rendering_row_score`.
5. Compare against optimized scroll.

What you should learn:

- Jank is usually too much work on the frame path.
- Compose performance problems often come from broad state reads and expensive work during composition.
- `JankStats` is useful for app-side aggregation, while Perfetto explains why the jank happened.

## Code Entry Points

- `app/src/main/java/com/vaibhav/performance/lab/rendering/RenderingLabActivity.kt`
- `app/src/main/java/com/vaibhav/performance/lab/rendering/RenderingLabScreen.kt`
- `macrobenchmark/src/main/java/com/vaibhav/performance/macrobenchmark/RenderingBenchmark.kt`
