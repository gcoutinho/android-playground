package com.playground.android.topics.navigation

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.playground.android.topics.common.TopicDemoScaffold
import com.playground.android.topics.common.commerce.findProduct
import com.playground.android.topics.common.commerce.formatPrice
import com.playground.android.topics.common.commerce.sampleProducts

/**
 * Ponto de entrevista: NavHost + rememberNavController possuem o back stack. Routes podem ser
 * strings ou type-safe (@Serializable). Arguments restauram com saved state; Back do sistema
 * faz pop do graph. Aninhado neste topic — o Voltar do playground ainda sai do topic.
 *
 * Analogia de commerce: Catalog → Product detail → Cart.
 */
@Composable
fun NavigationComposeScreen() {
    TopicDemoScaffold(
        description = "Mini shop NavHost: Catalog → Product detail → Cart. " +
            "Detail recebe um arg productId; Pop percorre o back stack. " +
            "Topics de entrevista: nested graphs, SavedStateHandle, launchSingleTop.",
    ) {
        val navController = rememberNavController()
        // Contagem local do cart só neste mini graph (não compartilhada entre topics).
        var cartCount by remember { mutableIntStateOf(0) }

        NavHost(
            navController = navController,
            startDestination = "catalog",
            modifier = Modifier.fillMaxWidth(),
        ) {
            composable("catalog") {
                Column(
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.padding(8.dp),
                ) {
                    Text("Catalog", style = MaterialTheme.typography.titleMedium)
                    sampleProducts.take(4).forEach { product ->
                        Text(
                            text = "${product.name} · ${product.formatPrice()}",
                            style = MaterialTheme.typography.bodyLarge,
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    navController.navigate("product/${product.id}")
                                }
                                .padding(vertical = 6.dp),
                        )
                    }
                    Button(onClick = { navController.navigate("cart") }) {
                        Text("Cart ($cartCount)")
                    }
                }
            }
            composable(
                route = "product/{productId}",
                arguments = listOf(navArgument("productId") { type = NavType.StringType }),
            ) { entry ->
                val productId = entry.arguments?.getString("productId")
                val product = productId?.let(::findProduct)
                Column(
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.padding(8.dp),
                ) {
                    Text(
                        product?.name ?: "Unknown product",
                        style = MaterialTheme.typography.titleMedium,
                    )
                    if (product != null) {
                        Text(product.formatPrice(), style = MaterialTheme.typography.bodyLarge)
                        Button(
                            onClick = {
                                cartCount++
                                navController.navigate("cart")
                            },
                        ) { Text("Add & go to cart") }
                    }
                    Button(onClick = { navController.popBackStack() }) {
                        Text("Back to catalog")
                    }
                }
            }
            composable("cart") {
                Column(
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.padding(8.dp),
                ) {
                    Text("Cart", style = MaterialTheme.typography.titleMedium)
                    Text(
                        "items = $cartCount",
                        style = MaterialTheme.typography.bodyLarge,
                    )
                    Button(onClick = { navController.popBackStack() }) {
                        Text("Pop back stack")
                    }
                }
            }
        }
    }
}
