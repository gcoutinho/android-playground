package com.playground.android.topics.udf

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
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
import com.playground.android.topics.common.commerce.CartLine
import com.playground.android.topics.common.commerce.formatCents
import com.playground.android.topics.common.commerce.sampleProducts
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * Ponto de entrevista — Unidirectional Data Flow:
 * - UiState StateFlow: state durável da screen.
 * - Events da UI → métodos do ViewModel.
 * - One-shot effects (Channel / SharedFlow): snackbars, navigation — não ficam no UiState,
 *   ou replayariam de forma errada após rotação.
 *
 * Analogia de commerce: cart screen — lines no UiState; “Added …” via Channel.
 */
data class CartUiState(
    val lines: List<CartLine> = emptyList(),
) {
    val itemCount: Int get() = lines.sumOf { it.quantity }
    val subtotalCents: Int get() = lines.sumOf { it.lineTotalCents }
}

sealed interface CartEffect {
    data class Toast(val message: String) : CartEffect
}

class CartViewModel : ViewModel() {
    private val _state = MutableStateFlow(CartUiState())
    val state: StateFlow<CartUiState> = _state.asStateFlow()

    private val _effects = Channel<CartEffect>(Channel.BUFFERED)
    val effects = _effects.receiveAsFlow()

    fun onAdd(productId: String) {
        val product = sampleProducts.find { it.id == productId } ?: return
        _state.update { current ->
            val existing = current.lines.find { it.product.id == productId }
            val lines = if (existing != null) {
                current.lines.map {
                    if (it.product.id == productId) it.copy(quantity = it.quantity + 1) else it
                }
            } else {
                current.lines + CartLine(product, quantity = 1)
            }
            current.copy(lines = lines)
        }
        viewModelScope.launch {
            _effects.send(CartEffect.Toast("Added ${product.name}"))
        }
    }

    fun onRemove(productId: String) {
        _state.update { current ->
            current.copy(lines = current.lines.filterNot { it.product.id == productId })
        }
    }
}

@Composable
fun UdfScreen(vm: CartViewModel = viewModel()) {
    val state by vm.state.collectAsStateWithLifecycle()
    val snackbar = remember { SnackbarHostState() }

    LaunchedEffect(vm) {
        vm.effects.collect { effect ->
            when (effect) {
                is CartEffect.Toast -> snackbar.showSnackbar(effect.message)
            }
        }
    }

    TopicDemoScaffold(
        description = "Cart UiState dirige a lista de lines e o subtotal. Add/Remove são " +
            "events do ViewModel. “Added …” chega via Channel one-shot effect — não fica " +
            "no UiState — então não dispara de novo após rotação.",
    ) {
        Text(
            "items=${state.itemCount} · subtotal=${state.subtotalCents.formatCents()}",
            style = MaterialTheme.typography.titleLarge,
        )
        if (state.lines.isEmpty()) {
            Text("Cart is empty", style = MaterialTheme.typography.bodyLarge)
        } else {
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                state.lines.forEach { line ->
                    Text(
                        "${line.product.name} × ${line.quantity} · " +
                            line.lineTotalCents.formatCents(),
                        style = MaterialTheme.typography.bodyLarge,
                    )
                }
            }
        }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            val first = sampleProducts[0]
            val second = sampleProducts[2]
            Button(onClick = { vm.onAdd(first.id) }) {
                Text("Add ${first.name}")
            }
            Button(onClick = { vm.onAdd(second.id) }) {
                Text("Add ${second.name}")
            }
        }
        if (state.lines.isNotEmpty()) {
            Button(onClick = { vm.onRemove(state.lines.first().product.id) }) {
                Text("Remove first line")
            }
        }
        SnackbarHost(hostState = snackbar)
    }
}
