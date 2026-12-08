package com.playground.android.presentation.cart

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.playground.android.domain.model.CartLine
import com.playground.android.domain.model.formatCents
import com.playground.android.domain.model.formatPrice
import com.playground.android.presentation.common.LocalAppContainer
import com.playground.android.presentation.components.ProductQtyRow
import kotlin.math.roundToInt

private const val FreeShippingThresholdCents = 5_000

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CartScreen(
    onBack: () -> Unit,
    onCheckout: () -> Unit,
    vm: CartViewModel = viewModel(factory = LocalAppContainer.current.viewModelFactory),
) {
    // Sem `by`: mantém State para derivedStateOf ler .value e só invalidar no threshold.
    val uiState = vm.state.collectAsStateWithLifecycle()
    val state = uiState.value

    // derivedStateOf: free-shipping só invalida quando o boolean vira (threshold).
    val qualifiesForFreeShipping by remember {
        derivedStateOf { uiState.value.subtotalCents >= FreeShippingThresholdCents }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Carrinho (${state.itemCount})") },
                navigationIcon = {
                    TextButton(onClick = onBack) { Text("Voltar") }
                },
            )
        },
        bottomBar = {
            if (state.lines.isNotEmpty()) {
                Column(
                    Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Text(
                        "Subtotal: ${state.subtotalCents.formatCents()}",
                        style = MaterialTheme.typography.titleMedium,
                    )
                    Text(
                        if (qualifiesForFreeShipping) {
                            "✓ Frete grátis liberado"
                        } else {
                            "Faltam ${(FreeShippingThresholdCents - state.subtotalCents).formatCents()} para frete grátis"
                        },
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    Button(
                        onClick = onCheckout,
                        modifier = Modifier.fillMaxWidth(),
                    ) { Text("Ir para checkout") }
                }
            }
        },
    ) { innerPadding ->
        if (state.lines.isEmpty()) {
            Box(
                Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                contentAlignment = Alignment.Center,
            ) {
                Text("Carrinho vazio", style = MaterialTheme.typography.titleMedium)
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                contentPadding = PaddingValues(bottom = 8.dp),
            ) {
                items(
                    items = state.lines,
                    key = { it.product.id },
                ) { line ->
                    // key() na composition: identity estável se a estrutura da tree mudar.
                    key(line.product.id) {
                        AnimatedVisibility(
                            visible = true,
                            exit = fadeOut() + shrinkVertically(),
                        ) {
                            SwipeToRemoveCartLine(
                                line = line,
                                onInc = { vm.onInc(line.product.id) },
                                onDec = { vm.onDec(line.product.id) },
                                onRemove = { vm.onRemove(line.product.id) },
                            )
                        }
                    }
                    HorizontalDivider()
                }
            }
        }
    }
}

/**
 * PointerInput & gestures — swipe horizontal para remover.
 * Offset local com mutableFloatStateOf (primitivo, sem boxing).
 */
@Composable
private fun SwipeToRemoveCartLine(
    line: CartLine,
    onInc: () -> Unit,
    onDec: () -> Unit,
    onRemove: () -> Unit,
) {
    var offsetX by remember { mutableFloatStateOf(0f) }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .offset { IntOffset(offsetX.roundToInt(), 0) }
            .pointerInput(line.product.id) {
                detectHorizontalDragGestures(
                    onDragEnd = {
                        if (offsetX < -180f) onRemove()
                        offsetX = 0f
                    },
                    onHorizontalDrag = { _, dragAmount ->
                        offsetX = (offsetX + dragAmount).coerceAtMost(0f)
                    },
                )
            }
            .padding(horizontal = 16.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(Modifier.weight(1f)) {
            Column {
                Text(line.product.name, style = MaterialTheme.typography.titleMedium)
                Text(
                    "${line.product.formatPrice()} · linha ${line.lineTotalCents.formatCents()}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                Text(
                    "← swipe para remover",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.outline,
                )
            }
        }
        ProductQtyRow(qty = line.quantity, onInc = onInc, onDec = onDec)
    }
}
