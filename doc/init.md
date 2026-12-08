# Android Playground — Init da Knowledge Base

Snapshot atualizado após refactor para shop app funcional (2026-03-08).

## Propósito

App executável de commerce para preparação de entrevista: Clean + MVVM + Compose,
com mapa dos topics de `topics.txt` aplicados em fluxos reais.

## Stack

| Peça | Versão / notas |
| --- | --- |
| Language | Kotlin |
| Build | Gradle Kotlin DSL, wrapper **9.6.0** |
| AGP | **9.5.3** (Compose compiler plugin **2.4.10**) |
| UI | Jetpack Compose + Material 3 (BOM **2026.12.00**) |
| AndroidX | core-ktx, activity-compose, lifecycle, navigation-compose |
| Persistência | SharedPreferences (`ShopPreferences`) |
| Rede | Fake local (`FakeShopApi` + delay) |
| DI | Manual `AppContainer` + `CompositionLocal` |
| SDK | min 26 · compile 37.2 · target 36 |

## Modules & layout

```
app/src/main/java/com/playground/android/
├── ShopApplication.kt
├── MainActivity.kt
├── di/AppContainer.kt
├── domain/          # model · repository (interfaces) · interactor
├── data/            # api · local · repository impls
├── presentation/    # screens · VMs · navigation · components
└── ui/theme/
```

## Fluxo do app

Login → Catalog → Product detail → Cart → Checkout → Order success.

Credenciais: `demo@shop.com` / `shop123`.

## Knowledge base

| Arquivo | Papel |
| --- | --- |
| `doc/init.md` | Snapshot do projeto |
| `doc/topics.txt` | Backlog de estudo |
| `doc/concepts-map.md` | Topic → tela/arquivo no shop |
