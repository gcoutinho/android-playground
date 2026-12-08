package com.playground.android.topics

import androidx.compose.runtime.Composable
import com.playground.android.topics.compositionkeys.CompositionKeysScreen
import com.playground.android.topics.compositionlocal.CompositionLocalScreen
import com.playground.android.topics.composablevsregular.ComposableVsRegularScreen
import com.playground.android.topics.coroutinescope.RememberCoroutineScopeScreen
import com.playground.android.topics.derivedstate.DerivedStateScreen
import com.playground.android.topics.effects.EffectsScreen
import com.playground.android.topics.focusime.FocusImeScreen
import com.playground.android.topics.gestures.GesturesScreen
import com.playground.android.topics.graphicslayer.GraphicsLayerScreen
import com.playground.android.topics.intrinsics.IntrinsicsScreen
import com.playground.android.topics.itemanimations.ItemAnimationsScreen
import com.playground.android.topics.lazykeys.LazyKeysScreen
import com.playground.android.topics.material3.Material3ThemingScreen
import com.playground.android.topics.modifierorder.ModifierOrderScreen
import com.playground.android.topics.mutablestate.MutableStateScreen
import com.playground.android.topics.navigation.NavigationComposeScreen
import com.playground.android.topics.phases.PhasesScreen
import com.playground.android.topics.recompositiontriggers.RecompositionTriggersScreen
import com.playground.android.topics.recompositionscope.RecompositionScopeScreen
import com.playground.android.topics.remembersaveable.RememberSaveableScreen
import com.playground.android.topics.sideeffect.SideEffectScreen
import com.playground.android.topics.snapshotflow.SnapshotFlowScreen
import com.playground.android.topics.stability.StabilityScreen
import com.playground.android.topics.statefulstateless.StatefulStatelessScreen
import com.playground.android.topics.statehoisting.StateHoistingScreen
import com.playground.android.topics.subcomposelayout.SubcomposeLayoutScreen
import com.playground.android.topics.testing.TestingComposeScreen
import com.playground.android.topics.udf.UdfScreen
import com.playground.android.topics.viewmodel.ViewModelComposeScreen
import com.playground.android.topics.windowinsets.WindowInsetsScreen

/**
 * Entrada do registry de um sample do playground.
 *
 * Padrão para novos topics:
 * 1. Package em `com.playground.android.topics.<name>`
 * 2. Screen composable
 * 3. Uma entrada em [Topics]
 */
data class Topic(
    val id: String,
    val title: String,
    val summary: String,
    val content: @Composable () -> Unit,
)

object Topics {
    val all: List<Topic> = listOf(
        Topic(
            id = "remember-saveable",
            title = "remember vs rememberSaveable",
            summary = "qty do cart: slot state vs sobrevivência a config-change / process death",
            content = { RememberSaveableScreen() },
        ),
        Topic(
            id = "mutable-state",
            title = "mutableStateOf vs mutableIntStateOf",
            summary = "qty do cart: State boxed vs SnapshotMutable*State primitivo",
            content = { MutableStateScreen() },
        ),
        Topic(
            id = "recomposition-triggers",
            title = "recomposition triggers",
            summary = "quais reads se inscrevem e quais writes agendam trabalho",
            content = { RecompositionTriggersScreen() },
        ),
        Topic(
            id = "derived-state",
            title = "derivedStateOf",
            summary = "subtotal / free-shipping do cart: derive sem recompor a cada source",
            content = { DerivedStateScreen() },
        ),
        Topic(
            id = "effects",
            title = "LaunchedEffect vs DisposableEffect",
            summary = "load do PDP + cleanup ao sair: coroutine effects vs onDispose",
            content = { EffectsScreen() },
        ),
        Topic(
            id = "side-effect",
            title = "SideEffect vs rememberUpdatedState",
            summary = "sync de analytics do PDP + product id atual em um effect de longa vida",
            content = { SideEffectScreen() },
        ),
        Topic(
            id = "coroutine-scope",
            title = "rememberCoroutineScope",
            summary = "snackbar de add-to-cart a partir do click scope, cancelado ao sair",
            content = { RememberCoroutineScopeScreen() },
        ),
        Topic(
            id = "snapshot-flow",
            title = "snapshotFlow",
            summary = "ponte de Compose state reads para um Flow",
            content = { SnapshotFlowScreen() },
        ),
        Topic(
            id = "composition-local",
            title = "CompositionLocal",
            summary = "valores ambient implícitos e quando providers recompoem consumers",
            content = { CompositionLocalScreen() },
        ),
        Topic(
            id = "modifier-order",
            title = "Modifier order",
            summary = "cadeia measure/layout/draw e por que a ordem muda o comportamento",
            content = { ModifierOrderScreen() },
        ),
        Topic(
            id = "intrinsics",
            title = "intrinsic measurements",
            summary = "min/max width/height sem um measure pass completo",
            content = { IntrinsicsScreen() },
        ),
        Topic(
            id = "lazy-keys",
            title = "LazyColumn keys & contentType",
            summary = "headers + products do catalog: identity, recycling, scroll restoration",
            content = { LazyKeysScreen() },
        ),
        Topic(
            id = "item-animations",
            title = "item animations",
            summary = "básicos de animateItem / LazyList item placement animation",
            content = { ItemAnimationsScreen() },
        ),
        Topic(
            id = "state-hoisting",
            title = "state hoisting",
            summary = "cart possui qty; ProductQtyRow stateless (state down, events up)",
            content = { StateHoistingScreen() },
        ),
        Topic(
            id = "stateful-stateless",
            title = "stateless vs stateful composables",
            summary = "design de API para UI reutilizável",
            content = { StatefulStatelessScreen() },
        ),
        Topic(
            id = "stability",
            title = "stability & skippability",
            summary = "@Stable / @Immutable e quando o Compose faz skip",
            content = { StabilityScreen() },
        ),
        Topic(
            id = "composable-vs-regular",
            title = "@Composable vs regular functions",
            summary = "call sites, restart groups e slot table",
            content = { ComposableVsRegularScreen() },
        ),
        Topic(
            id = "phases",
            title = "phases of Compose",
            summary = "composition, layout, drawing (e quando cada um roda)",
            content = { PhasesScreen() },
        ),
        Topic(
            id = "recomposition-scope",
            title = "recomposition scope",
            summary = "menor restartable group que foi invalidado",
            content = { RecompositionScopeScreen() },
        ),
        Topic(
            id = "composition-keys",
            title = "keys in composition",
            summary = "key() para identity quando a estrutura da tree muda",
            content = { CompositionKeysScreen() },
        ),
        Topic(
            id = "subcompose-layout",
            title = "SubcomposeLayout",
            summary = "measure children depois de usar constraints/size deles",
            content = { SubcomposeLayoutScreen() },
        ),
        Topic(
            id = "graphics-layer",
            title = "graphicsLayer & drawWithContent",
            summary = "transform/clip sem layout extra",
            content = { GraphicsLayerScreen() },
        ),
        Topic(
            id = "gestures",
            title = "PointerInput & gestures",
            summary = "detectTapGestures, drag e gesture arena",
            content = { GesturesScreen() },
        ),
        Topic(
            id = "focus-ime",
            title = "focus & soft keyboard",
            summary = "FocusRequester, ImeAction, WindowInsets",
            content = { FocusImeScreen() },
        ),
        Topic(
            id = "window-insets",
            title = "WindowInsets / edge-to-edge",
            summary = "consumir system bars em Scaffold e layouts custom",
            content = { WindowInsetsScreen() },
        ),
        Topic(
            id = "material3",
            title = "Material 3 theming",
            summary = "ColorScheme, Typography e dynamic color",
            content = { Material3ThemingScreen() },
        ),
        Topic(
            id = "navigation",
            title = "Navigation Compose",
            summary = "catalog → product detail → cart: NavHost, routes, back stack",
            content = { NavigationComposeScreen() },
        ),
        Topic(
            id = "viewmodel",
            title = "ViewModel + Compose",
            summary = "PDP ViewModel: UiState load/ready + collectAsStateWithLifecycle",
            content = { ViewModelComposeScreen() },
        ),
        Topic(
            id = "udf",
            title = "UDF with Compose",
            summary = "cart UiState, events add/remove, Channel snackbar “Added …”",
            content = { UdfScreen() },
        ),
        Topic(
            id = "testing",
            title = "testing Compose",
            summary = "createComposeRule, semantics, waitForIdle, actions",
            content = { TestingComposeScreen() },
        ),
    )

    fun find(id: String): Topic? = all.find { it.id == id }
}
