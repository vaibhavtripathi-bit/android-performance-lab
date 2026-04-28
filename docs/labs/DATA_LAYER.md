# Data Layer Lab

## Problems

This lab covers:

- Main-thread database work.
- Full table scans and broad payload reads.
- Indexed bounded queries.
- Large payload parsing away from the main thread.

It uses SQLite directly so the cost is visible without hiding behavior behind generated DAO code. Later, we can add a Room branch to compare Room warnings, query logs, and DAO patterns.

## Reproduce

Open `Data layer: DB, disk, parsing`.

Actions:

1. Tap `Seed local database`.
2. Tap `Bad query on main thread`.
3. Tap `Optimized indexed query`.
4. Tap `Parse large payload off main`.

## Tools

Use:

- StrictMode for main-thread disk/database mistakes.
- Android Studio Database Inspector for schema and query inspection.
- Android Studio CPU Profiler for parsing cost.
- Perfetto/System Trace for `data_bad_main_thread_query`, `data_optimized_indexed_query`, and `data_large_payload_parse`.

## What To Look For

- Main-thread database work can freeze input even if the query is locally fast on your device.
- A full table scan is often hidden until data grows.
- Fetching fewer columns and adding `LIMIT` reduces both I/O and object work.
- Parsing can be a CPU problem after network or DB work is already complete.

## Fix Direction

- Run DB/disk work on `Dispatchers.IO`.
- Add indexes for high-frequency filters and sort orders.
- Query only required columns.
- Use pagination or limits.
- Parse large payloads off the main thread.

## Code Entry Points

- `app/src/main/java/com/vaibhav/performance/lab/data/DataLayerLabActivity.kt`
- `app/src/main/java/com/vaibhav/performance/lab/data/DataLayerRepository.kt`
- `app/src/main/java/com/vaibhav/performance/lab/data/DataLayerLabScreen.kt`
