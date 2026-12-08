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

// compositionLocalOf: consumers recompose when the provided value changes.
// staticCompositionLocalOf: for rarely changing values (theme); fewer invalidations.
private val LocalUserName = compositionLocalOf { "guest" }

/**
 * Interview point: CompositionLocals pass implicit values down the tree without
 * parameter plumbing. Prefer explicit params for app business data; Locals for
 * theme/spacing/navigator-style ambient concerns.
 */
@Composable
fun CompositionLocalScreen() {
    var name by remember { mutableStateOf("Alex") }

    TopicDemoScaffold(
        description = "CompositionLocalProvider sets an ambient value. Descendants " +
            "call LocalX.current. Changing the provided value recomposes consumers " +
            "(compositionLocalOf). Toggle the name to see Child update without props.",
    ) {
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(onClick = { name = if (name == "Alex") "Sam" else "Alex" }) {
                Text("Toggle provider name")
            }
        }
        CompositionLocalProvider(LocalUserName provides name) {
            Child()
        }
        // Outside provider → default "guest"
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
