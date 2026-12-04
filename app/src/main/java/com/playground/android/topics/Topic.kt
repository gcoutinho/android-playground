package com.playground.android.topics

import androidx.compose.runtime.Composable
import com.playground.android.topics.composestate.ComposeStateScreen

/**
 * Registry entry for a playground sample.
 *
 * Pattern for new topics:
 * 1. Package under `com.playground.android.topics.<name>`
 * 2. Screen composable
 * 3. One entry in [Topics]
 */
data class Topic(
    val id: String,
    val title: String,
    val summary: String,
    val content: @Composable () -> Unit,
)

object Topics {
    val all: List<Topic> = listOf(
        Topic(
            id = "compose-state",
            title = "Compose state",
            summary = "remember, mutableStateOf, and what triggers recomposition",
            content = { ComposeStateScreen() },
        ),
    )

    fun find(id: String): Topic? = all.find { it.id == id }
}
