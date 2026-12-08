package com.playground.android.topics.composablevsregular

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.playground.android.topics.common.TopicDemoScaffold

/**
 * Ponto de entrevista: functions @Composable só podem ser chamadas de outros composables
 * (ou setContent). Elas participam da slot table / restart groups. Functions
 * regulares são Kotlin puro — ok para lógica pura, formatting e helpers sem UI.
 * Chamar um composable de uma function regular é erro de compiler.
 */
@Composable
fun ComposableVsRegularScreen() {
    val label = formatCount(3) // regular OK em qualquer lugar

    TopicDemoScaffold(
        description = "@Composable = construtor de UI com posição de call na composition. " +
            "Functions regulares guardam lógica sem identity de slot. Use composables para UI; " +
            "use functions regulares para transforms puros (como formatCount abaixo).",
    ) {
        Greeting(name = "Compose")
        Text(label, style = MaterialTheme.typography.bodyLarge)
    }
}

@Composable
private fun Greeting(name: String) {
    // Restart group: pode recompor de forma independente quando seus inputs mudam.
    Text("Hello, $name", style = MaterialTheme.typography.headlineSmall)
}

/** Helper puro — não é composable; sem identity de composition. */
private fun formatCount(n: Int): String = "formatCount($n) → ${n * 10}"
