package com.playground.android.topics.composablevsregular

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.playground.android.topics.common.TopicDemoScaffold

/**
 * Interview point: @Composable functions may only be called from other composables
 * (or setContent). They participate in the slot table / restart groups. Regular
 * functions are plain Kotlin — fine for pure logic, formatting, and non-UI helpers.
 * Calling a composable from a regular function is a compiler error.
 */
@Composable
fun ComposableVsRegularScreen() {
    val label = formatCount(3) // regular OK anywhere

    TopicDemoScaffold(
        description = "@Composable = UI builder with a call position in the composition. " +
            "Regular functions hold logic with no slot identity. Use composables for UI; " +
            "use regular functions for pure transforms (like formatCount below).",
    ) {
        Greeting(name = "Compose")
        Text(label, style = MaterialTheme.typography.bodyLarge)
    }
}

@Composable
private fun Greeting(name: String) {
    // Restart group: can recompose independently when its inputs change.
    Text("Hello, $name", style = MaterialTheme.typography.headlineSmall)
}

/** Pure helper — not a composable; no composition identity. */
private fun formatCount(n: Int): String = "formatCount($n) → ${n * 10}"
