package com.playground.android.domain.interactor

import com.playground.android.domain.model.CartLine
import com.playground.android.domain.model.Order
import com.playground.android.domain.model.Product
import com.playground.android.domain.model.UserSession
import com.playground.android.domain.repository.AuthRepository
import com.playground.android.domain.repository.CartRepository
import com.playground.android.domain.repository.OrderRepository
import com.playground.android.domain.repository.ProductRepository
import kotlinx.coroutines.flow.Flow

/**
 * Interactors (use cases) — regras de negócio finas acima dos repositories.
 * ViewModels dependem destes, não de FakeApi / SharedPreferences.
 */
class LoginInteractor(
    private val authRepository: AuthRepository,
) {
    val session: Flow<UserSession?> = authRepository.session

    suspend fun login(email: String, password: String): Result<UserSession> {
        val trimmed = email.trim()
        if (trimmed.isEmpty() || password.isEmpty()) {
            return Result.failure(IllegalArgumentException("Informe email e senha"))
        }
        return authRepository.login(trimmed, password)
    }

    suspend fun logout() = authRepository.logout()

    fun currentSession(): UserSession? = authRepository.currentSession()
}

class GetCatalogInteractor(
    private val productRepository: ProductRepository,
) {
    suspend operator fun invoke(): Result<List<Product>> = productRepository.getCatalog()
}

class GetProductInteractor(
    private val productRepository: ProductRepository,
) {
    suspend operator fun invoke(productId: String): Result<Product> =
        productRepository.getProduct(productId)
}

class CartInteractor(
    private val cartRepository: CartRepository,
    private val productRepository: ProductRepository,
) {
    val cart: Flow<List<CartLine>> = cartRepository.cart

    fun snapshot(): List<CartLine> = cartRepository.snapshot()

    suspend fun addToCart(productId: String, quantity: Int = 1): Result<Product> {
        val product = productRepository.getProduct(productId).getOrElse {
            return Result.failure(it)
        }
        cartRepository.add(productId, quantity)
        return Result.success(product)
    }

    suspend fun setQuantity(productId: String, quantity: Int) {
        if (quantity <= 0) cartRepository.remove(productId)
        else cartRepository.setQuantity(productId, quantity)
    }

    suspend fun remove(productId: String) = cartRepository.remove(productId)

    suspend fun clear() = cartRepository.clear()
}

class CheckoutInteractor(
    private val authRepository: AuthRepository,
    private val cartRepository: CartRepository,
    private val orderRepository: OrderRepository,
) {
    suspend fun checkout(): Result<Order> {
        val session = authRepository.currentSession()
            ?: return Result.failure(IllegalStateException("Faça login para finalizar"))
        val lines = cartRepository.snapshot()
        if (lines.isEmpty()) {
            return Result.failure(IllegalStateException("Carrinho vazio"))
        }
        return orderRepository.placeOrder(session, lines).onSuccess {
            cartRepository.clear()
        }
    }

    suspend fun getOrder(id: String): Order? = orderRepository.getOrder(id)
}
