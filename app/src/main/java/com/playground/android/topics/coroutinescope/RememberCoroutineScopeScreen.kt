package com.playground.android.topics.coroutinescope

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.unit.dp
import com.playground.android.topics.common.TopicDemoScaffold
import com.playground.android.topics.common.commerce.sampleProducts
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

/**
 * Interview point: rememberCoroutineScope() returns a CoroutineScope cancelled when
 * this call leaves the composition. Use it to launch from *event callbacks*
 * (onClick), not during composition. Prefer LaunchedEffect for work that should
 * start automatically when entering composition / keys change.
 *
 * Commerce analogy: Add to cart — show snackbar from the button click scope.
 */
@Composable
fun RememberCoroutineScopeScreen() {
    val product = sampleProducts[0]
    val scope = rememberCoroutineScope()
    val snackbar = remember { SnackbarHostState() }
    var status by remember { mutableStateOf("idle") }

    TopicDemoScaffold(
        description = "Add to cart uses rememberCoroutineScope from onClick. Tap Add: a short " +
            "job runs then shows a snackbar. Navigate Back while it runs — the job is " +
            "cancelled with the scope.",
    ) {
        Text(
            "${product.name}",
            style = MaterialTheme.typography.titleLarge,
        )
        Text(status, style = MaterialTheme.typography.bodyLarge)
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(
                onClick = {
                    // Event-driven launch — correct use of rememberCoroutineScope.
                    scope.launch {
                        status = "adding…"
                        delay(800)
                        status = "added"
                        snackbar.showSnackbar("Added ${product.name} to cart")
                    }
                },
            ) { Text("Add to cart") }
        }
        SnackbarHost(hostState = snackbar)
    }
}
