package com.playground.android.topics.intrinsics

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.playground.android.topics.common.TopicDemoScaffold

/**
 * Interview point: Intrinsic measurements query children's min/max width/height
 * *before* the final measure pass. Row(Modifier.height(IntrinsicSize.Min)) makes
 * all children share the tallest child's min intrinsic height — classic equal-height divider.
 */
@Composable
fun IntrinsicsScreen() {
    TopicDemoScaffold(
        description = "IntrinsicSize.Min on a Row height asks children for min intrinsic " +
            "height, then measures everyone with that fixed height. The divider stretches " +
            "to match the taller text without a second layout pass from you.",
    ) {
        Row(
            modifier = Modifier
                .height(IntrinsicSize.Min)
                .background(MaterialTheme.colorScheme.surfaceVariant)
                .padding(8.dp),
        ) {
            Text(
                "Short",
                modifier = Modifier.padding(8.dp),
            )
            Box(
                modifier = Modifier
                    .width(2.dp)
                    .fillMaxHeight()
                    .background(Color(0xFF1565C0)),
            )
            Text(
                "Much taller\nmulti-line\ncontent",
                modifier = Modifier.padding(8.dp),
            )
        }
    }
}
