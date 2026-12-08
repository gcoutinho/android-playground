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
 * Interview point: edge-to-edge draws behind system bars; you must pad/consume insets.
 * Scaffold handles many cases; raw WindowInsets.statusBars / navigationBars for custom UI.
 * MainActivity already calls enableEdgeToEdge().
 */
@Composable
fun WindowInsetsScreen() {
    val density = LocalDensity.current
    val statusPx = WindowInsets.statusBars.getTop(density)
    val navPx = WindowInsets.navigationBars.getBottom(density)

    TopicDemoScaffold(
        description = "App uses enableEdgeToEdge(). statusBars/navigationBars inset sizes " +
            "are shown below. statusBarsPadding() / windowInsetsPadding push content out " +
            "of the system bars. Prefer Scaffold contentWindowInsets when using Material.",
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
