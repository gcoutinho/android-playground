package com.playground.android.topics.statehoisting

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.unit.dp
import com.playground.android.topics.common.TopicDemoScaffold
import com.playground.android.topics.common.commerce.formatPrice
import com.playground.android.topics.common.commerce.sampleProducts

/**
 * Ponto de entrevista: faça hoist do state para o menor ancestral comum que precisa ler/escrever.
 * Filhos ficam stateless: value + event callbacks. Habilita reuso, testes e UDF.
 *
 * Analogia de commerce: cart possui qty; ProductQtyRow é um stepper stateless reutilizável.
 */
@Composable
fun StateHoistingScreen() {
    val product = sampleProducts[2] // Ceramic Mug
    // Dono do state — o hoist site (cart / parent screen).
    var qty by remember { mutableIntStateOf(1) }

    TopicDemoScaffold(
        description = "O cart possui a qty de ${product.name}. ProductQtyRow é stateless: " +
            "só lê qty e envia events +/−. Unidirecional: state down, events up.",
    ) {
        Text(
            "${product.name} · ${product.formatPrice()}",
            style = MaterialTheme.typography.titleMedium,
        )
        ProductQtyRow(
            qty = qty,
            onInc = { qty++ },
            onDec = { if (qty > 1) qty-- },
        )
    }
}

@Composable
private fun ProductQtyRow(
    qty: Int,
    onInc: () -> Unit,
    onDec: () -> Unit,
) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text("qty = $qty", style = MaterialTheme.typography.headlineMedium)
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(onClick = onDec) { Text("−") }
            Button(onClick = onInc) { Text("+") }
        }
    }
}
