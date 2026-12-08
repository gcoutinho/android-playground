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
 * Ponto de entrevista: Intrinsic measurements consultam min/max width/height dos children
 * *antes* do measure pass final. Row(Modifier.height(IntrinsicSize.Min)) faz
 * todos os children compartilharem a min intrinsic height do mais alto — clássico divider de altura igual.
 */
@Composable
fun IntrinsicsScreen() {
    TopicDemoScaffold(
        description = "IntrinsicSize.Min na height de um Row pede a min intrinsic " +
            "height dos children e depois mede todos com essa height fixa. O divider estica " +
            "para acompanhar o texto mais alto, sem um segundo layout pass seu.",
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
