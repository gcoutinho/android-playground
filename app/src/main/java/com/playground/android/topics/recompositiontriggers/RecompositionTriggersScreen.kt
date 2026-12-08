package com.playground.android.topics.recompositiontriggers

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
 * Ponto de entrevista: ler State durante a composition inscreve aquele scope.
 * Escrever pelo setter invalida esses readers → recomposition.
 * Código que nunca lê o state não recompõe quando ele muda.
 */
@Composable
fun RecompositionTriggersScreen() {
    var count by remember { mutableIntStateOf(0) }
    var other by remember { mutableIntStateOf(0) }

    TopicDemoScaffold(
        description = "Um composable recompõe quando o State que ele leu na última composition " +
            "muda. Incrementar count: só readers de count atualizam. Incrementar other: só " +
            "readers de other atualizam. Quem não lê permanece estável.",
    ) {
        // Este Text leu `count` → inscrito em count
        CountReader(count = count)
        // Sibling nunca lê count → não recompõe quando count muda
        StaticLabel()
        OtherReader(other = other)
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(onClick = { count++ }) { Text("Inc count") }
            Button(onClick = { other++ }) { Text("Inc other") }
        }
    }
}

@Composable
private fun CountReader(count: Int) {
    Text("count reader = $count", style = MaterialTheme.typography.titleMedium)
}

@Composable
private fun OtherReader(other: Int) {
    Text("other reader = $other", style = MaterialTheme.typography.titleMedium)
}

@Composable
private fun StaticLabel() {
    // Sem reads de State aqui — estável entre mudanças de count/other, salvo se o parent invalidar.
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text(
            "StaticLabel — no state read",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}
