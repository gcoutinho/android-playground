package com.playground.android.topics.effects

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.unit.dp
import com.playground.android.topics.common.TopicDemoScaffold
import com.playground.android.topics.common.commerce.findProduct
import com.playground.android.topics.common.commerce.formatPrice
import com.playground.android.topics.common.commerce.sampleProducts
import kotlinx.coroutines.delay

/**
 * Interview point:
 * - LaunchedEffect(key): starts a coroutine when entering composition / when key changes;
 *   cancelled when leaving or key changes.
 * - DisposableEffect(key): for non-coroutine resources; must return onDispose { }.
 *
 * Commerce analogy: PDP — load product when productId changes; clean up when leaving PDP.
 */
@Composable
fun EffectsScreen() {
    var productId by remember { mutableStateOf(sampleProducts[0].id) }
    var onPdp by remember { mutableStateOf(true) }
    var loadStatus by remember { mutableStateOf("idle") }
    var disposeLog by remember { mutableStateOf("waiting…") }

    if (onPdp) {
        // Reloads whenever productId changes; cancelled if you leave PDP or switch product mid-load.
        LaunchedEffect(productId) {
            loadStatus = "loading $productId…"
            delay(800)
            val product = findProduct(productId)
            loadStatus = if (product != null) {
                "ready: ${product.name} · ${product.formatPrice()}"
            } else {
                "not found"
            }
        }
        DisposableEffect(productId) {
            disposeLog = "viewing $productId"
            onDispose {
                // Runs when leaving PDP or switching to another productId.
                disposeLog = "left PDP ($productId)"
            }
        }
    }

    TopicDemoScaffold(
        description = "Product detail: LaunchedEffect(productId) fake-loads the PDP and " +
            "cancels if you leave or switch products. DisposableEffect logs leave/cleanup. " +
            "Toggle off = leave composition; switch product = key change.",
    ) {
        Text(loadStatus, style = MaterialTheme.typography.titleMedium)
        Text(disposeLog, style = MaterialTheme.typography.bodyLarge)
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(onClick = { onPdp = !onPdp }) {
                Text(if (onPdp) "Leave PDP" else "Enter PDP")
            }
            Button(
                onClick = {
                    val next = sampleProducts.first { it.id != productId }
                    productId = next.id
                },
                enabled = onPdp,
            ) { Text("Switch product") }
        }
    }
}
