package com.playground.android.topics.graphicslayer

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.dp
import com.playground.android.topics.common.TopicDemoScaffold

/**
 * Ponto de entrevista:
 * - graphicsLayer { }: transform/alpha/clip na draw layer sem mudar o layout size.
 * - drawWithContent { }: draw custom em torno/no lugar do content filho (overlays, fades).
 */
@Composable
fun GraphicsLayerScreen() {
    var rotation by remember { mutableFloatStateOf(0f) }

    TopicDemoScaffold(
        description = "graphicsLayer rotaciona/escala sem um novo measure pass — os " +
            "bounds de layout ficam iguais. drawWithContent desenha uma borda depois do child. " +
            "Toque para rotacionar.",
    ) {
        Box(
            modifier = Modifier
                .size(120.dp)
                .graphicsLayer {
                    rotationZ = rotation
                    shadowElevation = 8f
                }
                .drawWithContent {
                    drawContent()
                    drawRect(Color.White.copy(alpha = 0.25f))
                }
                .background(Color(0xFF1565C0)),
            contentAlignment = Alignment.Center,
        ) {
            Text("Layer", color = Color.White, style = MaterialTheme.typography.titleMedium)
        }
        Button(onClick = { rotation = (rotation + 15f) % 360f }) {
            Text("Rotate +15° (now ${rotation.toInt()}°)")
        }
    }
}
