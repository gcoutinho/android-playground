package com.playground.android.presentation.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.playground.android.domain.interactor.CartInteractor
import com.playground.android.domain.interactor.GetProductInteractor
import com.playground.android.domain.model.Product
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

sealed interface ProductDetailUiState {
    data object Loading : ProductDetailUiState
    data class Ready(
        val product: Product,
        val qty: Int = 1,
        val adding: Boolean = false,
    ) : ProductDetailUiState

    data class Error(val message: String) : ProductDetailUiState
}

sealed interface ProductDetailEffect {
    data class Added(val productName: String) : ProductDetailEffect
}

class ProductDetailViewModel(
    private val productId: String,
    private val getProduct: GetProductInteractor,
    private val cart: CartInteractor,
) : ViewModel() {

    private val _state = MutableStateFlow<ProductDetailUiState>(ProductDetailUiState.Loading)
    val state: StateFlow<ProductDetailUiState> = _state.asStateFlow()

    private val _effects = Channel<ProductDetailEffect>(Channel.BUFFERED)
    val effects = _effects.receiveAsFlow()

    init {
        load()
    }

    fun load() {
        viewModelScope.launch {
            _state.value = ProductDetailUiState.Loading
            getProduct(productId)
                .onSuccess { product ->
                    _state.value = ProductDetailUiState.Ready(product = product)
                }
                .onFailure { error ->
                    _state.value = ProductDetailUiState.Error(
                        error.message ?: "Falha ao carregar produto",
                    )
                }
        }
    }

    fun onIncQty() {
        _state.update { current ->
            (current as? ProductDetailUiState.Ready)?.copy(qty = current.qty + 1) ?: current
        }
    }

    fun onDecQty() {
        _state.update { current ->
            val ready = current as? ProductDetailUiState.Ready ?: return@update current
            ready.copy(qty = (ready.qty - 1).coerceAtLeast(1))
        }
    }

    fun onAddToCart() {
        val ready = _state.value as? ProductDetailUiState.Ready ?: return
        if (ready.adding) return
        viewModelScope.launch {
            _state.update {
                (it as? ProductDetailUiState.Ready)?.copy(adding = true) ?: it
            }
            cart.addToCart(ready.product.id, ready.qty)
                .onSuccess { product ->
                    _effects.send(ProductDetailEffect.Added(product.name))
                }
            _state.update {
                (it as? ProductDetailUiState.Ready)?.copy(adding = false) ?: it
            }
        }
    }
}
