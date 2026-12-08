package com.playground.android.topics.statefulstateless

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
 * Ponto de entrevista: exponha um overload stateless (parameters) para controle/testes,
 * e um wrapper stateful de conveniência que guarda remember { } internamente.
 * Padrão: fun Foo(state, onEvent) + fun Foo() { var s by remember…; Foo(s, …) }.
 */
@Composable
fun StatefulStatelessScreen() {
    TopicDemoScaffold(
        description = "NameBadgeStateful possui seu próprio toggle de texto. NameBadgeStateless " +
            "recebe value + callback — reutilizável e amigável a preview. Prefira oferecer os dois.",
    ) {
        Text("Stateful wrapper", style = MaterialTheme.typography.labelLarge)
        NameBadgeStateful()
        Text("Stateless (hoisted here)", style = MaterialTheme.typography.labelLarge)
        var clicks by remember { mutableIntStateOf(0) }
        NameBadgeStateless(
            label = "clicks = $clicks",
            onClick = { clicks++ },
        )
    }
}

@Composable
private fun NameBadgeStateful() {
    var on by remember { mutableIntStateOf(0) }
    // API stateful delega para a stateless.
    NameBadgeStateless(
        label = if (on % 2 == 0) "Hello" else "World",
        onClick = { on++ },
    )
}

@Composable
private fun NameBadgeStateless(label: String, onClick: () -> Unit) {
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(label, style = MaterialTheme.typography.titleLarge)
        Button(onClick = onClick) { Text("Toggle") }
    }
}
