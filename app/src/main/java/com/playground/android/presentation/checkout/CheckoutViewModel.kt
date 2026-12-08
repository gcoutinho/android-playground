package com.playground.android.presentation.checkout

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.playground.android.domain.interactor.CartInteractor
import com.playground.android.domain.interactor.CheckoutInteractor
import com.playground.android.domain.interactor.LoginInteractor
import com.playground.android.domain.model.CartLine
import com.playground.android.domain.model.UserSession
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class CheckoutUiState(
    val session: UserSession? = null,
    val lines: List<CartLine> = emptyList(),
    val note: String = "",
    val isSubmitting: Boolean = false,
    val errorMessage: String? = null,
) {
    val totalCents: Int get() = lines.sumOf { it.lineTotalCents }
}

sealed interface CheckoutEffect {
    data class OrderPlaced(val orderId: String) : CheckoutEffect
}

class CheckoutViewModel(
    cartInteractor: CartInteractor,
    private val checkoutInteractor: CheckoutInteractor,
    loginInteractor: LoginInteractor,
) : ViewModel() {

    private val form = MutableStateFlow(CheckoutForm())

    val state: StateFlow<CheckoutUiState> = combine(
        cartInteractor.cart,
        loginInteractor.session,
        form,
    ) { lines, session, f ->
        CheckoutUiState(
            session = session,
            lines = lines,
            note = f.note,
            isSubmitting = f.isSubmitting,
            errorMessage = f.errorMessage,
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = CheckoutUiState(),
    )

    private val _effects = Channel<CheckoutEffect>(Channel.BUFFERED)
    val effects = _effects.receiveAsFlow()

    fun onNoteChange(value: String) {
        form.update { it.copy(note = value, errorMessage = null) }
    }

    fun onPlaceOrder() {
        if (form.value.isSubmitting) return
        viewModelScope.launch {
            form.update { it.copy(isSubmitting = true, errorMessage = null) }
            checkoutInteractor.checkout()
                .onSuccess { order ->
                    form.update { it.copy(isSubmitting = false) }
                    _effects.send(CheckoutEffect.OrderPlaced(order.id))
                }
                .onFailure { error ->
                    form.update {
                        it.copy(
                            isSubmitting = false,
                            errorMessage = error.message ?: "Falha no checkout",
                        )
                    }
                }
        }
    }

    private data class CheckoutForm(
        val note: String = "",
        val isSubmitting: Boolean = false,
        val errorMessage: String? = null,
    )
}
