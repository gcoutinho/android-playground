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
 * Interview point:
 * - SideEffect { }: runs after every successful composition — sync non-Compose objects
 *   (analytics, legacy callbacks). Not for suspending work. Do NOT write Compose state
 *   here or you can loop forever.
 * - rememberUpdatedState(x): always exposes the latest x inside a long-lived effect
 *   without restarting that effect when x changes.
 *
 * Commerce analogy: PDP analytics — sync last-viewed product id; heartbeat reads latest id.
 */
@Composable
fun SideEffectScreen() {
    // Non-Compose analytics mirror (safe — not snapshot state).
    val lastViewedMirror = remember { arrayOf("") }
    var reportedLastViewed by remember { mutableStateOf("—") }
    var productId by remember { mutableStateOf(sampleProducts[0].id) }
    var heartbeatSaw by remember { mutableStateOf("—") }

    SideEffect {
        // Publish to the non-Compose world after apply; bumping snapshot state here would loop.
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
        description = "PDP analytics: SideEffect syncs last-viewed product id to an external " +
            "mirror after each composition — not for Compose state. rememberUpdatedState lets " +
            "a long-lived heartbeat read the latest product without restarting.",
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
