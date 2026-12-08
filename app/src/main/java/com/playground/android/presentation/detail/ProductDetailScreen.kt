package com.playground.android.presentation.detail

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.playground.android.domain.model.formatCents
import com.playground.android.domain.model.formatPrice
import com.playground.android.presentation.common.LocalAppContainer
import com.playground.android.presentation.components.ProductQtyRow

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductDetailScreen(
    productId: String,
    onBack: () -> Unit,
    onGoToCart: () -> Unit,
) {
    val container = LocalAppContainer.current
    val vm: ProductDetailViewModel = viewModel(
        key = productId,
        factory = container.productDetailFactory(productId),
    )
    val state by vm.state.collectAsStateWithLifecycle()
    val snackbar = remember { SnackbarHostState() }

    // rememberUpdatedState: captura o productId mais recente dentro de effects de longa vida.
    val currentProductId by rememberUpdatedState(productId)
    var analyticsSync by remember { mutableStateOf("") }

    // SideEffect: sync fora do Compose a cada recomposição bem-sucedida (ex.: analytics screen view).
    SideEffect {
        analyticsSync = "analytics sync → pdp:$currentProductId"
    }

    // DisposableEffect: cleanup ao sair do PDP / trocar productId.
    DisposableEffect(productId) {
        onDispose {
            // leave PDP — liberaria listeners / stop video / etc.
        }
    }

    LaunchedEffect(vm) {
        vm.effects.collect { effect ->
            when (effect) {
                is ProductDetailEffect.Added -> {
                    snackbar.showSnackbar("Adicionado: ${effect.productName}")
                }
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Detalhe") },
                navigationIcon = {
                    TextButton(onClick = onBack) { Text("Voltar") }
                },
                actions = {
                    TextButton(onClick = onGoToCart) { Text("Carrinho") }
                },
            )
        },
        snackbarHost = { SnackbarHost(snackbar) },
    ) { innerPadding ->
        Box(
            Modifier
                .fillMaxSize()
                .padding(innerPadding),
        ) {
            when (val s = state) {
                ProductDetailUiState.Loading -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center,
                    ) {
                        CircularProgressIndicator()
                    }
                }
                is ProductDetailUiState.Error -> {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(24.dp),
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally,
                    ) {
                        Text(s.message)
                        TextButton(onClick = vm::load) { Text("Recarregar") }
                    }
                }
                is ProductDetailUiState.Ready -> {
                    // Recomposition scope: só este branch Ready relê qty; Loading/Error não.
                    val lineTotalCents = s.product.priceCents * s.qty
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(24.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        Text(s.product.name, style = MaterialTheme.typography.headlineSmall)
                        Text(
                            s.product.category,
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.primary,
                        )
                        Text(s.product.formatPrice(), style = MaterialTheme.typography.titleLarge)
                        Text(
                            s.product.description,
                            style = MaterialTheme.typography.bodyLarge,
                        )
                        Spacer(Modifier.height(8.dp))
                        Text("Quantidade", style = MaterialTheme.typography.titleSmall)
                        ProductQtyRow(
                            qty = s.qty,
                            onInc = vm::onIncQty,
                            onDec = vm::onDecQty,
                        )
                        Text(
                            "Subtotal linha: ${lineTotalCents.formatCents()}",
                            style = MaterialTheme.typography.bodyMedium,
                        )
                        Spacer(Modifier.height(8.dp))
                        Button(
                            onClick = vm::onAddToCart,
                            enabled = !s.adding,
                            modifier = Modifier.fillMaxWidth(),
                        ) {
                            Text(if (s.adding) "Adicionando…" else "Adicionar ao carrinho")
                        }
                        Text(
                            analyticsSync,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }
            }
        }
    }
}
