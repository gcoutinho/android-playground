package com.playground.android.topics.derivedstate

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.unit.dp
import com.playground.android.topics.common.TopicDemoScaffold
import com.playground.android.topics.common.commerce.formatCents
import com.playground.android.topics.common.commerce.formatPrice
import com.playground.android.topics.common.commerce.sampleProducts

/**
 * Ponto de entrevista: derivedStateOf cacheia um cálculo e só notifica readers quando o
 * *resultado* muda — não a cada write da source. Use ao derivar UI de boolean/threshold
 * a partir de state de alta frequência (scroll offset, etc.).
 *
 * Analogia de commerce: subtotal do cart a partir da qty da linha — badge de free-shipping só vira no threshold.
 */
@Composable
fun DerivedStateScreen() {
    val product = sampleProducts[1] // Pour-Over Kit @ $34.99
    var qty by remember { mutableIntStateOf(1) }
    val freeShippingThresholdCents = 5000

    // Readers de qualifiesForFreeShipping só recompoem quando o boolean vira,
    // não a cada mudança de qty que permanece abaixo/acima do threshold.
    val qualifiesForFreeShipping by remember {
        derivedStateOf { product.priceCents * qty >= freeShippingThresholdCents }
    }
    val subtotalCents by remember {
        derivedStateOf { product.priceCents * qty }
    }

    TopicDemoScaffold(
        description = "Linha do cart: ${product.name} @ ${product.formatPrice()}. " +
            "derivedStateOf recalcula quando qty muda, mas free-shipping só invalida " +
            "readers quando o boolean vira (threshold ${freeShippingThresholdCents.formatCents()}).",
    ) {
        Text("qty = $qty", style = MaterialTheme.typography.titleLarge)
        Text(
            "subtotal = ${subtotalCents.formatCents()}",
            style = MaterialTheme.typography.titleMedium,
        )
        Text(
            "free shipping (derived) = $qualifiesForFreeShipping",
            style = MaterialTheme.typography.titleLarge,
        )
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(onClick = { qty++ }) { Text("+ qty") }
            Button(onClick = { if (qty > 1) qty-- }) { Text("− qty") }
            Button(onClick = { qty = 1 }) { Text("Reset") }
        }
    }
}
