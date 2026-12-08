package com.playground.android.topics.stability

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.Stable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.unit.dp
import com.playground.android.topics.common.TopicDemoScaffold

/**
 * Interview point: Compose compiler skips a composable if parameters are equal and stable.
 * - @Immutable: all properties immutable after construction.
 * - @Stable: public API promises that equals/observable changes notify snapshot readers.
 * Unstable params (e.g. var in a class, List without Immutable) force recomposition.
 */
@Immutable
private data class ImmutableUser(val name: String)

@Stable
private class StableCounter {
    var value by mutableIntStateOf(0)
        private set

    fun inc() {
        value++
    }
}

@Composable
fun StabilityScreen() {
    var parentTick by remember { mutableIntStateOf(0) }
    val user = remember { ImmutableUser("Alex") }
    val counter = remember { StableCounter() }

    TopicDemoScaffold(
        description = "@Immutable data and @Stable types help the compiler skip children " +
            "when inputs did not change. Parent tick recomposes this scope; ChildWithImmutable " +
            "can be skipped if [user] is unchanged. StableCounter mutates via Snapshot state.",
    ) {
        Text("parentTick = $parentTick", style = MaterialTheme.typography.titleMedium)
        ChildWithImmutable(user = user)
        Text("stable counter = ${counter.value}", style = MaterialTheme.typography.titleMedium)
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(onClick = { parentTick++ }) { Text("Recompose parent") }
            Button(onClick = { counter.inc() }) { Text("Inc stable counter") }
        }
    }
}

@Composable
private fun ChildWithImmutable(user: ImmutableUser) {
    Text("immutable user = ${user.name}", style = MaterialTheme.typography.bodyLarge)
}
