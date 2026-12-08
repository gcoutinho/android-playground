package com.playground.android.topics.itemanimations

import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.playground.android.topics.common.TopicDemoScaffold

/**
 * Ponto de entrevista: Modifier.animateItem() (foundation) anima placement /
 * appearance / disappearance de items em Lazy lists quando o dataset muda. Keys são obrigatórias
 * para o Compose saber qual item moveu vs foi inserido.
 */
@Composable
fun ItemAnimationsScreen() {
    val items = remember { mutableStateListOf("Alpha", "Beta", "Gamma") }
    var next by remember { mutableIntStateOf(1) }

    TopicDemoScaffold(
        description = "Lazy items com Modifier.animateItem() animam inserts, removals " +
            "e moves. Keys estáveis são obrigatórias. Add / shuffle / remove para ver a " +
            "placement animation.",
    ) {
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(
                onClick = {
                    items.add(0, "New $next")
                    next++
                },
            ) { Text("Add") }
            Button(
                onClick = { if (items.isNotEmpty()) items.removeAt(0) },
            ) { Text("Remove first") }
            Button(
                onClick = { items.shuffle() },
            ) { Text("Shuffle") }
        }
        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(max = 240.dp),
        ) {
            items(items, key = { it }) { label ->
                Text(
                    text = label,
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier
                        .animateItem(placementSpec = tween(300))
                        .fillMaxWidth()
                        .padding(vertical = 12.dp),
                )
            }
        }
    }
}
