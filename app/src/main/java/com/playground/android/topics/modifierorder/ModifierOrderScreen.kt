package com.playground.android.topics.modifierorder

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.playground.android.topics.common.TopicDemoScaffold

/**
 * Interview point: Modifiers are applied left-to-right / outer-to-inner for layout.
 * padding → background paints inside the padding; background → padding paints under it.
 * Order changes size, hit-testing, and drawing.
 */
@Composable
fun ModifierOrderScreen() {
    TopicDemoScaffold(
        description = "Modifier chain order matters. Top: padding then background " +
            "(colored area is content-sized). Bottom: background then padding " +
            "(color fills the padded outer size). Same modifiers, different visuals.",
    ) {
        Text("padding → background", style = MaterialTheme.typography.labelLarge)
        Box(
            modifier = Modifier
                .padding(16.dp)
                .background(Color(0xFF1565C0))
                .size(80.dp),
            contentAlignment = Alignment.Center,
        ) {
            Text("A", color = Color.White)
        }

        Text("background → padding", style = MaterialTheme.typography.labelLarge)
        Box(
            modifier = Modifier
                .background(Color(0xFF1565C0))
                .padding(16.dp)
                .size(80.dp),
            contentAlignment = Alignment.Center,
        ) {
            Text("B", color = Color.White)
        }
    }
}
