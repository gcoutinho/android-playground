package com.playground.android.presentation.checkout

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.playground.android.domain.model.Order
import com.playground.android.domain.model.formatCents
import com.playground.android.presentation.common.LocalAppContainer

@Composable
fun OrderSuccessScreen(
    orderId: String,
    onBackToCatalog: () -> Unit,
) {
    val checkout = LocalAppContainer.current.checkoutInteractor
    var order by remember { mutableStateOf<Order?>(null) }

    // LaunchedEffect(orderId): reload se a key mudar; cancela ao sair.
    LaunchedEffect(orderId) {
        order = checkout.getOrder(orderId)
    }

    Scaffold { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterVertically),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text("Pedido confirmado", style = MaterialTheme.typography.headlineSmall)
            Text(orderId, style = MaterialTheme.typography.titleMedium)
            order?.let {
                Text(
                    "Total ${it.totalCents.formatCents()} · ${it.lines.size} linhas",
                    style = MaterialTheme.typography.bodyLarge,
                )
            }
            Button(
                onClick = onBackToCatalog,
                modifier = Modifier.fillMaxWidth(),
            ) {
                Text("Voltar ao catálogo")
            }
        }
    }
}
