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
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.unit.dp
import com.playground.android.topics.common.TopicDemoScaffold
import kotlinx.coroutines.delay

/**
 * Interview point:
 * - SideEffect { }: runs after every successful composition — sync non-Compose objects
 *   (analytics, legacy callbacks). Not for suspending work. Do NOT write Compose state
 *   here or you can loop forever.
 * - rememberUpdatedState(x): always exposes the latest x inside a long-lived effect
 *   without restarting that effect when x changes.
 */
@Composable
fun SideEffectScreen() {
    // Non-Compose mirror updated from SideEffect (safe — not snapshot state).
    val passMirror = remember { intArrayOf(0) }
    var reportedPasses by remember { mutableIntStateOf(0) }
    var counter by remember { mutableIntStateOf(0) }
    var effectSaw by remember { mutableStateOf("—") }

    SideEffect {
        // Publish to the non-Compose world after apply; bumping snapshot state here would loop.
        passMirror[0]++
    }

    val latestCounter by rememberUpdatedState(counter)
    LaunchedEffect(Unit) {
        while (true) {
            delay(1000)
            effectSaw = "effect saw counter=$latestCounter"
        }
    }

    TopicDemoScaffold(
        description = "SideEffect runs after each successful composition apply — use it to " +
            "sync external objects, not to set Compose state. rememberUpdatedState lets a " +
            "long-lived LaunchedEffect read the latest counter without restarting.",
    ) {
        Text(
            "SideEffect pass mirror = ${passMirror[0]} (tap refresh to copy into UI state)",
            style = MaterialTheme.typography.titleMedium,
        )
        Text("reportedPasses = $reportedPasses", style = MaterialTheme.typography.bodyLarge)
        Text("counter = $counter", style = MaterialTheme.typography.titleLarge)
        Text(effectSaw, style = MaterialTheme.typography.bodyLarge)
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(onClick = { counter++ }) { Text("Inc counter") }
            Button(onClick = { reportedPasses = passMirror[0] }) { Text("Refresh pass count") }
        }
    }
}
