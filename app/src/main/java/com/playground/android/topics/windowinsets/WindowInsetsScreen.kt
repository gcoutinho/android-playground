package com.playground.android.topics.windowinsets

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.dp
import com.playground.android.topics.common.TopicDemoScaffold

/**
 * Ponto de entrevista: edge-to-edge desenha atrás das system bars; você deve pad/consumir insets.
 * Scaffold cobre muitos casos; WindowInsets.statusBars / navigationBars crus para UI custom.
 * MainActivity já chama enableEdgeToEdge().
 */
@Composable
fun WindowInsetsScreen() {
    val density = LocalDensity.current
    val statusPx = WindowInsets.statusBars.getTop(density)
    val navPx = WindowInsets.navigationBars.getBottom(density)

    TopicDemoScaffold(
        description = "O app usa enableEdgeToEdge(). Os sizes de inset de statusBars/navigationBars " +
            "aparecem abaixo. statusBarsPadding() / windowInsetsPadding empurram o content para fora " +
            "das system bars. Prefira Scaffold contentWindowInsets ao usar Material.",
    ) {
        Text(
            "statusBars top = ${statusPx}px · navigationBars bottom = ${navPx}px",
            style = MaterialTheme.typography.bodyLarge,
        )
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFF1565C0))
                .statusBarsPadding()
                .padding(12.dp),
        ) {
            Text("Padded by statusBars", color = Color.White)
        }
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.surfaceVariant)
                .windowInsetsPadding(WindowInsets.navigationBars)
                .padding(12.dp),
        ) {
            Text("Padded by navigationBars")
        }
    }
}
