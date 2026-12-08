package com.playground.android.topics.gestures

import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import com.playground.android.topics.common.TopicDemoScaffold
import kotlin.math.roundToInt

/**
 * Ponto de entrevista: pointerInput + detectTapGestures / detectDragGestures participam
 * da gesture arena. Prefira modifiers de alto nível (clickable, draggable) quando bastarem;
 * desça para pointerInput em multitouch custom / timing de press.
 */
@Composable
fun GesturesScreen() {
    var lastTap by remember { mutableStateOf("tap here") }
    var offset by remember { mutableStateOf(Offset.Zero) }

    TopicDemoScaffold(
        description = "Box de cima: detectTapGestures (tap / long-press). De baixo: " +
            "detectDragGestures move o quadrado. Ambos usam Modifier.pointerInput.",
    ) {
        Text(lastTap, style = MaterialTheme.typography.titleMedium)
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(80.dp)
                .background(MaterialTheme.colorScheme.surfaceVariant)
                .pointerInput(Unit) {
                    detectTapGestures(
                        onTap = { lastTap = "tap @ ${it.x.toInt()},${it.y.toInt()}" },
                        onLongPress = { lastTap = "long-press" },
                    )
                },
        )
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(160.dp)
                .background(MaterialTheme.colorScheme.surfaceVariant),
        ) {
            Box(
                modifier = Modifier
                    .offset { IntOffset(offset.x.roundToInt(), offset.y.roundToInt()) }
                    .size(56.dp)
                    .background(Color(0xFF1565C0))
                    .pointerInput(Unit) {
                        detectDragGestures { change, dragAmount ->
                            change.consume()
                            offset += dragAmount
                        }
                    },
            )
        }
    }
}
