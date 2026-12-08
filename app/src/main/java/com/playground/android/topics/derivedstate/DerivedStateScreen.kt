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
 * Interview point: derivedStateOf caches a calculation and only notifies readers when the
 * *result* changes — not on every source write. Use when you derive boolean/threshold UI
 * from high-frequency state (scroll offset, etc.).
 *
 * Commerce analogy: cart subtotal from line qty — free-shipping badge only flips at threshold.
 */
@Composable
fun DerivedStateScreen() {
    val product = sampleProducts[1] // Pour-Over Kit @ $34.99
    var qty by remember { mutableIntStateOf(1) }
    val freeShippingThresholdCents = 5000

    // Readers of qualifiesForFreeShipping only recompose when the boolean flips,
    // not on every qty change that stays under/over the threshold.
    val qualifiesForFreeShipping by remember {
        derivedStateOf { product.priceCents * qty >= freeShippingThresholdCents }
    }
    val subtotalCents by remember {
        derivedStateOf { product.priceCents * qty }
    }

    TopicDemoScaffold(
        description = "Cart line: ${product.name} @ ${product.formatPrice()}. " +
            "derivedStateOf recalculates when qty changes, but free-shipping only invalidates " +
            "readers when the boolean flips (threshold ${freeShippingThresholdCents.formatCents()}).",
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
