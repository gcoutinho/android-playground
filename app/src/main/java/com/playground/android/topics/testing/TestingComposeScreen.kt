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
 * Ponto de entrevista (instrumentation / testes JVM Compose):
 * - createComposeRule() / createAndroidComposeRule() hospedam o content sob teste.
 * - onNodeWithTag / onNodeWithText + assertIsDisplayed / performClick.
 * - waitForIdle() / waitUntil { } para recomposition & animations.
 * - Prefira semantics (testTag, contentDescription) a cavar internals.
 * Esta screen é um demo da superfície de semantics — não um test harness em execução.
 */
@Composable
fun TestingComposeScreen() {
    var count by remember { mutableIntStateOf(0) }

    TopicDemoScaffold(
        description = "Testes de Compose UI encontram nodes via semantics. testTag(\"counter\") " +
            "e contentDescription alimentam onNodeWithTag / onNodeWithContentDescription. " +
            "Nos testes: composeRule.setContent { … }; onNodeWithTag(\"inc\").performClick(); " +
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
