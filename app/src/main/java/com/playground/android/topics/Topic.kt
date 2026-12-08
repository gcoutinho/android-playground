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
 * Registry entry for a playground sample.
 *
 * Pattern for new topics:
 * 1. Package under `com.playground.android.topics.<name>`
 * 2. Screen composable
 * 3. One entry in [Topics]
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
            summary = "cart qty: slot state vs config-change / process survival",
            content = { RememberSaveableScreen() },
        ),
        Topic(
            id = "mutable-state",
            title = "mutableStateOf vs mutableIntStateOf",
            summary = "cart qty: boxed State vs primitive SnapshotMutable*State",
            content = { MutableStateScreen() },
        ),
        Topic(
            id = "recomposition-triggers",
            title = "recomposition triggers",
            summary = "what reads subscribe and what writes schedule work",
            content = { RecompositionTriggersScreen() },
        ),
        Topic(
            id = "derived-state",
            title = "derivedStateOf",
            summary = "cart subtotal / free-shipping: derive without every-source recomposes",
            content = { DerivedStateScreen() },
        ),
        Topic(
            id = "effects",
            title = "LaunchedEffect vs DisposableEffect",
            summary = "PDP load + leave cleanup: coroutine effects vs onDispose",
            content = { EffectsScreen() },
        ),
        Topic(
            id = "side-effect",
            title = "SideEffect vs rememberUpdatedState",
            summary = "PDP analytics sync + latest product id in a long-lived effect",
            content = { SideEffectScreen() },
        ),
        Topic(
            id = "coroutine-scope",
            title = "rememberCoroutineScope",
            summary = "add-to-cart snackbar from click scope, cancelled on leave",
            content = { RememberCoroutineScopeScreen() },
        ),
        Topic(
            id = "snapshot-flow",
            title = "snapshotFlow",
            summary = "bridge Compose state reads into a Flow",
            content = { SnapshotFlowScreen() },
        ),
        Topic(
            id = "composition-local",
            title = "CompositionLocal",
            summary = "implicit ambient values and when providers recompose consumers",
            content = { CompositionLocalScreen() },
        ),
        Topic(
            id = "modifier-order",
            title = "Modifier order",
            summary = "measure/layout/draw chain and why order changes behavior",
            content = { ModifierOrderScreen() },
        ),
        Topic(
            id = "intrinsics",
            title = "intrinsic measurements",
            summary = "min/max width/height without a full measure pass",
            content = { IntrinsicsScreen() },
        ),
        Topic(
            id = "lazy-keys",
            title = "LazyColumn keys & contentType",
            summary = "catalog headers + products: identity, recycling, scroll restoration",
            content = { LazyKeysScreen() },
        ),
        Topic(
            id = "item-animations",
            title = "item animations",
            summary = "animateItem / LazyList item placement animation basics",
            content = { ItemAnimationsScreen() },
        ),
        Topic(
            id = "state-hoisting",
            title = "state hoisting",
            summary = "cart owns qty; stateless ProductQtyRow (state down, events up)",
            content = { StateHoistingScreen() },
        ),
        Topic(
            id = "stateful-stateless",
            title = "stateless vs stateful composables",
            summary = "API design for reusable UI",
            content = { StatefulStatelessScreen() },
        ),
        Topic(
            id = "stability",
            title = "stability & skippability",
            summary = "@Stable / @Immutable and when Compose skips",
            content = { StabilityScreen() },
        ),
        Topic(
            id = "composable-vs-regular",
            title = "@Composable vs regular functions",
            summary = "call sites, restart groups, and slot table",
            content = { ComposableVsRegularScreen() },
        ),
        Topic(
            id = "phases",
            title = "phases of Compose",
            summary = "composition, layout, drawing (and when each runs)",
            content = { PhasesScreen() },
        ),
        Topic(
            id = "recomposition-scope",
            title = "recomposition scope",
            summary = "smallest restartable group that invalidated",
            content = { RecompositionScopeScreen() },
        ),
        Topic(
            id = "composition-keys",
            title = "keys in composition",
            summary = "key() for identity when the tree structure changes",
            content = { CompositionKeysScreen() },
        ),
        Topic(
            id = "subcompose-layout",
            title = "SubcomposeLayout",
            summary = "measure children after using their constraints/size",
            content = { SubcomposeLayoutScreen() },
        ),
        Topic(
            id = "graphics-layer",
            title = "graphicsLayer & drawWithContent",
            summary = "transform/clip without extra layout",
            content = { GraphicsLayerScreen() },
        ),
        Topic(
            id = "gestures",
            title = "PointerInput & gestures",
            summary = "detectTapGestures, drag, and gesture arena",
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
            summary = "consuming system bars in Scaffold and custom layouts",
            content = { WindowInsetsScreen() },
        ),
        Topic(
            id = "material3",
            title = "Material 3 theming",
            summary = "ColorScheme, Typography, and dynamic color",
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
            summary = "PDP ViewModel: load/ready UiState + collectAsStateWithLifecycle",
            content = { ViewModelComposeScreen() },
        ),
        Topic(
            id = "udf",
            title = "UDF with Compose",
            summary = "cart UiState, add/remove events, Channel “Added …” snackbar",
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
