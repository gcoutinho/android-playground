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

/**
 * Interview point: derivedStateOf caches a calculation and only notifies readers when the
 * *result* changes — not on every source write. Use when you derive boolean/threshold UI
 * from high-frequency state (scroll offset, etc.).
 */
@Composable
fun DerivedStateScreen() {
    var count by remember { mutableIntStateOf(0) }
    // Readers of isEven only recompose when parity flips, not on every increment.
    val isEven by remember { derivedStateOf { count % 2 == 0 } }

    TopicDemoScaffold(
        description = "derivedStateOf recalculates when its dependencies change, but only " +
            "invalidates its readers when the derived value actually changes. Increment: " +
            "count updates every tap; the even/odd label only when parity flips.",
    ) {
        Text("count = $count", style = MaterialTheme.typography.titleLarge)
        Text(
            "isEven (derived) = $isEven",
            style = MaterialTheme.typography.titleLarge,
        )
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(onClick = { count++ }) { Text("Increment") }
            Button(onClick = { count = 0 }) { Text("Reset") }
        }
    }
}
