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
 * Interview point: both APIs keep state across recomposition.
 * Only [rememberSaveable] survives Activity recreation (rotation) via SavedStateRegistry.
 * Process death needs a Saver-compatible type (primitives/Bundles work out of the box).
 *
 * Commerce analogy: cart line quantity — ephemeral UI qty vs qty that must survive rotation.
 */
@Composable
fun RememberSaveableScreen() {
    val product = sampleProducts.first()
    // Survives recomposition only — lost on config change (like a draft qty not yet persisted).
    var rememberQty by remember { mutableIntStateOf(1) }
    // Survives recomposition + config change (and process death for Int).
    var saveableQty by rememberSaveable { mutableIntStateOf(1) }

    TopicDemoScaffold(
        description = "Cart qty for ${product.name}. remember keeps qty across recompositions " +
            "in the same Activity instance. rememberSaveable also restores after rotation / " +
            "process death. Rotate the device and compare the two steppers.",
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
