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
 * Ponto de entrevista: Modifiers são aplicados da esquerda para a direita / de fora para dentro no layout.
 * padding → background pinta dentro do padding; background → padding pinta por baixo.
 * A ordem muda size, hit-testing e drawing.
 */
@Composable
fun ModifierOrderScreen() {
    TopicDemoScaffold(
        description = "A ordem da cadeia de Modifier importa. Em cima: padding depois background " +
            "(área colorida no tamanho do content). Embaixo: background depois padding " +
            "(cor preenche o size externo com padding). Mesmos modifiers, visuais diferentes.",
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
