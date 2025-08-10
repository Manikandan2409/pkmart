package com.manikandan.pkmart.prefernces

import android.content.Context
import android.content.SharedPreferences

class CartPreferenceManager(context: Context) {
    private val prefs: SharedPreferences =
        context.getSharedPreferences("cart_prefs", Context.MODE_PRIVATE)

    fun saveQuantity(productId: String, quantity: Int) {
        prefs.edit().putInt(productId, quantity).apply()
    }

    fun getQuantity(productId: String): Int {
        return prefs.getInt(productId, 0)
    }

    fun getAllQuantities(): Map<String, Int> {
        return prefs.all.mapNotNull {
            val key = it.key
            val value = it.value
            if (value is Int) key to value else null
        }.toMap()
    }

    fun clearCart() {
        prefs.edit().clear().apply()
    }
}
