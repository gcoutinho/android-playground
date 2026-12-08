package com.playground.android.presentation.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.playground.android.data.api.FakeShopApi
import com.playground.android.domain.interactor.LoginInteractor
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/** UDF: UiState durável + Channel one-shot para navigation. */
data class LoginUiState(
    val email: String = FakeShopApi.DEMO_EMAIL,
    val password: String = FakeShopApi.DEMO_PASSWORD,
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
)

sealed interface LoginEffect {
    data object NavigateToCatalog : LoginEffect
}

class LoginViewModel(
    private val loginInteractor: LoginInteractor,
) : ViewModel() {

    private val _state = MutableStateFlow(LoginUiState())
    val state: StateFlow<LoginUiState> = _state.asStateFlow()

    private val _effects = Channel<LoginEffect>(Channel.BUFFERED)
    val effects = _effects.receiveAsFlow()

    init {
        if (loginInteractor.currentSession() != null) {
            viewModelScope.launch { _effects.send(LoginEffect.NavigateToCatalog) }
        }
    }

    fun onEmailChange(value: String) {
        _state.update { it.copy(email = value, errorMessage = null) }
    }

    fun onPasswordChange(value: String) {
        _state.update { it.copy(password = value, errorMessage = null) }
    }

    fun onSubmit() {
        val current = _state.value
        if (current.isLoading) return
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true, errorMessage = null) }
            loginInteractor.login(current.email, current.password)
                .onSuccess {
                    _state.update { it.copy(isLoading = false) }
                    _effects.send(LoginEffect.NavigateToCatalog)
                }
                .onFailure { error ->
                    _state.update {
                        it.copy(
                            isLoading = false,
                            errorMessage = error.message ?: "Falha no login",
                        )
                    }
                }
        }
    }
}
