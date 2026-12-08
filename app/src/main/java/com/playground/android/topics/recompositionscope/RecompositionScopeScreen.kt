package com.playground.android.topics.recompositionscope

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
 * Interview point: recomposition is scoped to the nearest restartable group that read
 * the changed state — typically a @Composable function. Extracting children limits
 * how much of the tree reruns. Reading state in a wide parent invalidates that parent.
 */
@Composable
fun RecompositionScopeScreen() {
    TopicDemoScaffold(
        description = "State is owned inside EagerParent vs IsolatedChild. " +
            "Incrementing isolated state should only restart IsolatedChild's group, " +
            "not the sibling. (Use the Layout Inspector / recompose counts in real debugging.)",
    ) {
        EagerParent()
        IsolatedChild()
    }
}

@Composable
private fun EagerParent() {
    var parentCount by remember { mutableIntStateOf(0) }
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text("parentCount = $parentCount", style = MaterialTheme.typography.titleMedium)
        // Reading parentCount here means this whole EagerParent restarts on change.
        Text("sibling under parent", style = MaterialTheme.typography.bodyMedium)
        Button(onClick = { parentCount++ }) { Text("Inc parent") }
    }
}

@Composable
private fun IsolatedChild() {
    var childCount by remember { mutableIntStateOf(0) }
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        Text("childCount = $childCount", style = MaterialTheme.typography.titleMedium)
        Button(onClick = { childCount++ }) { Text("Inc child") }
    }
}
