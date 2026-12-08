package com.playground.android.topics.recompositionscope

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
 * Ponto de entrevista: recomposition é scoped ao restartable group mais próximo que leu
 * o state alterado — tipicamente uma function @Composable. Extrair children limita
 * quanto da tree roda de novo. Ler state em um parent amplo invalida esse parent.
 */
@Composable
fun RecompositionScopeScreen() {
    TopicDemoScaffold(
        description = "State fica dentro de EagerParent vs IsolatedChild. " +
            "Incrementar o state isolado deve reiniciar só o group de IsolatedChild, " +
            "não o sibling. (Use Layout Inspector / contagens de recompose no debug real.)",
    ) {
        EagerParent()
        IsolatedChild()
    }
}

@Composable
private fun EagerParent() {
    var parentCount by remember { mutableIntStateOf(0) }
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text("parentCount = $parentCount", style = MaterialTheme.typography.titleMedium)
        // Ler parentCount aqui significa que o EagerParent inteiro reinicia na mudança.
        Text("sibling under parent", style = MaterialTheme.typography.bodyMedium)
        Button(onClick = { parentCount++ }) { Text("Inc parent") }
    }
}

@Composable
private fun IsolatedChild() {
    var childCount by remember { mutableIntStateOf(0) }
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        Text("childCount = $childCount", style = MaterialTheme.typography.titleMedium)
        Button(onClick = { childCount++ }) { Text("Inc child") }
    }
}
