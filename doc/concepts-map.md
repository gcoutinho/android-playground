# Mapa: topics → onde aparecem no Shop

| Topic | Onde no app |
| --- | --- |
| remember vs rememberSaveable | Checkout: `acceptTerms` com `rememberSaveable` |
| mutableStateOf vs mutableIntStateOf | Cart swipe offset: `mutableFloatStateOf`; qty no VM |
| recomposition triggers | Reads de `collectAsStateWithLifecycle` / derived reads |
| derivedStateOf | Cart: badge frete grátis só muda no threshold |
| LaunchedEffect vs DisposableEffect | PDP load effects + `DisposableEffect` leave; OrderSuccess load |
| SideEffect vs rememberUpdatedState | PDP: `SideEffect` analytics + `rememberUpdatedState(productId)` |
| rememberCoroutineScope | Catalog jump-to-top; logout no NavHost |
| snapshotFlow | Catalog: scroll near-end → Flow |
| CompositionLocal | `LocalAppContainer` (DI ambient) |
| Modifier order | ProductListItem: `clickable` antes de `padding` |
| intrinsic measurements | Checkout resumo: `IntrinsicSize.Max` |
| LazyColumn keys & contentType | Catalog headers + products |
| item animations | Cart: `AnimatedVisibility` exit ao remover |
| state hoisting | `ProductQtyRow` stateless (qty + events) |
| stateless vs stateful | Screens stateful via VM; rows/components stateless |
| stability & skippability | `@Immutable` em `Product` / `CartLine` / `Order` |
| @Composable vs regular | `termsLabel()` helper puro no Checkout |
| phases of Compose | measure/layout em SubcomposeLayout; draw via graphicsLayer |
| recomposition scope | PDP `when (Ready)` — só branch Ready relê qty |
| keys in composition | Cart: `key(product.id)` nas linhas |
| SubcomposeLayout | Checkout: botões empilhados medidos via subcompose |
| graphicsLayer & drawWithContent | Catalog cart badge pulse (`graphicsLayer` scale) |
| PointerInput & gestures | Cart: swipe horizontal para remover |
| focus & soft keyboard | Login: `FocusRequester` + `ImeAction` |
| WindowInsets / edge-to-edge | `enableEdgeToEdge` + `imePadding` no Login |
| Material 3 theming | `PlaygroundTheme` + M3 components |
| Navigation Compose | `ShopNavHost` login→catalog→pdp→cart→checkout→success |
| ViewModel + Compose | Todos os VMs + `collectAsStateWithLifecycle` |
| UDF with Compose | UiState StateFlow + events + Channel effects |
| testing Compose | (ainda sem instrumented tests — próximo passo) |
