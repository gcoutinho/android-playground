package com.playground.android.topics.subcomposelayout

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.SubcomposeLayout
import androidx.compose.ui.unit.dp
import com.playground.android.topics.common.TopicDemoScaffold

/**
 * Interview point: SubcomposeLayout can compose *some* children, measure them, then
 * compose others using that information (e.g. Scaffold slots, LazyList). Regular Layout
 * must know all children up front before measure.
 */
@Composable
fun SubcomposeLayoutScreen() {
    TopicDemoScaffold(
        description = "This SubcomposeLayout measures a 'header' first, then composes a " +
            "'body' whose min height depends on the header's measured height — something " +
            "a single-pass Layout cannot do without intrinsic tricks.",
    ) {
        SubcomposeLayout(modifier = Modifier.fillMaxWidth()) { constraints ->
            val headerPlaceables = subcompose("header") {
                Text(
                    "Measured header",
                    modifier = Modifier
                        .background(Color(0xFF1565C0))
                        .padding(12.dp),
                    color = Color.White,
                )
            }.map { it.measure(constraints) }

            val headerHeight = headerPlaceables.maxOfOrNull { it.height } ?: 0

            val bodyPlaceables = subcompose("body") {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(MaterialTheme.colorScheme.surfaceVariant)
                        .padding(12.dp),
                ) {
                    Text("Body min height follows header ($headerHeight px)")
                }
            }.map {
                it.measure(
                    constraints.copy(
                        minHeight = headerHeight,
                        maxHeight = constraints.maxHeight,
                    ),
                )
            }

            val width = constraints.maxWidth
            val height = headerHeight + (bodyPlaceables.maxOfOrNull { it.height } ?: 0)
            layout(width, height) {
                var y = 0
                headerPlaceables.forEach {
                    it.placeRelative(0, y)
                    y += it.height
                }
                bodyPlaceables.forEach { it.placeRelative(0, y) }
            }
        }
    }
}
