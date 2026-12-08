package com.playground.android.topics.phases

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.layout
import androidx.compose.ui.unit.dp
import com.playground.android.topics.common.TopicDemoScaffold

/**
 * Ponto de entrevista — três phases por frame (podem reiniciar as anteriores se preciso):
 * 1) Composition: constrói/atualiza a UI tree (roda @Composable).
 * 2) Layout: measure & place (LayoutModifier / MeasurePolicy).
 * 3) Drawing: emite comandos de draw (DrawModifier).
 * Reads de State em layout/draw inscrevem essas phases sem recompor quando possível.
 */
@Composable
fun PhasesScreen() {
    var colorTick by remember { mutableIntStateOf(0) }
    val color = if (colorTick % 2 == 0) Color(0xFF1565C0) else Color(0xFF2E7D32)

    TopicDemoScaffold(
        description = "Composition constrói a tree, Layout faz measure/place, Drawing pinta. " +
            "Toggle da cor: composition atualiza state; drawBehind roda na draw phase. " +
            "O bloco de layout custom roda na layout phase.",
    ) {
        Text("colorTick = $colorTick", style = MaterialTheme.typography.titleMedium)
        Box(
            modifier = Modifier
                .layout { measurable, constraints ->
                    // Layout phase: measure depois place.
                    val placeable = measurable.measure(constraints)
                    layout(placeable.width, placeable.height) {
                        placeable.place(0, 0)
                    }
                }
                .size(96.dp)
                .drawBehind {
                    // Draw phase.
                    drawRect(color)
                },
        )
        Button(onClick = { colorTick++ }) { Text("Toggle draw color") }
    }
}
