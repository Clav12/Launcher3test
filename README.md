# Launcher3test

Android Studio/Gradle project for AOSP Launcher3.

Based on https://github.com/sestet/Launcher3

## Requirements

- JDK 17+
- Android SDK platform 36
- Android Studio (latest recommended)

## Setup

1. Clone this repository
2. Open in Android Studio
3. Wait for Gradle sync to complete
4. Build and run on a device or emulator

## Build

```bash
./gradlew :assembleDebug
```

Debug APK:

```text
build/outputs/apk/debug/Launcher3-debug.apk
```

## Install

```bash
adb install -r build/outputs/apk/debug/Launcher3-debug.apk
adb shell am start -W -n com.android.launcher3/.Launcher
```

## Project Structure

This project uses a multi-module Gradle setup to organize AOSP Launcher3 components for Android Studio compilation.

### Modules

| Module | Path | Role |
| --- | --- | --- |
| `:` | `.` | Main Launcher3 app module |
| `:dagger` | `dagger` | Dagger qualifier annotations |
| `:flags` | `flags` | Platform flag API stubs |
| `:concurrent` | `modules/concurrent` | Executor qualifiers |
| `:launcher-testing-shared` | `shared` | Test/support APIs |
| `:iconloaderlib` | `platform_frameworks_libs_systemui/iconloaderlib` | Icon loading library |
| `:animationlib` | `platform_frameworks_libs_systemui/animationlib` | Animation APIs |
| `:msdllib` | `platform_frameworks_libs_systemui/msdllib` | MSDL APIs |
| `:plugincore` | `systemUI/plugin_core` | SystemUI plugin interfaces |
| `:systemui-statsd` | `systemUI/statsd` | SysUiStatsLog constants |
| `:wmshell` | `wmshell` | WM Shell APIs |

## License

Apache License 2.0
