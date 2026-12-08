package com.playground.android.topics.sideeffect

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.unit.dp
import com.playground.android.topics.common.TopicDemoScaffold
import com.playground.android.topics.common.commerce.findProduct
import com.playground.android.topics.common.commerce.sampleProducts
import kotlinx.coroutines.delay

/**
 * Ponto de entrevista:
 * - SideEffect { }: roda após cada composition bem-sucedida — sincroniza objetos fora do Compose
 *   (analytics, callbacks legados). Não é para trabalho suspenso. NÃO escreva Compose state
 *   aqui ou pode entrar em loop infinito.
 * - rememberUpdatedState(x): sempre expõe o x mais recente dentro de um effect de longa vida
 *   sem reiniciar esse effect quando x muda.
 *
 * Analogia de commerce: analytics do PDP — sync do last-viewed product id; heartbeat lê o id atual.
 */
@Composable
fun SideEffectScreen() {
    // Espelho de analytics fora do Compose (seguro — não é snapshot state).
    val lastViewedMirror = remember { arrayOf("") }
    var reportedLastViewed by remember { mutableStateOf("—") }
    var productId by remember { mutableStateOf(sampleProducts[0].id) }
    var heartbeatSaw by remember { mutableStateOf("—") }

    SideEffect {
        // Publica no mundo fora do Compose após o apply; mutar snapshot state aqui geraria loop.
        lastViewedMirror[0] = productId
    }

    val latestProductId by rememberUpdatedState(productId)
    LaunchedEffect(Unit) {
        while (true) {
            delay(1000)
            val name = findProduct(latestProductId)?.name ?: latestProductId
            heartbeatSaw = "heartbeat saw $name"
        }
    }

    TopicDemoScaffold(
        description = "Analytics do PDP: SideEffect sincroniza o last-viewed product id em um " +
            "espelho externo após cada composition — não use para Compose state. rememberUpdatedState " +
            "permite que um heartbeat de longa vida leia o product atual sem reiniciar.",
    ) {
        Text(
            "viewing: ${findProduct(productId)?.name ?: productId}",
            style = MaterialTheme.typography.titleLarge,
        )
        Text(
            "analytics mirror = ${lastViewedMirror[0].ifEmpty { "—" }} " +
                "(tap refresh to copy into UI state)",
            style = MaterialTheme.typography.bodyLarge,
        )
        Text("reported = $reportedLastViewed", style = MaterialTheme.typography.bodyLarge)
        Text(heartbeatSaw, style = MaterialTheme.typography.bodyLarge)
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(
                onClick = {
                    val idx = sampleProducts.indexOfFirst { it.id == productId }
                    productId = sampleProducts[(idx + 1) % sampleProducts.size].id
                },
            ) { Text("Next product") }
            Button(
                onClick = {
                    reportedLastViewed = lastViewedMirror[0].ifEmpty { "—" }
                },
            ) { Text("Refresh mirror") }
        }
    }
}
