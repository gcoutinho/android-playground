package com.playground.android.topics.viewmodel

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import com.playground.android.topics.common.TopicDemoScaffold
import com.playground.android.topics.common.commerce.Product
import com.playground.android.topics.common.commerce.findProduct
import com.playground.android.topics.common.commerce.formatPrice
import com.playground.android.topics.common.commerce.sampleProducts
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/**
 * Ponto de entrevista: viewModel() é scoped ao NavBackStackEntry / Activity / owner
 * e sobrevive a configuration change. collectAsStateWithLifecycle para de coletar quando
 * o Lifecycle fica abaixo de minActiveState (default STARTED) — mais seguro que collectAsState.
 *
 * Analogia de commerce: product detail screen — load → ready UiState no ViewModel.
 */
sealed interface ProductDetailUiState {
    data object Loading : ProductDetailUiState
    data class Ready(val product: Product) : ProductDetailUiState
    data class Error(val message: String) : ProductDetailUiState
}

class ProductDetailViewModel : ViewModel() {
    private val _uiState =
        MutableStateFlow<ProductDetailUiState>(ProductDetailUiState.Loading)
    val uiState: StateFlow<ProductDetailUiState> = _uiState.asStateFlow()

    private var currentId: String = sampleProducts[0].id

    init {
        load(currentId)
    }

    fun load(productId: String) {
        currentId = productId
        viewModelScope.launch {
            _uiState.value = ProductDetailUiState.Loading
            delay(600)
            val product = findProduct(productId)
            _uiState.value = if (product != null) {
                ProductDetailUiState.Ready(product)
            } else {
                ProductDetailUiState.Error("Product not found")
            }
        }
    }

    fun nextProduct() {
        val idx = sampleProducts.indexOfFirst { it.id == currentId }
        val next = sampleProducts[(idx + 1).coerceAtLeast(0) % sampleProducts.size]
        load(next.id)
    }
}

@Composable
fun ViewModelComposeScreen(vm: ProductDetailViewModel = viewModel()) {
    val uiState by vm.uiState.collectAsStateWithLifecycle()

    TopicDemoScaffold(
        description = "O ViewModel de product detail guarda UiState load/ready em um StateFlow. " +
            "viewModel() sobrevive à rotação; a UI coleta com collectAsStateWithLifecycle. " +
            "Gire em Ready: o product permanece sem reload.",
    ) {
        when (val state = uiState) {
            ProductDetailUiState.Loading -> {
                Text("Loading…", style = MaterialTheme.typography.headlineSmall)
            }
            is ProductDetailUiState.Ready -> {
                Text(state.product.name, style = MaterialTheme.typography.headlineSmall)
                Text(
                    state.product.formatPrice(),
                    style = MaterialTheme.typography.titleMedium,
                )
            }
            is ProductDetailUiState.Error -> {
                Text(state.message, style = MaterialTheme.typography.headlineSmall)
            }
        }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(onClick = vm::nextProduct) { Text("Next product") }
            Button(onClick = { vm.load(sampleProducts[0].id) }) { Text("Reload first") }
        }
    }
}
