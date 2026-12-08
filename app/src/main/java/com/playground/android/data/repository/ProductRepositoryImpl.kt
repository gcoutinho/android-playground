package com.playground.android.data.repository

import com.playground.android.data.api.FakeShopApi
import com.playground.android.domain.model.Product
import com.playground.android.domain.repository.ProductRepository

class ProductRepositoryImpl(
    private val api: FakeShopApi,
) : ProductRepository {

    override suspend fun getCatalog(): Result<List<Product>> =
        runCatching { api.getCatalog() }

    override suspend fun getProduct(id: String): Result<Product> =
        runCatching { api.getProduct(id) }
}
