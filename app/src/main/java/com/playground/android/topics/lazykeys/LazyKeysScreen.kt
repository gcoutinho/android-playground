package com.playground.android.topics.lazykeys

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.playground.android.topics.common.TopicDemoScaffold
import com.playground.android.topics.common.commerce.formatPrice
import com.playground.android.topics.common.commerce.sampleProducts

private sealed interface CatalogRow {
    data class Header(val category: String) : CatalogRow
    data class ProductRow(val id: String, val name: String, val priceLabel: String) : CatalogRow
}

/**
 * Ponto de entrevista:
 * - key: identity estável para items manterem state / scroll position quando a lista reordena.
 * - contentType: ajuda pools de reuse quando existem vários layouts de item.
 *
 * Analogia de commerce: catalog com category headers + product rows.
 */
@Composable
fun LazyKeysScreen() {
    val rows = remember {
        sampleProducts
            .groupBy { it.category }
            .flatMap { (category, products) ->
                listOf(CatalogRow.Header(category)) +
                    products.map {
                        CatalogRow.ProductRow(it.id, it.name, it.formatPrice())
                    }
            }
    }

    TopicDemoScaffold(
        description = "Product catalog: category headers + product rows. " +
            "Passe key = id estável para o Compose casar items entre updates. " +
            "contentType agrupa layouts de header vs product para melhor recycling.",
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(max = 320.dp),
        ) {
            items(
                items = rows,
                key = {
                    when (it) {
                        is CatalogRow.Header -> "header-${it.category}"
                        is CatalogRow.ProductRow -> it.id
                    }
                },
                contentType = {
                    when (it) {
                        is CatalogRow.Header -> "header"
                        is CatalogRow.ProductRow -> "product"
                    }
                },
            ) { row ->
                when (row) {
                    is CatalogRow.Header -> {
                        Text(
                            text = row.category,
                            style = MaterialTheme.typography.titleMedium,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 10.dp, horizontal = 4.dp),
                        )
                    }
                    is CatalogRow.ProductRow -> {
                        Text(
                            text = "${row.name} · ${row.priceLabel}",
                            style = MaterialTheme.typography.bodyLarge,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 10.dp, horizontal = 4.dp),
                        )
                    }
                }
                HorizontalDivider()
            }
        }
    }
}
