package com.playground.android.topics.compositionlocal

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.unit.dp
import com.playground.android.topics.common.TopicDemoScaffold

// compositionLocalOf: consumers recompoem quando o valor fornecido muda.
// staticCompositionLocalOf: para valores que mudam pouco (theme); menos invalidations.
private val LocalUserName = compositionLocalOf { "guest" }

/**
 * Ponto de entrevista: CompositionLocals passam valores implícitos pela tree sem
 * encadear parameters. Prefira params explícitos para dados de negócio; Locals para
 * concerns ambient de theme/spacing/navigator.
 */
@Composable
fun CompositionLocalScreen() {
    var name by remember { mutableStateOf("Alex") }

    TopicDemoScaffold(
        description = "CompositionLocalProvider define um valor ambient. Descendentes " +
            "chamam LocalX.current. Mudar o valor fornecido recompõe consumers " +
            "(compositionLocalOf). Alterne o name para ver Child atualizar sem props.",
    ) {
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(onClick = { name = if (name == "Alex") "Sam" else "Alex" }) {
                Text("Toggle provider name")
            }
        }
        CompositionLocalProvider(LocalUserName provides name) {
            Child()
        }
        // Fora do provider → default "guest"
        Text(
            "Outside provider: ${LocalUserName.current}",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}

@Composable
private fun Child() {
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text(
            "Child sees LocalUserName = ${LocalUserName.current}",
            style = MaterialTheme.typography.titleMedium,
        )
    }
}
