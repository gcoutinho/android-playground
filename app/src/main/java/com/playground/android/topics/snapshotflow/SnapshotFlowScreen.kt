package com.playground.android.topics.snapshotflow

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.unit.dp
import com.playground.android.topics.common.TopicDemoScaffold
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map

/**
 * Ponto de entrevista: snapshotFlow { } lê Compose state e emite em um Flow sempre que
 * essas reads mudam dentro de um snapshot. Ponte UI state → operadores / collectors de Flow.
 */
@Composable
fun SnapshotFlowScreen() {
    var count by remember { mutableIntStateOf(0) }
    var lastEven by remember { mutableStateOf("—") }

    LaunchedEffect(Unit) {
        snapshotFlow { count }
            .map { it % 2 == 0 }
            .distinctUntilChanged()
            .collect { even ->
                lastEven = if (even) "even" else "odd"
            }
    }

    TopicDemoScaffold(
        description = "snapshotFlow transforma Compose State reads em emissões de Flow. " +
            "Aqui mapeamos paridade e usamos distinctUntilChanged para o label atualizar só " +
            "quando even/odd vira.",
    ) {
        Text("count = $count", style = MaterialTheme.typography.titleLarge)
        Text("flow saw: $lastEven", style = MaterialTheme.typography.titleMedium)
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(onClick = { count++ }) { Text("Increment") }
        }
    }
}
