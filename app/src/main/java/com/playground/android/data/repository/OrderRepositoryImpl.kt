package com.playground.android.data.repository

import com.playground.android.data.api.FakeShopApi
import com.playground.android.data.local.ShopPreferences
import com.playground.android.domain.model.CartLine
import com.playground.android.domain.model.Order
import com.playground.android.domain.model.UserSession
import com.playground.android.domain.repository.OrderRepository

class OrderRepositoryImpl(
    private val api: FakeShopApi,
    private val prefs: ShopPreferences,
) : OrderRepository {

    override suspend fun placeOrder(session: UserSession, lines: List<CartLine>): Result<Order> =
        runCatching {
            api.placeOrder(session, lines).also { order ->
                prefs.writeOrder(order)
            }
        }

    override suspend fun getOrder(id: String): Order? = prefs.readOrder(id)
}
