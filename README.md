# Android Playground

Samples pequenos de Compose para recapitular topics de Android. Uma Activity, um módulo `:app`, lista home → sample.

## Stack

- Kotlin, Gradle Kotlin DSL, AGP 9.5 (Kotlin built-in)
- Jetpack Compose + Material 3
- `minSdk` 26 · `compileSdk` 37.2 · `targetSdk` 36 (target de platform estável)
- Application id / package root: `com.playground.android`

## Abrir no Android Studio

1. Android Studio Otter / stable recente com suporte a AGP 9.5
2. **File → Open** neste diretório (o que tem `settings.gradle.kts`)
3. Deixe o Gradle sync; instale SDK Platform **37.2** se pedido
4. Rode a configuração `app` em um emulator ou device (API 26+)

JDK 17+ é necessário (o JDK embutido do Studio serve).

## Build pela CLI

```bash
./gradlew :app:assembleDebug
```

Precisa de `ANDROID_HOME` / `ANDROID_SDK_ROOT` com platform `android-37.2` e Build-Tools 36+.

## Adicionar um topic

Padrão usado por **Compose state**:

1. Package `com.playground.android.topics.<name>`
2. Screen composable nesse package
3. Registrar um `Topic` em `Topics.all` (`topics/Topic.kt`)

A navigation continua só home → sample (selection state em `PlaygroundApp`).

## Topics

Todas as entradas em `Topics.all` (`topics/Topic.kt`) espelham `doc/topics.txt`. Lista home em `PlaygroundApp` → sample screen com description na tela + demo comentado.

Um **subconjunto prioritário** de demos usa toys pequenos de commerce (product list, PDP, cart qty) em vez de counters, para os mesmos conceitos de Compose mapearem a casos reais. Catálogo fake compartilhado: `topics/common/commerce/`. A estrutura não muda — ainda um conceito por screen, não um mini app de loja.
