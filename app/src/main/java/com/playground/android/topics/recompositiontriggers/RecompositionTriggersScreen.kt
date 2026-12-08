package com.playground.android.topics.recompositiontriggers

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

/**
 * Interview point: reading State during composition subscribes that scope.
 * Writing through the setter invalidates those readers → recomposition.
 * Code that never reads the state will not recompose when it changes.
 */
@Composable
fun RecompositionTriggersScreen() {
    var count by remember { mutableIntStateOf(0) }
    var other by remember { mutableIntStateOf(0) }

    TopicDemoScaffold(
        description = "A composable recomposes when State it read during the last composition " +
            "changes. Increment count: only readers of count update. Increment other: only " +
            "readers of other update. Non-readers stay put.",
    ) {
        // This Text read `count` → subscribed to count
        CountReader(count = count)
        // Sibling never reads count → does not recompose when count changes
        StaticLabel()
        OtherReader(other = other)
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(onClick = { count++ }) { Text("Inc count") }
            Button(onClick = { other++ }) { Text("Inc other") }
        }
    }
}

@Composable
private fun CountReader(count: Int) {
    Text("count reader = $count", style = MaterialTheme.typography.titleMedium)
}

@Composable
private fun OtherReader(other: Int) {
    Text("other reader = $other", style = MaterialTheme.typography.titleMedium)
}

@Composable
private fun StaticLabel() {
    // No State reads here — stable across count/other changes unless parent invalidates us.
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text(
            "StaticLabel — no state read",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}
