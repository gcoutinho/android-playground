package com.playground.android.presentation.catalog

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.playground.android.domain.model.Product
import com.playground.android.domain.model.formatPrice
import com.playground.android.presentation.common.LocalAppContainer
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.launch

private sealed interface CatalogRow {
    data class Header(val category: String) : CatalogRow
    data class ProductRow(val product: Product) : CatalogRow
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CatalogScreen(
    onProductClick: (String) -> Unit,
    onCartClick: () -> Unit,
    onLogout: () -> Unit,
    vm: CatalogViewModel = viewModel(factory = LocalAppContainer.current.viewModelFactory),
) {
    val state by vm.state.collectAsStateWithLifecycle()
    val listState = rememberLazyListState()

    // snapshotFlow: ponte Compose state → Flow (scroll near end → poderia triggar pagination).
    val onNearEnd by rememberUpdatedState(newValue = { /* hook para infinite scroll */ })
    LaunchedEffect(listState) {
        snapshotFlow {
            val info = listState.layoutInfo
            val last = info.visibleItemsInfo.lastOrNull()?.index ?: 0
            val total = info.totalItemsCount
            total > 0 && last >= total - 2
        }
            .distinctUntilChanged()
            .filter { it }
            .collect { onNearEnd() }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    val title = when (val s = state) {
                        is CatalogUiState.Ready -> "Olá, ${s.session?.displayName ?: "shopper"}"
                        else -> "Catálogo"
                    }
                    Text(title)
                },
                actions = {
                    val cartCount = (state as? CatalogUiState.Ready)?.cartCount ?: 0
                    // graphicsLayer: pulse leve no badge quando cartCount muda.
                    val scale = remember { Animatable(1f) }
                    LaunchedEffect(cartCount) {
                        if (cartCount > 0) {
                            scale.snapTo(1f)
                            scale.animateTo(1.25f, tween(120))
                            scale.animateTo(1f, tween(120))
                        }
                    }
                    IconButton(onClick = onCartClick) {
                        BadgedBox(
                            badge = {
                                if (cartCount > 0) {
                                    Badge(
                                        modifier = Modifier.graphicsLayer {
                                            scaleX = scale.value
                                            scaleY = scale.value
                                        },
                                    ) { Text("$cartCount") }
                                }
                            },
                        ) {
                            Text("🛒", style = MaterialTheme.typography.titleLarge)
                        }
                    }
                    TextButton(onClick = onLogout) { Text("Sair") }
                },
            )
        },
    ) { innerPadding ->
        when (val s = state) {
            CatalogUiState.Loading -> {
                Box(
                    Modifier
                        .fillMaxSize()
                        .padding(innerPadding),
                    contentAlignment = Alignment.Center,
                ) { CircularProgressIndicator() }
            }
            is CatalogUiState.Error -> {
                Column(
                    Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                        .padding(24.dp),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Text(s.message)
                    TextButton(onClick = vm::refresh) { Text("Tentar de novo") }
                }
            }
            is CatalogUiState.Ready -> {
                val rows = remember(s.products) {
                    s.products
                        .groupBy { it.category }
                        .flatMap { (category, products) ->
                            listOf(CatalogRow.Header(category)) +
                                products.map { CatalogRow.ProductRow(it) }
                        }
                }
                // derivedStateOf: só invalida quando o boolean muda (não a cada scroll pixel).
                val showJumpToTop by remember {
                    derivedStateOf { listState.firstVisibleItemIndex > 3 }
                }
                // rememberCoroutineScope: launch a partir do click, cancelado ao sair da composition.
                val scope = rememberCoroutineScope()

                Box(Modifier.padding(innerPadding)) {
                    LazyColumn(
                        state = listState,
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(bottom = 72.dp),
                    ) {
                        // LazyColumn keys & contentType — identity + recycling pools.
                        items(
                            items = rows,
                            key = {
                                when (it) {
                                    is CatalogRow.Header -> "header-${it.category}"
                                    is CatalogRow.ProductRow -> it.product.id
                                }
                            },
                            contentType = {
                                when (it) {
                                    is CatalogRow.Header -> "header"
                                    is CatalogRow.ProductRow -> "product"
                                }
                            },
                        ) { row ->
                            when (row) {
                                is CatalogRow.Header -> {
                                    Text(
                                        text = row.category,
                                        style = MaterialTheme.typography.titleMedium,
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(horizontal = 16.dp, vertical = 12.dp),
                                    )
                                }
                                is CatalogRow.ProductRow -> {
                                    ProductListItem(
                                        product = row.product,
                                        onClick = { onProductClick(row.product.id) },
                                    )
                                    HorizontalDivider()
                                }
                            }
                        }
                    }
                    if (showJumpToTop) {
                        TextButton(
                            onClick = {
                                scope.launch { listState.animateScrollToItem(0) }
                            },
                            modifier = Modifier
                                .align(Alignment.BottomCenter)
                                .padding(16.dp),
                        ) {
                            Text("↑ Topo")
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ProductListItem(
    product: Product,
    onClick: () -> Unit,
) {
    // Modifier order: padding depois do clickable = área de toque inclui o padding visual.
    Row(
        Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 14.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Column(Modifier.weight(1f)) {
            Text(product.name, style = MaterialTheme.typography.titleMedium)
            Text(
                product.description,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
            )
        }
        Text(product.formatPrice(), style = MaterialTheme.typography.titleSmall)
    }
}
