package com.playground.android.topics.mutablestate

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.unit.dp
import com.playground.android.topics.common.TopicDemoScaffold

/**
 * Interview point: mutableStateOf boxes the value (allocation for primitives).
 * Prefer mutableIntStateOf / mutableLongStateOf / mutableFloatStateOf / mutableDoubleStateOf
 * for hot primitive state to avoid boxing in the snapshot system.
 */
@Composable
fun MutableStateScreen() {
    // Boxed Int inside SnapshotMutableState
    var boxed by remember { mutableStateOf(0) }
    // Primitive SnapshotMutableIntState — no boxing on read/write
    var primitive by remember { mutableIntStateOf(0) }

    TopicDemoScaffold(
        description = "mutableStateOf(0) stores an Int as a boxed value. " +
            "mutableIntStateOf(0) uses a primitive SnapshotMutableIntState. " +
            "Behavior is the same; prefer primitive APIs for counters and similar hot paths.",
    ) {
        Text("mutableStateOf = $boxed", style = MaterialTheme.typography.titleLarge)
        Text("mutableIntStateOf = $primitive", style = MaterialTheme.typography.titleLarge)
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(onClick = { boxed++ }) { Text("Inc boxed") }
            Button(onClick = { primitive++ }) { Text("Inc primitive") }
        }
    }
}
