package com.playground.android.topics.coroutinescope

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.unit.dp
import com.playground.android.topics.common.TopicDemoScaffold
import com.playground.android.topics.common.commerce.sampleProducts
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

/**
 * Ponto de entrevista: rememberCoroutineScope() retorna um CoroutineScope cancelado quando
 * esta chamada sai da composition. Use para launch a partir de *event callbacks*
 * (onClick), não durante a composition. Prefira LaunchedEffect para trabalho que deve
 * começar automaticamente ao entrar na composition / quando keys mudam.
 *
 * Analogia de commerce: Add to cart — mostrar snackbar a partir do scope do click do botão.
 */
@Composable
fun RememberCoroutineScopeScreen() {
    val product = sampleProducts[0]
    val scope = rememberCoroutineScope()
    val snackbar = remember { SnackbarHostState() }
    var status by remember { mutableStateOf("idle") }

    TopicDemoScaffold(
        description = "Add to cart usa rememberCoroutineScope a partir do onClick. Toque Add: um " +
            "job curto roda e depois mostra um snackbar. Navegue Voltar enquanto roda — o job é " +
            "cancelado junto com o scope.",
    ) {
        Text(
            "${product.name}",
            style = MaterialTheme.typography.titleLarge,
        )
        Text(status, style = MaterialTheme.typography.bodyLarge)
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(
                onClick = {
                    // Launch dirigido a evento — uso correto de rememberCoroutineScope.
                    scope.launch {
                        status = "adding…"
                        delay(800)
                        status = "added"
                        snackbar.showSnackbar("Added ${product.name} to cart")
                    }
                },
            ) { Text("Add to cart") }
        }
        SnackbarHost(hostState = snackbar)
    }
}
