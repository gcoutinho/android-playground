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
 * Interview point: hoist state to the lowest common ancestor that needs to read/write it.
 * Children become stateless: value + event callbacks. Enables reuse, testing, and UDF.
 *
 * Commerce analogy: cart owns qty; ProductQtyRow is a reusable stateless stepper.
 */
@Composable
fun StateHoistingScreen() {
    val product = sampleProducts[2] // Ceramic Mug
    // Owner of the state — the hoist site (cart / parent screen).
    var qty by remember { mutableIntStateOf(1) }

    TopicDemoScaffold(
        description = "Cart owns qty for ${product.name}. ProductQtyRow is stateless: " +
            "it only reads qty and sends +/− events. Unidirectional: state down, events up.",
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
