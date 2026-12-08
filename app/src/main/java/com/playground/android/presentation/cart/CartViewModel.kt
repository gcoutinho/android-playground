package com.playground.android.presentation.cart

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.playground.android.domain.interactor.CartInteractor
import com.playground.android.domain.model.CartLine
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class CartUiState(
    val lines: List<CartLine> = emptyList(),
) {
    val itemCount: Int get() = lines.sumOf { it.quantity }
    val subtotalCents: Int get() = lines.sumOf { it.lineTotalCents }
}

class CartViewModel(
    private val cartInteractor: CartInteractor,
) : ViewModel() {

    val state: StateFlow<CartUiState> = cartInteractor.cart
        .map { CartUiState(lines = it) }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = CartUiState(),
        )

    fun onInc(productId: String) {
        viewModelScope.launch {
            val qty = cartInteractor.snapshot()
                .find { it.product.id == productId }
                ?.quantity
                ?: return@launch
            cartInteractor.setQuantity(productId, qty + 1)
        }
    }

    fun onDec(productId: String) {
        viewModelScope.launch {
            val qty = cartInteractor.snapshot()
                .find { it.product.id == productId }
                ?.quantity
                ?: return@launch
            cartInteractor.setQuantity(productId, qty - 1)
        }
    }

    fun onRemove(productId: String) {
        viewModelScope.launch { cartInteractor.remove(productId) }
    }
}
