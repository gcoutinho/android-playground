# Android Playground — Init da Knowledge Base

Snapshot do repositório no bootstrap da knowledge base (2026-12-04).

## Propósito

Samples executáveis de Compose para preparação de entrevista e recapitulação de topics. Uma Activity, um módulo `:app`: lista home → sample screen.

## Stack

| Peça | Versão / notas |
| --- | --- |
| Language | Kotlin |
| Build | Gradle Kotlin DSL, wrapper **9.6.0** |
| AGP | **9.5.3** (Kotlin built-in; Compose compiler plugin **2.4.10**) |
| UI | Jetpack Compose + Material 3 (BOM **2026.12.00**) |
| AndroidX | `core-ktx` 1.19.1, `activity-compose` 1.13.0 |
| SDK | `minSdk` 26 · `compileSdk` 37.2 · `targetSdk` 36 |
| Java | 17 source/target |
| App id / package | `com.playground.android` |
| App version | 0.1.0 (`versionCode` 1) |

## Modules & layout

```
android-playground/
├── app/                          # único módulo (:app)
│   └── src/main/java/com/playground/android/
│       ├── MainActivity.kt       # ComponentActivity, edge-to-edge, theme + app
│       ├── ui/
│       │   ├── PlaygroundApp.kt  # lista home ↔ topic host (rememberSaveable id)
│       │   └── theme/Theme.kt
│       └── topics/
│           ├── Topic.kt          # model Topic + registry Topics
│           └── composestate/     # primeiro sample
├── gradle/libs.versions.toml     # version catalog
├── doc/                          # knowledge base (esta pasta)
└── README.md
```

Sem Navigation Component / multi-graph — a seleção é state local em `PlaygroundApp`.

## Como samples são registrados

1. Package em `com.playground.android.topics.<name>`
2. Screen composable nesse package
3. Uma entrada `Topic(...)` em `Topics.all` (`topics/Topic.kt`)

## Samples implementados

| Id | Title | Package | Focus |
| --- | --- | --- | --- |
| `compose-state` | Compose state | `topics.composestate` | `remember`, `mutableStateOf` / `mutableIntStateOf`, inscrição de recomposition |

## Dependencies (app)

- `androidx.core:core-ktx`
- `androidx.activity:activity-compose`
- Compose BOM → `ui`, `ui-tooling-preview`, `material3`
- Debug: `ui-tooling`

Sem Room, Retrofit, Hilt, libs de teste de Coroutines ou Navigation ainda — adicione quando um topic precisar.

## Run / build

- Android Studio Otter (ou stable recente com AGP 9.5): abrir a root, sync, rodar `app` (API 26+).
- CLI: `./gradlew :app:assembleDebug` com `ANDROID_HOME` e platform `android-37.2`.

## Knowledge base

| Arquivo | Papel |
| --- | --- |
| `doc/init.md` | Este snapshot do estado do projeto |
| `doc/topics.txt` | Backlog de estudo — preencha com topics de entrevista a cobrir |
