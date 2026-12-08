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
 * Ponto de entrevista: SubcomposeLayout pode compor *alguns* children, medi-los e depois
 * compor outros usando essa informação (ex.: slots do Scaffold, LazyList). Layout regular
 * precisa conhecer todos os children de antemão antes do measure.
 */
@Composable
fun SubcomposeLayoutScreen() {
    TopicDemoScaffold(
        description = "Este SubcomposeLayout mede um 'header' primeiro e depois compõe um " +
            "'body' cuja min height depende da height medida do header — algo que um " +
            "Layout de um único pass não faz sem truques de intrinsic.",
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
