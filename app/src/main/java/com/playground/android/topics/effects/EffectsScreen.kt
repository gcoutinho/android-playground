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
 * Ponto de entrevista:
 * - LaunchedEffect(key): inicia uma coroutine ao entrar na composition / quando a key muda;
 *   cancelada ao sair ou quando a key muda.
 * - DisposableEffect(key): para recursos sem coroutine; deve retornar onDispose { }.
 *
 * Analogia de commerce: PDP — carregar product quando productId muda; limpar ao sair do PDP.
 */
@Composable
fun EffectsScreen() {
    var productId by remember { mutableStateOf(sampleProducts[0].id) }
    var onPdp by remember { mutableStateOf(true) }
    var loadStatus by remember { mutableStateOf("idle") }
    var disposeLog by remember { mutableStateOf("waiting…") }

    if (onPdp) {
        // Recarrega sempre que productId muda; cancelado se sair do PDP ou trocar product no meio do load.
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
                // Roda ao sair do PDP ou ao trocar para outro productId.
                disposeLog = "left PDP ($productId)"
            }
        }
    }

    TopicDemoScaffold(
        description = "Product detail: LaunchedEffect(productId) faz fake-load do PDP e " +
            "cancela se você sair ou trocar de product. DisposableEffect registra leave/cleanup. " +
            "Toggle off = sair da composition; trocar product = mudança de key.",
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
