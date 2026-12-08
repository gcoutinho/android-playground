package com.playground.android.topics.common.commerce

/**
 * Catálogo fake mínimo compartilhado pelos demos com flavor de commerce.
 * Cada demo ainda possui seu próprio state local / ViewModel.
 */
data class Product(
    val id: String,
    val name: String,
    val priceCents: Int,
    val category: String,
)

data class CartLine(
    val product: Product,
    val quantity: Int,
) {
    val lineTotalCents: Int get() = product.priceCents * quantity
}

val sampleProducts: List<Product> = listOf(
    Product("p1", "Espresso Beans", 1299, "Coffee"),
    Product("p2", "Pour-Over Kit", 3499, "Coffee"),
    Product("p3", "Ceramic Mug", 1899, "Kitchen"),
    Product("p4", "Linen Napkins (4)", 2499, "Kitchen"),
    Product("p5", "Desk Lamp", 4599, "Home"),
    Product("p6", "Wool Throw", 5999, "Home"),
    Product("p7", "Notebook Set", 1599, "Stationery"),
    Product("p8", "Gel Pens (3)", 999, "Stationery"),
)

fun Product.formatPrice(): String {
    val dollars = priceCents / 100
    val cents = priceCents % 100
    return "$$dollars.${cents.toString().padStart(2, '0')}"
}

fun Int.formatCents(): String {
    val dollars = this / 100
    val cents = this % 100
    return "$$dollars.${cents.toString().padStart(2, '0')}"
}

fun findProduct(id: String): Product? = sampleProducts.find { it.id == id }
