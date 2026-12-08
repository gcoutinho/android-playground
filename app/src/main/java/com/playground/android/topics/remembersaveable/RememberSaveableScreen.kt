package com.playground.android.topics.remembersaveable

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.unit.dp
import com.playground.android.topics.common.TopicDemoScaffold
import com.playground.android.topics.common.commerce.sampleProducts

/**
 * Ponto de entrevista: ambas as APIs mantêm state entre recompositions.
 * Só [rememberSaveable] sobrevive à recreation da Activity (rotação) via SavedStateRegistry.
 * Process death exige um tipo compatível com Saver (primitives/Bundles funcionam out of the box).
 *
 * Analogia de commerce: qty da linha do cart — qty efêmera de UI vs qty que deve sobreviver à rotação.
 */
@Composable
fun RememberSaveableScreen() {
    val product = sampleProducts.first()
    // Sobrevive só à recomposition — perdido em config change (como draft qty ainda não persistida).
    var rememberQty by remember { mutableIntStateOf(1) }
    // Sobrevive à recomposition + config change (e process death para Int).
    var saveableQty by rememberSaveable { mutableIntStateOf(1) }

    TopicDemoScaffold(
        description = "Qty do cart para ${product.name}. remember mantém a qty entre recompositions " +
            "na mesma instância da Activity. rememberSaveable também restaura após rotação / " +
            "process death. Gire o device e compare os dois steppers.",
    ) {
        Text(
            "remember qty = $rememberQty",
            style = MaterialTheme.typography.titleLarge,
        )
        Text(
            "rememberSaveable qty = $saveableQty",
            style = MaterialTheme.typography.titleLarge,
        )
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(onClick = { rememberQty++ }) { Text("+ remember") }
            Button(onClick = { saveableQty++ }) { Text("+ saveable") }
        }
    }
}
