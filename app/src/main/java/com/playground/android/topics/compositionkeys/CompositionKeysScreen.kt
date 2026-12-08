package com.playground.android.topics.compositionkeys

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.unit.dp
import com.playground.android.topics.common.TopicDemoScaffold

/**
 * Interview point: key(id) { } assigns composition identity. When the key changes,
 * Compose disposes the old group and starts fresh (remember resets). Use when the
 * same call site should represent a different logical entity (selected tab, user id).
 */
@Composable
fun CompositionKeysScreen() {
    var userId by remember { mutableIntStateOf(1) }

    TopicDemoScaffold(
        description = "UserCard is called from the same place, but key(userId) resets its " +
            "remembered draft when the id changes. Switch user: draft goes back to empty.",
    ) {
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(onClick = { userId = 1 }) { Text("User 1") }
            Button(onClick = { userId = 2 }) { Text("User 2") }
        }
        key(userId) {
            UserCard(userId = userId)
        }
    }
}

@Composable
private fun UserCard(userId: Int) {
    var draft by remember { mutableStateOf("") }
    Text("Editing user #$userId", style = MaterialTheme.typography.titleMedium)
    Text(
        "draft (remembered) = '${draft.ifEmpty { "…" }}'",
        style = MaterialTheme.typography.bodyLarge,
    )
    Button(onClick = { draft += "x" }) { Text("Append to draft") }
}
