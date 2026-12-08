package com.playground.android.topics.coroutinescope

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.unit.dp
import com.playground.android.topics.common.TopicDemoScaffold
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

/**
 * Interview point: rememberCoroutineScope() returns a CoroutineScope cancelled when
 * this call leaves the composition. Use it to launch from *event callbacks*
 * (onClick), not during composition. Prefer LaunchedEffect for work that should
 * start automatically when entering composition / keys change.
 */
@Composable
fun RememberCoroutineScopeScreen() {
    val scope = rememberCoroutineScope()
    var status by remember { mutableStateOf("idle") }

    TopicDemoScaffold(
        description = "rememberCoroutineScope ties launches to leaving composition. " +
            "Tap Start: a job runs for 2s. Navigate Back while it runs — the job is " +
            "cancelled with the scope (status may freeze mid-flight).",
    ) {
        Text(status, style = MaterialTheme.typography.titleLarge)
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(
                onClick = {
                    // Event-driven launch — correct use of rememberCoroutineScope.
                    scope.launch {
                        status = "running…"
                        delay(2000)
                        status = "done"
                    }
                },
            ) { Text("Start 2s job") }
        }
    }
}
