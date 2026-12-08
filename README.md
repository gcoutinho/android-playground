# Android Playground

Small Compose samples for recapping Android topics. One Activity, one `:app` module, home list → sample.

## Stack

- Kotlin, Gradle Kotlin DSL, AGP 9.5 (built-in Kotlin)
- Jetpack Compose + Material 3
- `minSdk` 26 · `compileSdk` 37.2 · `targetSdk` 36 (stable platform target)
- Application id / package root: `com.playground.android`

## Open in Android Studio

1. Android Studio Otter / recent stable with AGP 9.5 support
2. **File → Open** this directory (the one with `settings.gradle.kts`)
3. Let Gradle sync; install SDK Platform **37.2** if prompted
4. Run the `app` configuration on an emulator or device (API 26+)

JDK 17+ is required (Studio’s embedded JDK is fine).

## Build from CLI

```bash
./gradlew :app:assembleDebug
```

Needs `ANDROID_HOME` / `ANDROID_SDK_ROOT` with platform `android-37.2` and Build-Tools 36+.

## Add a topic

Pattern used by **Compose state**:

1. Package `com.playground.android.topics.<name>`
2. Screen composable in that package
3. Register a `Topic` in `Topics.all` (`topics/Topic.kt`)

Navigation stays home → sample only (selection state in `PlaygroundApp`).

## Topics

All entries in `Topics.all` (`topics/Topic.kt`) mirror `doc/topics.txt`. Home list in `PlaygroundApp` → sample screen with on-screen description + commented demo.

A **priority subset** of demos uses small commerce toys (product list, PDP, cart qty) instead of counters so the same Compose concepts map to real-world cases. Shared fake catalog: `topics/common/commerce/`. Structure is unchanged — still one concept per screen, not a mini shop app.
