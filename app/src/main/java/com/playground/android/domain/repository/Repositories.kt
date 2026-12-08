package com.playground.android.domain.repository

import com.playground.android.domain.model.CartLine
import com.playground.android.domain.model.Order
import com.playground.android.domain.model.Product
import com.playground.android.domain.model.UserSession
import kotlinx.coroutines.flow.Flow

interface AuthRepository {
    val session: Flow<UserSession?>
    suspend fun login(email: String, password: String): Result<UserSession>
    suspend fun logout()
    fun currentSession(): UserSession?
}

interface ProductRepository {
    suspend fun getCatalog(): Result<List<Product>>
    suspend fun getProduct(id: String): Result<Product>
}

interface CartRepository {
    val cart: Flow<List<CartLine>>
    fun snapshot(): List<CartLine>
    suspend fun add(productId: String, quantity: Int = 1)
    suspend fun setQuantity(productId: String, quantity: Int)
    suspend fun remove(productId: String)
    suspend fun clear()
}

interface OrderRepository {
    suspend fun placeOrder(session: UserSession, lines: List<CartLine>): Result<Order>
    suspend fun getOrder(id: String): Order?
}
