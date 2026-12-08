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
 * Interview point: NavHost + rememberNavController own the back stack. Routes can be
 * strings or type-safe (@Serializable). Arguments restore with saved state; system Back
 * pops the graph. Nested inside this topic — the playground Back still exits the topic.
 *
 * Commerce analogy: Catalog → Product detail → Cart.
 */
@Composable
fun NavigationComposeScreen() {
    TopicDemoScaffold(
        description = "Mini shop NavHost: Catalog → Product detail → Cart. " +
            "Detail takes a productId arg; Pop walks the back stack. " +
            "Interview topics: nested graphs, SavedStateHandle, launchSingleTop.",
    ) {
        val navController = rememberNavController()
        // Local cart count for this mini graph only (not shared across topics).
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
