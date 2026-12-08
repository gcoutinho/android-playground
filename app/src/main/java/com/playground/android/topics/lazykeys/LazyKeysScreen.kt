package com.playground.android.topics.lazykeys

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.playground.android.topics.common.TopicDemoScaffold

private data class RowItem(val id: String, val kind: String, val label: String)

/**
 * Interview point:
 * - key: stable identity so items keep state / scroll position when the list reorders.
 * - contentType: helps item reuse pools when multiple item layouts exist.
 */
@Composable
fun LazyKeysScreen() {
    val rows = remember {
        listOf(
            RowItem("1", "header", "Section A"),
            RowItem("2", "body", "Item one"),
            RowItem("3", "body", "Item two"),
            RowItem("4", "header", "Section B"),
            RowItem("5", "body", "Item three"),
        )
    }

    TopicDemoScaffold(
        description = "Pass key = stable id so Compose matches items across updates. " +
            "contentType groups similar layouts for better recycling. Without keys, " +
            "reorders can reuse the wrong item state.",
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(max = 280.dp),
        ) {
            items(
                items = rows,
                key = { it.id },
                contentType = { it.kind },
            ) { row ->
                Text(
                    text = "${row.kind}: ${row.label}",
                    style = if (row.kind == "header") {
                        MaterialTheme.typography.titleMedium
                    } else {
                        MaterialTheme.typography.bodyLarge
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 10.dp, horizontal = 4.dp),
                )
                HorizontalDivider()
            }
        }
    }
}
