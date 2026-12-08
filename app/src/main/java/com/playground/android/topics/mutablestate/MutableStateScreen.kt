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
 * Interview point: mutableStateOf boxes the value (allocation for primitives).
 * Prefer mutableIntStateOf / mutableLongStateOf / mutableFloatStateOf / mutableDoubleStateOf
 * for hot primitive state to avoid boxing in the snapshot system.
 *
 * Commerce analogy: cart line quantity is a hot Int path — prefer mutableIntStateOf.
 */
@Composable
fun MutableStateScreen() {
    val product = sampleProducts.first()
    // Boxed Int inside SnapshotMutableState
    var boxedQty by remember { mutableStateOf(1) }
    // Primitive SnapshotMutableIntState — no boxing on read/write
    var primitiveQty by remember { mutableIntStateOf(1) }

    TopicDemoScaffold(
        description = "Cart qty for ${product.name}. mutableStateOf(1) stores an Int as a " +
            "boxed value. mutableIntStateOf(1) uses a primitive SnapshotMutableIntState. " +
            "Behavior is the same; prefer primitive APIs for qty steppers and similar hot paths.",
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
