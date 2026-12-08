package com.playground.android.presentation.navigation

object Routes {
    const val Login = "login"
    const val Catalog = "catalog"
    const val Product = "product/{productId}"
    const val Cart = "cart"
    const val Checkout = "checkout"
    const val OrderSuccess = "order/{orderId}"

    fun product(productId: String) = "product/$productId"
    fun orderSuccess(orderId: String) = "order/$orderId"
}
