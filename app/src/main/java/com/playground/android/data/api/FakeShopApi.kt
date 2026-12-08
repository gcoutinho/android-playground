package com.playground.android.data.api

import com.playground.android.domain.model.CartLine
import com.playground.android.domain.model.Order
import com.playground.android.domain.model.Product
import com.playground.android.domain.model.UserSession
import kotlinx.coroutines.delay
import java.util.UUID

/**
 * API fake local — simula latência de rede com delay.
 * Credenciais de demo: demo@shop.com / shop123
 */
class FakeShopApi {

    suspend fun login(email: String, password: String): UserSession {
        delay(700)
        val normalized = email.trim().lowercase()
        if (normalized == DEMO_EMAIL && password == DEMO_PASSWORD) {
            return UserSession(email = DEMO_EMAIL, displayName = "Demo Shopper")
        }
        error("Email ou senha inválidos")
    }

    suspend fun getCatalog(): List<Product> {
        delay(500)
        return CATALOG
    }

    suspend fun getProduct(id: String): Product {
        delay(400)
        return CATALOG.find { it.id == id } ?: error("Produto não encontrado")
    }

    suspend fun placeOrder(session: UserSession, lines: List<CartLine>): Order {
        delay(900)
        require(lines.isNotEmpty()) { "Carrinho vazio" }
        return Order(
            id = "ord-${UUID.randomUUID().toString().take(8)}",
            email = session.email,
            lines = lines,
            totalCents = lines.sumOf { it.lineTotalCents },
            createdAtEpochMs = System.currentTimeMillis(),
        )
    }

    companion object {
        const val DEMO_EMAIL = "demo@shop.com"
        const val DEMO_PASSWORD = "shop123"

        val CATALOG: List<Product> = listOf(
            Product(
                id = "p1",
                name = "Espresso Beans",
                description = "Grãos torrados médios, 250g. Notas de chocolate e caramelo.",
                priceCents = 1299,
                category = "Coffee",
            ),
            Product(
                id = "p2",
                name = "Pour-Over Kit",
                description = "Kit completo: dripper, filtros e jarra de 600ml.",
                priceCents = 3499,
                category = "Coffee",
            ),
            Product(
                id = "p3",
                name = "Ceramic Mug",
                description = "Caneca de cerâmica fosca, 350ml. Micro-ondas ok.",
                priceCents = 1899,
                category = "Kitchen",
            ),
            Product(
                id = "p4",
                name = "Linen Napkins (4)",
                description = "Conjunto de 4 guardanapos de linho lavado.",
                priceCents = 2499,
                category = "Kitchen",
            ),
            Product(
                id = "p5",
                name = "Desk Lamp",
                description = "Luminária LED com braço articulado e dimmer.",
                priceCents = 4599,
                category = "Home",
            ),
            Product(
                id = "p6",
                name = "Wool Throw",
                description = "Manta de lã merino, 130×180cm.",
                priceCents = 5999,
                category = "Home",
            ),
            Product(
                id = "p7",
                name = "Notebook Set",
                description = "3 cadernos A5 com capa flexível e papel pontilhado.",
                priceCents = 1599,
                category = "Stationery",
            ),
            Product(
                id = "p8",
                name = "Gel Pens (3)",
                description = "Trio de canetas gel 0.5mm — preto, azul e vermelho.",
                priceCents = 999,
                category = "Stationery",
            ),
        )
    }
}
