package com.playground.android.data.repository

import com.playground.android.data.api.FakeShopApi
import com.playground.android.data.local.ShopPreferences
import com.playground.android.domain.model.UserSession
import com.playground.android.domain.repository.AuthRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class AuthRepositoryImpl(
    private val api: FakeShopApi,
    private val prefs: ShopPreferences,
) : AuthRepository {

    private val _session = MutableStateFlow(prefs.readSession())
    override val session: Flow<UserSession?> = _session.asStateFlow()

    override suspend fun login(email: String, password: String): Result<UserSession> =
        runCatching {
            api.login(email, password).also { loggedIn ->
                prefs.writeSession(loggedIn)
                _session.value = loggedIn
            }
        }

    override suspend fun logout() {
        prefs.writeSession(null)
        _session.value = null
    }

    override fun currentSession(): UserSession? = _session.value
}
