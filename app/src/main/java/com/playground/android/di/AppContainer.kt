package com.playground.android.di

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.CreationExtras
import com.playground.android.data.api.FakeShopApi
import com.playground.android.data.local.ShopPreferences
import com.playground.android.data.repository.AuthRepositoryImpl
import com.playground.android.data.repository.CartRepositoryImpl
import com.playground.android.data.repository.OrderRepositoryImpl
import com.playground.android.data.repository.ProductRepositoryImpl
import com.playground.android.domain.interactor.CartInteractor
import com.playground.android.domain.interactor.CheckoutInteractor
import com.playground.android.domain.interactor.GetCatalogInteractor
import com.playground.android.domain.interactor.GetProductInteractor
import com.playground.android.domain.interactor.LoginInteractor
import com.playground.android.presentation.cart.CartViewModel
import com.playground.android.presentation.catalog.CatalogViewModel
import com.playground.android.presentation.checkout.CheckoutViewModel
import com.playground.android.presentation.detail.ProductDetailViewModel
import com.playground.android.presentation.login.LoginViewModel

/**
 * Manual DI — graph simples sem Hilt.
 * CompositionLocal entrega o container para screens / viewModel factories.
 */
class AppContainer(context: Context) {

    private val api = FakeShopApi()
    private val prefs = ShopPreferences(context.applicationContext)

    private val authRepository = AuthRepositoryImpl(api, prefs)
    private val productRepository = ProductRepositoryImpl(api)
    private val cartRepository = CartRepositoryImpl(prefs)
    private val orderRepository = OrderRepositoryImpl(api, prefs)

    val loginInteractor = LoginInteractor(authRepository)
    val getCatalogInteractor = GetCatalogInteractor(productRepository)
    val getProductInteractor = GetProductInteractor(productRepository)
    val cartInteractor = CartInteractor(cartRepository, productRepository)
    val checkoutInteractor = CheckoutInteractor(authRepository, cartRepository, orderRepository)

    val viewModelFactory: ViewModelProvider.Factory = object : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>, extras: CreationExtras): T {
            return when {
                modelClass.isAssignableFrom(LoginViewModel::class.java) ->
                    LoginViewModel(loginInteractor) as T
                modelClass.isAssignableFrom(CatalogViewModel::class.java) ->
                    CatalogViewModel(getCatalogInteractor, cartInteractor, loginInteractor) as T
                modelClass.isAssignableFrom(CartViewModel::class.java) ->
                    CartViewModel(cartInteractor) as T
                modelClass.isAssignableFrom(CheckoutViewModel::class.java) ->
                    CheckoutViewModel(cartInteractor, checkoutInteractor, loginInteractor) as T
                else -> error("Unknown ViewModel: ${modelClass.name}")
            }
        }
    }

    fun productDetailFactory(productId: String): ViewModelProvider.Factory =
        object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(modelClass: Class<T>, extras: CreationExtras): T {
                require(modelClass.isAssignableFrom(ProductDetailViewModel::class.java))
                return ProductDetailViewModel(
                    productId = productId,
                    getProduct = getProductInteractor,
                    cart = cartInteractor,
                ) as T
            }
        }
}
