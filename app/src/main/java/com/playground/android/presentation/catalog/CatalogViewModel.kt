package com.playground.android.presentation.catalog

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.playground.android.domain.interactor.CartInteractor
import com.playground.android.domain.interactor.GetCatalogInteractor
import com.playground.android.domain.interactor.LoginInteractor
import com.playground.android.domain.model.Product
import com.playground.android.domain.model.UserSession
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

sealed interface CatalogUiState {
    data object Loading : CatalogUiState
    data class Ready(
        val products: List<Product>,
        val cartCount: Int,
        val session: UserSession?,
    ) : CatalogUiState

    data class Error(val message: String) : CatalogUiState
}

private data class CatalogSource(
    val products: List<Product>? = null,
    val error: String? = null,
    val loading: Boolean = true,
)

class CatalogViewModel(
    private val getCatalog: GetCatalogInteractor,
    cartInteractor: CartInteractor,
    loginInteractor: LoginInteractor,
) : ViewModel() {

    private val source = MutableStateFlow(CatalogSource())

    val state: StateFlow<CatalogUiState> = combine(
        source,
        cartInteractor.cart,
        loginInteractor.session,
    ) { src, cart, session ->
        when {
            src.loading && src.products == null -> CatalogUiState.Loading
            src.error != null && src.products == null -> CatalogUiState.Error(src.error)
            src.products != null -> CatalogUiState.Ready(
                products = src.products,
                cartCount = cart.sumOf { it.quantity },
                session = session,
            )
            else -> CatalogUiState.Loading
        }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = CatalogUiState.Loading,
    )

    init {
        refresh()
    }

    fun refresh() {
        viewModelScope.launch {
            source.update { it.copy(loading = true, error = null) }
            getCatalog()
                .onSuccess { products ->
                    source.update {
                        it.copy(products = products, loading = false, error = null)
                    }
                }
                .onFailure { error ->
                    source.update {
                        it.copy(
                            loading = false,
                            error = error.message ?: "Falha ao carregar catálogo",
                        )
                    }
                }
        }
    }
}
