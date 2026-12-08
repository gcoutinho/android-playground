package com.playground.android.data.local

import android.content.Context
import android.content.SharedPreferences
import com.playground.android.domain.model.CartLine
import com.playground.android.domain.model.Order
import com.playground.android.domain.model.Product
import com.playground.android.domain.model.UserSession
import org.json.JSONArray
import org.json.JSONObject

/**
 * Persistência local via SharedPreferences (session, cart, último order).
 * Substitui Room neste playground — suficiente para demo de data layer.
 */
class ShopPreferences(context: Context) {

    private val prefs: SharedPreferences =
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    fun readSession(): UserSession? {
        val email = prefs.getString(KEY_EMAIL, null) ?: return null
        val name = prefs.getString(KEY_DISPLAY_NAME, null) ?: return null
        return UserSession(email = email, displayName = name)
    }

    fun writeSession(session: UserSession?) {
        prefs.edit().apply {
            if (session == null) {
                remove(KEY_EMAIL)
                remove(KEY_DISPLAY_NAME)
            } else {
                putString(KEY_EMAIL, session.email)
                putString(KEY_DISPLAY_NAME, session.displayName)
            }
            apply()
        }
    }

    /** Formato: JSON array de {id, qty}. Products resolvidos via catalog lookup. */
    fun readCartQuantities(): Map<String, Int> {
        val raw = prefs.getString(KEY_CART, null) ?: return emptyMap()
        return runCatching {
            val array = JSONArray(raw)
            buildMap {
                for (i in 0 until array.length()) {
                    val obj = array.getJSONObject(i)
                    put(obj.getString("id"), obj.getInt("qty"))
                }
            }
        }.getOrDefault(emptyMap())
    }

    fun writeCart(lines: List<CartLine>) {
        val array = JSONArray()
        lines.forEach { line ->
            array.put(
                JSONObject()
                    .put("id", line.product.id)
                    .put("qty", line.quantity),
            )
        }
        prefs.edit().putString(KEY_CART, array.toString()).apply()
    }

    fun writeOrder(order: Order) {
        val lines = JSONArray()
        order.lines.forEach { line ->
            lines.put(
                JSONObject()
                    .put("id", line.product.id)
                    .put("name", line.product.name)
                    .put("description", line.product.description)
                    .put("priceCents", line.product.priceCents)
                    .put("category", line.product.category)
                    .put("qty", line.quantity),
            )
        }
        val json = JSONObject()
            .put("id", order.id)
            .put("email", order.email)
            .put("totalCents", order.totalCents)
            .put("createdAtEpochMs", order.createdAtEpochMs)
            .put("lines", lines)
            .toString()
        prefs.edit().putString(KEY_LAST_ORDER, json).apply()
    }

    fun readOrder(id: String): Order? {
        val raw = prefs.getString(KEY_LAST_ORDER, null) ?: return null
        return runCatching {
            val obj = JSONObject(raw)
            if (obj.getString("id") != id) return null
            val linesArray = obj.getJSONArray("lines")
            val lines = buildList {
                for (i in 0 until linesArray.length()) {
                    val line = linesArray.getJSONObject(i)
                    add(
                        CartLine(
                            product = Product(
                                id = line.getString("id"),
                                name = line.getString("name"),
                                description = line.getString("description"),
                                priceCents = line.getInt("priceCents"),
                                category = line.getString("category"),
                            ),
                            quantity = line.getInt("qty"),
                        ),
                    )
                }
            }
            Order(
                id = obj.getString("id"),
                email = obj.getString("email"),
                lines = lines,
                totalCents = obj.getInt("totalCents"),
                createdAtEpochMs = obj.getLong("createdAtEpochMs"),
            )
        }.getOrNull()
    }

    companion object {
        private const val PREFS_NAME = "shop_prefs"
        private const val KEY_EMAIL = "session_email"
        private const val KEY_DISPLAY_NAME = "session_display_name"
        private const val KEY_CART = "cart_json"
        private const val KEY_LAST_ORDER = "last_order_json"
    }
}
