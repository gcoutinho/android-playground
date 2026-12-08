package com.playground.android.topics.effects

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.unit.dp
import com.playground.android.topics.common.TopicDemoScaffold
import kotlinx.coroutines.delay

/**
 * Interview point:
 * - LaunchedEffect(key): starts a coroutine when entering composition / when key changes;
 *   cancelled when leaving or key changes.
 * - DisposableEffect(key): for non-coroutine resources; must return onDispose { }.
 */
@Composable
fun EffectsScreen() {
    var ticks by remember { mutableIntStateOf(0) }
    var enabled by remember { mutableStateOf(true) }
    var disposeLog by remember { mutableStateOf("waiting…") }

    if (enabled) {
        // Relaunches whenever [enabled] stays true and we re-enter; Unit key = once per enter.
        LaunchedEffect(Unit) {
            ticks = 0
            while (true) {
                delay(500)
                ticks++
            }
        }
        DisposableEffect(Unit) {
            disposeLog = "DisposableEffect active"
            onDispose {
                // Runs when leaving composition (toggle off) or key change.
                disposeLog = "onDispose ran"
            }
        }
    }

    TopicDemoScaffold(
        description = "LaunchedEffect runs a coroutine tied to composition (and keys). " +
            "DisposableEffect registers cleanup via onDispose. Toggle off: the ticker " +
            "stops and onDispose fires.",
    ) {
        Text("LaunchedEffect ticks = $ticks", style = MaterialTheme.typography.titleLarge)
        Text(disposeLog, style = MaterialTheme.typography.bodyLarge)
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(onClick = { enabled = !enabled }) {
                Text(if (enabled) "Leave composition" else "Enter composition")
            }
        }
    }
}
