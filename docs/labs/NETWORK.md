# Network Lab

## Problems

This lab covers:

- Duplicate requests for the same data.
- Simple memory caching.
- Retry storms.
- Large payload parsing cost after network completes.

The lab uses OkHttp because its interceptor model makes request timing easy to log and inspect.

## Reproduce

Open `Network: duplication, cache, retry`.

Actions:

- `Run duplicate calls`: sends repeated calls to the same endpoint.
- `Run cached calls`: serves repeated calls from a simple memory cache after the first request.
- `Run retry storm`: intentionally tries repeated failing calls.
- `Parse large payload`: isolates parse CPU cost from actual network latency.

## Tools

Use:

- Android Studio Network Inspector for request count, timing, and payload size.
- Logcat tag `NetworkLab` for OkHttp-style request timing.
- CPU Profiler for payload parsing.
- Perfetto/System Trace for `network_duplicate_calls`, `network_cached_calls`, `network_retry_storm`, and `network_large_payload_parse`.

## What To Look For

- A fast request can still be wasteful if it happens too often.
- Duplicate calls can create CPU, battery, backend, and data-usage cost.
- Retry storms usually need backoff, jitter, and cancellation.
- Network slowness and parsing slowness are different problems.

## Fix Direction

- Deduplicate in-flight requests.
- Cache data at the right layer with clear invalidation.
- Use exponential backoff and constraints for background retries.
- Parse large payloads off the main thread.
- Fetch only the fields required for the current UI.

## Code Entry Points

- `app/src/main/java/com/vaibhav/performance/lab/network/NetworkLabActivity.kt`
- `app/src/main/java/com/vaibhav/performance/lab/network/NetworkLabRepository.kt`
- `app/src/main/java/com/vaibhav/performance/lab/network/NetworkLabScreen.kt`
