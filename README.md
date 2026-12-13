# PICO Spatial Tennis

An offline tabletop tennis demo for PICO Spatial, with procedural animal athletes, quick matches, and a three-match cup. The default interface and project documentation are in English.

## Build

- Android SDK 35 and JDK 21 (the Android Studio bundled JDK is suitable).
- Gradle 8.13 via the included wrapper, Android Gradle Plugin 8.13.2, Kotlin 2.1.20.
- PICO Spatial SDK **6.3.4**, resolved from the Maven repository in `settings.gradle.kts`.
- An arm64 PICO Spatial runtime; the application targets Android API 35.

Set `ANDROID_HOME` to your Android SDK directory, or configure `sdk.dir` in an untracked `local.properties` file. Dependencies require network access on the first build.

```sh
./gradlew testDebugUnitTest assembleDebug lintDebug
```

On Windows, use `gradlew.bat`. The APK is generated at `app/build/outputs/apk/debug/app-debug.apk`.

## Controls

Move with the left thumbstick. Swing the right controller or press the right trigger to hit; use A to attack, B to lob, X to pause, and Y to return to the menu. Select an opponent before starting a quick match. Single-controller fallback behavior is described in `AGENTS.md`.

With PICO CLI 1.0.0 and a running PICO 6.3.0 emulator:

```sh
pico-cli app install app/build/outputs/apk/debug/app-debug.apk --device emulator-5554 --replace
pico-cli app launch io.github.picovibelab.spatialtennis --device emulator-5554 --activity com.example.spatialtennis.platform.LaunchActivity
```

The emulator supports installation and launch checks. Physical controller swings, haptics, spatial readability, and complete match interaction require a PICO headset and controllers.

## Source and assets

This English Gradle project derives from [pencilman1987/pico-spatial-tennis](https://github.com/pencilman1987/pico-spatial-tennis), source commit `4cc0e116e86c989794fcbcb81cc906e25feb9386`. Localization preserves the application ID, gameplay logic, persistence keys, and binary assets. Spatial SDK was upgraded from 0.13.3 to 6.3.4.

The court and characters are created procedurally in Kotlin. The PNG textures/icons and bundled `box.usdz` are preserved from the source. The USDZ contains the original notice: **Copyright 2022 - 2024 PICO. All rights reserved.** No additional license is granted by this localization. The Gradle wrapper retains its bundled Apache License 2.0 notice; external SDK and Android dependencies retain their respective terms.

Historical optimization, art, and UI notes describe earlier iterations and are not current verification reports. See `AGENTS.md` for the current project structure.
