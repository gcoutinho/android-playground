package com.playground.android.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.playground.android.presentation.cart.CartScreen
import com.playground.android.presentation.catalog.CatalogScreen
import com.playground.android.presentation.checkout.CheckoutScreen
import com.playground.android.presentation.checkout.OrderSuccessScreen
import com.playground.android.presentation.common.LocalAppContainer
import com.playground.android.presentation.detail.ProductDetailScreen
import com.playground.android.presentation.login.LoginScreen
import kotlinx.coroutines.launch

/**
 * Navigation Compose — NavHost + routes + back stack.
 * startDestination depende de session persistida em SharedPreferences.
 */
@Composable
fun ShopNavHost(
    navController: NavHostController,
    startDestination: String,
    modifier: Modifier = Modifier,
) {
    val loginInteractor = LocalAppContainer.current.loginInteractor
    val scope = rememberCoroutineScope()

    NavHost(
        navController = navController,
        startDestination = startDestination,
        modifier = modifier,
    ) {
        composable(Routes.Login) {
            LoginScreen(
                onLoggedIn = {
                    navController.navigate(Routes.Catalog) {
                        popUpTo(Routes.Login) { inclusive = true }
                    }
                },
            )
        }
        composable(Routes.Catalog) {
            CatalogScreen(
                onProductClick = { id -> navController.navigate(Routes.product(id)) },
                onCartClick = { navController.navigate(Routes.Cart) },
                onLogout = {
                    scope.launch {
                        loginInteractor.logout()
                        navController.navigate(Routes.Login) {
                            popUpTo(0) { inclusive = true }
                        }
                    }
                },
            )
        }
        composable(
            route = Routes.Product,
            arguments = listOf(navArgument("productId") { type = NavType.StringType }),
        ) { entry ->
            val productId = entry.arguments?.getString("productId").orEmpty()
            ProductDetailScreen(
                productId = productId,
                onBack = { navController.popBackStack() },
                onGoToCart = { navController.navigate(Routes.Cart) },
            )
        }
        composable(Routes.Cart) {
            CartScreen(
                onBack = { navController.popBackStack() },
                onCheckout = { navController.navigate(Routes.Checkout) },
            )
        }
        composable(Routes.Checkout) {
            CheckoutScreen(
                onBack = { navController.popBackStack() },
                onOrderPlaced = { orderId ->
                    navController.navigate(Routes.orderSuccess(orderId)) {
                        popUpTo(Routes.Catalog) { inclusive = false }
                    }
                },
            )
        }
        composable(
            route = Routes.OrderSuccess,
            arguments = listOf(navArgument("orderId") { type = NavType.StringType }),
        ) { entry ->
            val orderId = entry.arguments?.getString("orderId").orEmpty()
            OrderSuccessScreen(
                orderId = orderId,
                onBackToCatalog = {
                    navController.navigate(Routes.Catalog) {
                        popUpTo(Routes.Catalog) { inclusive = true }
                    }
                },
            )
        }
    }
}
