package com.playground.android.topics.testing

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import com.playground.android.topics.common.TopicDemoScaffold

/**
 * Interview point (instrumentation / JVM Compose tests):
 * - createComposeRule() / createAndroidComposeRule() host content under test.
 * - onNodeWithTag / onNodeWithText + assertIsDisplayed / performClick.
 * - waitForIdle() / waitUntil { } for recomposition & animations.
 * - Prefer semantics (testTag, contentDescription) over digging into internals.
 * This screen is a demo of the semantics surface — not a running test harness.
 */
@Composable
fun TestingComposeScreen() {
    var count by remember { mutableIntStateOf(0) }

    TopicDemoScaffold(
        description = "Compose UI tests find nodes via semantics. testTag(\"counter\") " +
            "and contentDescription power onNodeWithTag / onNodeWithContentDescription. " +
            "In tests: composeRule.setContent { … }; onNodeWithTag(\"inc\").performClick(); " +
            "onNodeWithTag(\"counter\").assertTextEquals(…); waitForIdle().",
    ) {
        Text(
            text = "count = $count",
            style = MaterialTheme.typography.headlineSmall,
            modifier = Modifier
                .testTag("counter")
                .semantics { contentDescription = "Counter value $count" },
        )
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(
                onClick = { count++ },
                modifier = Modifier.testTag("inc"),
            ) { Text("Inc") }
            Button(
                onClick = { count = 0 },
                modifier = Modifier.testTag("reset"),
            ) { Text("Reset") }
        }
    }
}
