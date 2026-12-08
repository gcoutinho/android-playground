package com.playground.android.topics.mutablestate

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.unit.dp
import com.playground.android.topics.common.TopicDemoScaffold
import com.playground.android.topics.common.commerce.sampleProducts

/**
 * Ponto de entrevista: mutableStateOf faz boxing do valor (alocação para primitives).
 * Prefira mutableIntStateOf / mutableLongStateOf / mutableFloatStateOf / mutableDoubleStateOf
 * para state primitivo quente, evitando boxing no snapshot system.
 *
 * Analogia de commerce: qty da linha do cart é um path Int quente — prefira mutableIntStateOf.
 */
@Composable
fun MutableStateScreen() {
    val product = sampleProducts.first()
    // Int boxed dentro de SnapshotMutableState
    var boxedQty by remember { mutableStateOf(1) }
    // SnapshotMutableIntState primitivo — sem boxing em read/write
    var primitiveQty by remember { mutableIntStateOf(1) }

    TopicDemoScaffold(
        description = "Qty do cart para ${product.name}. mutableStateOf(1) guarda um Int como " +
            "valor boxed. mutableIntStateOf(1) usa um SnapshotMutableIntState primitivo. " +
            "O comportamento é o mesmo; prefira as APIs primitivas para steppers de qty e paths quentes.",
    ) {
        Text(
            "mutableStateOf qty = $boxedQty",
            style = MaterialTheme.typography.titleLarge,
        )
        Text(
            "mutableIntStateOf qty = $primitiveQty",
            style = MaterialTheme.typography.titleLarge,
        )
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(onClick = { boxedQty++ }) { Text("+ boxed") }
            Button(onClick = { primitiveQty++ }) { Text("+ primitive") }
        }
    }
}
