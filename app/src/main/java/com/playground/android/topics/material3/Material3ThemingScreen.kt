package com.playground.android.topics.material3

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.playground.android.topics.common.TopicDemoScaffold

/**
 * Interview point: MaterialTheme provides ColorScheme + Typography + Shapes via
 * CompositionLocals. Dynamic color (Android 12+) builds a scheme from the wallpaper;
 * fall back to static light/dark schemes. Prefer theme tokens over hard-coded colors.
 */
@Composable
fun Material3ThemingScreen() {
    var dark by remember { mutableStateOf(false) }
    val scheme = if (dark) {
        darkColorScheme(primary = Color(0xFF90CAF9))
    } else {
        lightColorScheme(primary = Color(0xFF1565C0))
    }

    TopicDemoScaffold(
        description = "Nested MaterialTheme overrides ColorScheme for descendants. " +
            "Toggle light/dark local scheme — Text/Button pick up primary via tokens, " +
            "not raw hex in call sites.",
    ) {
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(onClick = { dark = !dark }) {
                Text(if (dark) "Use light scheme" else "Use dark scheme")
            }
        }
        MaterialTheme(colorScheme = scheme) {
            Text(
                "primary-colored title",
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.primary,
            )
            Button(onClick = {}) { Text("Themed button") }
            Text(
                "onSurfaceVariant body",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}
