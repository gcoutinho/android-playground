package com.playground.android.topics.composestate

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/**
 * Recap: Compose state reads during composition subscribe the caller.
 * Writes through the MutableState setter schedule recomposition of those readers.
 *
 * - [remember] keeps the MutableState across recompositions of this slot.
 * - Without remember, each recomposition allocates a fresh state → counter resets.
 * - Reading `count` in the Text is the subscription; the Button onClick write is the trigger.
 */
@Composable
fun ComposeStateScreen() {
    var count by remember { mutableIntStateOf(0) }
    val oddEven = if (count % 2 == 0) "even" else "odd"

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(
            text = "count = $count ($oddEven)",
            style = MaterialTheme.typography.headlineMedium,
        )
        Text(
            text = "This Text recomposes when count changes because it read the state.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Button(onClick = { count++ }) {
            Text("Increment")
        }
        Button(onClick = { count = 0 }) {
            Text("Reset")
        }
    }
}
