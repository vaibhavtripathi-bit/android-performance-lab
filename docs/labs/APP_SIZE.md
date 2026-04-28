# App Size Lab

## Problems

App size affects install conversion, update friction, storage, startup, and memory. Size problems usually come from:

- Unused dependencies.
- Large resources and images.
- Duplicate/native libraries.
- Disabled R8/resource shrinking.
- Broad transitive dependency graphs.

## Current Project Settings

The `release` and `benchmark` build types use:

- `isMinifyEnabled = true`
- `isShrinkResources = true`
- `proguard-android-optimize.txt`

The app-size screen reports the installed APK path and size, but real investigation should use build artifacts.

## Commands

Build release APK:

```bash
./gradlew :app:assembleRelease
```

Inspect APK:

```bash
open app/build/outputs/apk/release/app-release.apk
```

Or use Android Studio:

1. Build release APK.
2. Open **Build > Analyze APK**.
3. Compare `debug`, `benchmark`, and `release`.
4. Inspect `classes.dex`, `resources.arsc`, `res/`, and native libraries.

## What To Look For

- Large image resources that should be WebP/vector/density-specific.
- Libraries pulled in for tiny usage.
- Duplicate transitive dependencies.
- Native `.so` files for ABIs you do not need.
- Reflection-heavy code requiring broad keep rules.

## Fix Direction

- Keep R8/resource shrinking enabled for release.
- Replace large raster resources with appropriately sized assets.
- Remove unused dependencies.
- Prefer narrower dependencies over broad bundles.
- Audit ProGuard keep rules so they do not keep entire libraries unnecessarily.

## Code Entry Points

- `app/build.gradle.kts`
- `app/src/main/java/com/vaibhav/performance/lab/appsize/AppSizeReporter.kt`
- `app/src/main/java/com/vaibhav/performance/lab/appsize/AppSizeLabActivity.kt`
