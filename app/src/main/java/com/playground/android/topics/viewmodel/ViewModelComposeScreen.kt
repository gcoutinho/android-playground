package com.playground.android.topics.viewmodel

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.playground.android.topics.common.TopicDemoScaffold
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

/**
 * Interview point: viewModel() is scoped to the NavBackStackEntry / Activity / owner
 * and survives configuration change. collectAsStateWithLifecycle stops collecting when
 * the Lifecycle is below minActiveState (default STARTED) — safer than collectAsState.
 */
class CounterViewModel : ViewModel() {
    private val _count = MutableStateFlow(0)
    val count: StateFlow<Int> = _count.asStateFlow()

    fun inc() = _count.update { it + 1 }

    fun reset() {
        _count.value = 0
    }
}

@Composable
fun ViewModelComposeScreen(vm: CounterViewModel = viewModel()) {
    val count by vm.count.collectAsStateWithLifecycle()

    TopicDemoScaffold(
        description = "viewModel() returns a store retained across rotation. UI collects " +
            "StateFlow with collectAsStateWithLifecycle. Rotate the device: count stays.",
    ) {
        Text("ViewModel count = $count", style = MaterialTheme.typography.headlineSmall)
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(onClick = vm::inc) { Text("Inc") }
            Button(onClick = vm::reset) { Text("Reset") }
        }
    }
}
