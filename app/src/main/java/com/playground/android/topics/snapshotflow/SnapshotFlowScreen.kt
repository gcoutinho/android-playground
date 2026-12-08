package com.playground.android.topics.snapshotflow

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.unit.dp
import com.playground.android.topics.common.TopicDemoScaffold
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map

/**
 * Interview point: snapshotFlow { } reads Compose state and emits into a Flow whenever
 * those reads change inside a snapshot. Bridge UI state → Flow operators / collectors.
 */
@Composable
fun SnapshotFlowScreen() {
    var count by remember { mutableIntStateOf(0) }
    var lastEven by remember { mutableStateOf("—") }

    LaunchedEffect(Unit) {
        snapshotFlow { count }
            .map { it % 2 == 0 }
            .distinctUntilChanged()
            .collect { even ->
                lastEven = if (even) "even" else "odd"
            }
    }

    TopicDemoScaffold(
        description = "snapshotFlow turns Compose State reads into Flow emissions. " +
            "Here we map parity and distinctUntilChanged so the label updates only " +
            "when even/odd flips.",
    ) {
        Text("count = $count", style = MaterialTheme.typography.titleLarge)
        Text("flow saw: $lastEven", style = MaterialTheme.typography.titleMedium)
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(onClick = { count++ }) { Text("Increment") }
        }
    }
}
