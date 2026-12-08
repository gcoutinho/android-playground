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
 * Ponto de entrevista: key(id) { } atribui identity de composition. Quando a key muda,
 * o Compose faz dispose do group antigo e começa de novo (remember reseta). Use quando o
 * mesmo call site deve representar outra entidade lógica (selected tab, user id).
 */
@Composable
fun CompositionKeysScreen() {
    var userId by remember { mutableIntStateOf(1) }

    TopicDemoScaffold(
        description = "UserCard é chamado do mesmo lugar, mas key(userId) reseta o " +
            "draft em remember quando o id muda. Troque de user: o draft volta a vazio.",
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
