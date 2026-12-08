package com.playground.android.topics.statehoisting

import androidx.compose.foundation.layout.Arrangement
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
 * Interview point: hoist state to the lowest common ancestor that needs to read/write it.
 * Children become stateless: value + event callbacks. Enables reuse, testing, and UDF.
 */
@Composable
fun StateHoistingScreen() {
    // Owner of the state — the hoist site.
    var count by remember { mutableIntStateOf(0) }

    TopicDemoScaffold(
        description = "State lives in the parent. CounterDisplay only reads; " +
            "CounterControls only sends events. Unidirectional: state down, events up.",
    ) {
        CounterDisplay(count = count)
        CounterControls(
            onInc = { count++ },
            onReset = { count = 0 },
        )
    }
}

@Composable
private fun CounterDisplay(count: Int) {
    Text("count = $count", style = MaterialTheme.typography.headlineMedium)
}

@Composable
private fun CounterControls(onInc: () -> Unit, onReset: () -> Unit) {
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        Button(onClick = onInc) { Text("Inc") }
        Button(onClick = onReset) { Text("Reset") }
    }
}
