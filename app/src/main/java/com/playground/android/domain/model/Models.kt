package com.playground.android.domain.model

import androidx.compose.runtime.Immutable

/** @Immutable: Compose pode skip children quando a referência do product não muda. */
@Immutable
data class Product(
    val id: String,
    val name: String,
    val description: String,
    val priceCents: Int,
    val category: String,
)

@Immutable
data class CartLine(
    val product: Product,
    val quantity: Int,
) {
    val lineTotalCents: Int get() = product.priceCents * quantity
}

@Immutable
data class UserSession(
    val email: String,
    val displayName: String,
)

@Immutable
data class Order(
    val id: String,
    val email: String,
    val lines: List<CartLine>,
    val totalCents: Int,
    val createdAtEpochMs: Long,
)

fun Product.formatPrice(): String = priceCents.formatCents()

fun Int.formatCents(): String {
    val dollars = this / 100
    val cents = this % 100
    return "$$dollars.${cents.toString().padStart(2, '0')}"
}
