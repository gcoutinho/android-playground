# Android Playground — Shop

App funcional de commerce (login → catálogo → detalhe → carrinho → checkout) para recapitular
Compose + Clean Architecture + MVVM. Fake API local; persistência em SharedPreferences.

## Stack

- Kotlin, Gradle Kotlin DSL, AGP 9.5 (Kotlin built-in)
- Jetpack Compose + Material 3
- Navigation Compose · ViewModel · StateFlow
- `minSdk` 26 · `compileSdk` 37.2 · `targetSdk` 36
- Application id: `com.playground.android`

## Login demo

`demo@shop.com` / `shop123`

## Arquitetura

```
presentation/   ViewModels (UDF) + Compose screens + NavHost
domain/         models · repository interfaces · interactors (use cases)
data/           FakeShopApi · ShopPreferences · repository impls
di/             AppContainer (manual DI) via CompositionLocal
```

Fluxo: UI → ViewModel → Interactor → Repository → FakeApi / SharedPrefs.

## Conceitos Compose

Cada topic de `doc/topics.txt` aparece no fluxo real — ver mapa em `doc/concepts-map.md`.

## Abrir / build

1. Android Studio Otter+ · **File → Open** na root
2. Sync Gradle · rode `app` (API 26+)
3. CLI: `./gradlew :app:assembleDebug` (precisa `ANDROID_HOME` + platform `android-37.2`)
