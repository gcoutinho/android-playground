package com.playground.android.data.repository

import com.playground.android.data.api.FakeShopApi
import com.playground.android.data.local.ShopPreferences
import com.playground.android.domain.model.CartLine
import com.playground.android.domain.repository.CartRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

class CartRepositoryImpl(
    private val prefs: ShopPreferences,
) : CartRepository {

    private val mutex = Mutex()
    private val _cart = MutableStateFlow(hydrate())
    override val cart: Flow<List<CartLine>> = _cart.asStateFlow()

    override fun snapshot(): List<CartLine> = _cart.value

    override suspend fun add(productId: String, quantity: Int) = mutex.withLock {
        _cart.update { current ->
            val existing = current.find { it.product.id == productId }
            val next = if (existing != null) {
                current.map {
                    if (it.product.id == productId) {
                        it.copy(quantity = it.quantity + quantity)
                    } else {
                        it
                    }
                }
            } else {
                val product = FakeShopApi.CATALOG.find { it.id == productId }
                    ?: return@update current
                current + CartLine(product, quantity)
            }
            persist(next)
            next
        }
    }

    override suspend fun setQuantity(productId: String, quantity: Int) = mutex.withLock {
        _cart.update { current ->
            val next = current.mapNotNull { line ->
                when {
                    line.product.id != productId -> line
                    quantity <= 0 -> null
                    else -> line.copy(quantity = quantity)
                }
            }
            persist(next)
            next
        }
    }

    override suspend fun remove(productId: String) = mutex.withLock {
        _cart.update { current ->
            val next = current.filterNot { it.product.id == productId }
            persist(next)
            next
        }
    }

    override suspend fun clear() = mutex.withLock {
        persist(emptyList())
        _cart.value = emptyList()
    }

    private fun hydrate(): List<CartLine> {
        val quantities = prefs.readCartQuantities()
        if (quantities.isEmpty()) return emptyList()
        return FakeShopApi.CATALOG.mapNotNull { product ->
            val qty = quantities[product.id] ?: return@mapNotNull null
            if (qty <= 0) null else CartLine(product, qty)
        }
    }

    private fun persist(lines: List<CartLine>) {
        prefs.writeCart(lines)
    }
}
