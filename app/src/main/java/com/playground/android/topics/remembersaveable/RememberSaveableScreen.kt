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

/**
 * Interview point: both APIs keep state across recomposition.
 * Only [rememberSaveable] survives Activity recreation (rotation) via SavedStateRegistry.
 * Process death needs a Saver-compatible type (primitives/Bundles work out of the box).
 */
@Composable
fun RememberSaveableScreen() {
    // Survives recomposition only — lost on config change.
    var rememberCount by remember { mutableIntStateOf(0) }
    // Survives recomposition + config change (and process death for Int).
    var saveableCount by rememberSaveable { mutableIntStateOf(0) }

    TopicDemoScaffold(
        description = "remember keeps state across recompositions in the same Activity " +
            "instance. rememberSaveable also restores after rotation / process death. " +
            "Rotate the device and compare the two counters.",
    ) {
        Text("remember = $rememberCount", style = MaterialTheme.typography.titleLarge)
        Text("rememberSaveable = $saveableCount", style = MaterialTheme.typography.titleLarge)
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(onClick = { rememberCount++ }) { Text("Inc remember") }
            Button(onClick = { saveableCount++ }) { Text("Inc saveable") }
        }
    }
}
