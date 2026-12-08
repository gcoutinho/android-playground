package com.playground.android.presentation.checkout

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.SubcomposeLayout
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.playground.android.domain.model.formatCents
import com.playground.android.presentation.common.LocalAppContainer

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CheckoutScreen(
    onBack: () -> Unit,
    onOrderPlaced: (String) -> Unit,
    vm: CheckoutViewModel = viewModel(factory = LocalAppContainer.current.viewModelFactory),
) {
    val state by vm.state.collectAsStateWithLifecycle()

    // rememberSaveable: sobrevive a config-change / process death (slot state vs saveable).
    var acceptTerms by rememberSaveable { mutableStateOf(false) }

    LaunchedEffect(vm) {
        vm.effects.collect { effect ->
            when (effect) {
                is CheckoutEffect.OrderPlaced -> onOrderPlaced(effect.orderId)
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Checkout") },
                navigationIcon = {
                    TextButton(onClick = onBack) { Text("Voltar") }
                },
            )
        },
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Text(
                "Entrega para ${state.session?.displayName ?: "—"}",
                style = MaterialTheme.typography.titleMedium,
            )
            Text(
                state.session?.email.orEmpty(),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )

            Spacer(Modifier.height(8.dp))
            Text("Resumo", style = MaterialTheme.typography.titleSmall)

            // IntrinsicSize.Min: row pergunta min intrinsic width dos children sem measure pass completo.
            Column(Modifier.width(IntrinsicSize.Max)) {
                state.lines.forEach { line ->
                    Row(
                        Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                    ) {
                        Text("${line.product.name} × ${line.quantity}")
                        Spacer(Modifier.width(16.dp))
                        Text(line.lineTotalCents.formatCents())
                    }
                }
            }

            Text(
                "Total: ${state.totalCents.formatCents()}",
                style = MaterialTheme.typography.titleLarge,
            )

            OutlinedTextField(
                value = state.note,
                onValueChange = vm::onNoteChange,
                label = { Text("Observação (opcional)") },
                modifier = Modifier.fillMaxWidth(),
                minLines = 2,
            )

            TextButton(onClick = { acceptTerms = !acceptTerms }) {
                Text(termsLabel(acceptTerms))
            }

            state.errorMessage?.let {
                Text(it, color = MaterialTheme.colorScheme.error)
            }

            if (state.isSubmitting) {
                CircularProgressIndicator()
            } else {
                // SubcomposeLayout: mede children e empilha com gap após inspecionar sizes.
                EqualWidthButtons(
                    enabled = acceptTerms && state.lines.isNotEmpty(),
                    onBack = onBack,
                    onPlaceOrder = vm::onPlaceOrder,
                )
            }
        }
    }
}

/** Helper regular (não @Composable) — lógica pura fora da composition / slot table. */
private fun termsLabel(accepted: Boolean): String =
    if (accepted) "☑ Aceito os termos" else "☐ Aceitar termos"

/**
 * SubcomposeLayout — measure children depois de inspecionar constraints/size deles.
 */
@Composable
private fun EqualWidthButtons(
    enabled: Boolean,
    onBack: () -> Unit,
    onPlaceOrder: () -> Unit,
) {
    SubcomposeLayout(modifier = Modifier.fillMaxWidth()) { constraints ->
        val placeOrderPlaceables = subcompose("place") {
            Button(
                onClick = onPlaceOrder,
                enabled = enabled,
                modifier = Modifier.fillMaxWidth(),
            ) { Text("Finalizar pedido") }
        }.map { it.measure(constraints) }

        val backPlaceables = subcompose("back") {
            OutlinedButton(
                onClick = onBack,
                modifier = Modifier.fillMaxWidth(),
            ) { Text("Voltar ao carrinho") }
        }.map { it.measure(constraints) }

        val width = constraints.maxWidth
        val gap = 12.dp.roundToPx()
        val height = placeOrderPlaceables.maxOf { it.height } +
            gap +
            backPlaceables.maxOf { it.height }

        layout(width, height) {
            var y = 0
            placeOrderPlaceables.forEach {
                it.placeRelative(0, y)
                y += it.height + gap
            }
            backPlaceables.forEach { it.placeRelative(0, y) }
        }
    }
}
