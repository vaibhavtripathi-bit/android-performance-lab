# Memory Lab

## Problems

This lab creates four memory patterns:

- Activity leak by retaining an `Activity` in a process-wide object.
- Unbounded cache growth with large `ByteArray` values.
- Allocation churn from many short-lived objects.
- Bitmap pressure from native/graphics memory.

## Reproduce

Run the app and open `Memory: leaks, cache, pressure`.

Actions:

- Tap `Leak this Activity instance`, leave the screen, then wait for LeakCanary.
- Tap `Grow unbounded ByteArray cache` several times and watch heap usage.
- Tap `Run allocation churn` while recording allocations.
- Tap `Allocate bitmap pressure` and inspect total process memory, not only Java heap.

## Tools

Use these in order:

1. LeakCanary for retained Activity/object leaks.
2. Android Studio Memory Profiler for heap trend and allocation tracking.
3. Heap dump for dominator tree and retained-size investigation.
4. Perfetto `heapprofd` later for native-memory-heavy investigations.

## What To Look For

- A leak means an object stays alive after lifecycle ownership ended.
- High memory usage can be intentional but still too large.
- Allocation churn can cause frequent GC without a leak.
- Bitmap/native pressure may not be obvious from Java heap alone.

## Fix Direction

- Do not store `Activity`, `View`, or lifecycle objects in singletons.
- Bound caches by size and trim them under memory pressure.
- Move repeated temporary allocations out of hot paths.
- Decode/load images at the displayed size.

## Code Entry Points

- `app/src/main/java/com/vaibhav/performance/lab/memory/MemoryLabActivity.kt`
- `app/src/main/java/com/vaibhav/performance/lab/memory/MemoryPressureStore.kt`
- `app/src/main/java/com/vaibhav/performance/lab/memory/MemoryLabScreen.kt`
