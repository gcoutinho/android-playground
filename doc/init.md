# Android Playground — Knowledge Base Init

Snapshot of the repository as of the knowledge-base bootstrap (2026-12-04).

## Purpose

Executable Compose samples for interview prep and topic recap. One Activity, one `:app` module: home list → sample screen.

## Stack

| Piece | Version / notes |
| --- | --- |
| Language | Kotlin |
| Build | Gradle Kotlin DSL, wrapper **9.6.0** |
| AGP | **9.5.3** (built-in Kotlin; Compose compiler plugin **2.4.10**) |
| UI | Jetpack Compose + Material 3 (BOM **2026.12.00**) |
| AndroidX | `core-ktx` 1.19.1, `activity-compose` 1.13.0 |
| SDK | `minSdk` 26 · `compileSdk` 37.2 · `targetSdk` 36 |
| Java | 17 source/target |
| App id / package | `com.playground.android` |
| App version | 0.1.0 (`versionCode` 1) |

## Modules & layout

```
android-playground/
├── app/                          # sole module (:app)
│   └── src/main/java/com/playground/android/
│       ├── MainActivity.kt       # ComponentActivity, edge-to-edge, theme + app
│       ├── ui/
│       │   ├── PlaygroundApp.kt  # home list ↔ topic host (rememberSaveable id)
│       │   └── theme/Theme.kt
│       └── topics/
│           ├── Topic.kt          # Topic model + Topics registry
│           └── composestate/     # first sample
├── gradle/libs.versions.toml     # version catalog
├── doc/                          # knowledge base (this folder)
└── README.md
```

No Navigation Component / multi-graph setup — selection is local state in `PlaygroundApp`.

## How samples are registered

1. Package under `com.playground.android.topics.<name>`
2. Screen composable in that package
3. One `Topic(...)` entry in `Topics.all` (`topics/Topic.kt`)

## Implemented samples

| Id | Title | Package | Focus |
| --- | --- | --- | --- |
| `compose-state` | Compose state | `topics.composestate` | `remember`, `mutableStateOf` / `mutableIntStateOf`, recomposition subscription |

## Dependencies (app)

- `androidx.core:core-ktx`
- `androidx.activity:activity-compose`
- Compose BOM → `ui`, `ui-tooling-preview`, `material3`
- Debug: `ui-tooling`

No Room, Retrofit, Hilt, Coroutines test libs, or Navigation yet — add when a topic needs them.

## Run / build

- Android Studio Otter (or recent stable with AGP 9.5): open root, sync, run `app` (API 26+).
- CLI: `./gradlew :app:assembleDebug` with `ANDROID_HOME` and platform `android-37.2`.

## Knowledge base

| File | Role |
| --- | --- |
| `doc/init.md` | This snapshot of project state |
| `doc/topics.txt` | Study backlog — fill with interview topics to cover next |
