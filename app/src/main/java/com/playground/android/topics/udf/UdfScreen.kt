package com.playground.android.topics.udf

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import com.playground.android.topics.common.TopicDemoScaffold
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * Interview point — Unidirectional Data Flow:
 * - UiState StateFlow: durable screen state.
 * - Events from UI → ViewModel methods.
 * - One-shot effects (Channel / SharedFlow): snackbars, navigation — not in UiState,
 *   or they replay incorrectly after rotation.
 */
data class UdfUiState(val count: Int = 0, val loading: Boolean = false)

sealed interface UdfEffect {
    data class Toast(val message: String) : UdfEffect
}

class UdfViewModel : ViewModel() {
    private val _state = MutableStateFlow(UdfUiState())
    val state: StateFlow<UdfUiState> = _state.asStateFlow()

    private val _effects = Channel<UdfEffect>(Channel.BUFFERED)
    val effects = _effects.receiveAsFlow()

    fun onInc() {
        _state.update { it.copy(count = it.count + 1) }
        viewModelScope.launch {
            _effects.send(UdfEffect.Toast("Incremented"))
        }
    }
}

@Composable
fun UdfScreen(vm: UdfViewModel = viewModel()) {
    val state by vm.state.collectAsStateWithLifecycle()
    val snackbar = remember { SnackbarHostState() }

    LaunchedEffect(vm) {
        vm.effects.collect { effect ->
            when (effect) {
                is UdfEffect.Toast -> snackbar.showSnackbar(effect.message)
            }
        }
    }

    TopicDemoScaffold(
        description = "UiState drives the Text. Clicks become ViewModel events. " +
            "Snackbars arrive via a Channel one-shot effect — not stored in UiState — " +
            "so they do not re-fire after rotation.",
    ) {
        Text(
            "count=${state.count} loading=${state.loading}",
            style = MaterialTheme.typography.titleLarge,
        )
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(onClick = vm::onInc) { Text("Inc + toast") }
        }
        SnackbarHost(hostState = snackbar)
    }
}
