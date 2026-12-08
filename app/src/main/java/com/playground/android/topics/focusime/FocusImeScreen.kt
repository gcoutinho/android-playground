package com.playground.android.topics.focusime

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import com.playground.android.topics.common.TopicDemoScaffold

/**
 * Ponto de entrevista: FocusRequester pede focus programaticamente; ImeAction define
 * o botão de ação do teclado; FocusManager.clearFocus() dispensa o IME. Combine com
 * WindowInsets.ime para layout que evita o teclado.
 */
@Composable
fun FocusImeScreen() {
    val focusRequester = remember { FocusRequester() }
    val focusManager = LocalFocusManager.current
    var text by remember { mutableStateOf("") }

    TopicDemoScaffold(
        description = "FocusRequester.requestFocus() abre o field + IME. " +
            "ImeAction.Done + clearFocus() esconde o teclado. Entrevistadores costumam perguntar " +
            "como mostrar/esconder o IME sem o window pan brigar com seus insets.",
    ) {
        OutlinedTextField(
            value = text,
            onValueChange = { text = it },
            modifier = Modifier
                .fillMaxWidth()
                .focusRequester(focusRequester),
            label = { Text("Message") },
            singleLine = true,
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
            keyboardActions = KeyboardActions(
                onDone = { focusManager.clearFocus() },
            ),
        )
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(onClick = { focusRequester.requestFocus() }) { Text("Request focus") }
            Button(onClick = { focusManager.clearFocus() }) { Text("Clear focus") }
        }
    }
}
