package fr.example.listecourses.data

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject

class ShoppingRepository(context: Context) {
    private val preferences = context.applicationContext.getSharedPreferences("shopping_list", Context.MODE_PRIVATE)

    fun load(): List<ShoppingItem> {
        val raw = preferences.getString(KEY_ITEMS, "[]") ?: "[]"
        return runCatching {
            val json = JSONArray(raw)
            (0 until json.length()).map { i ->
                val item = json.getJSONObject(i)
                ShoppingItem(
                    id = item.getString("id"), name = item.getString("name"),
                    quantity = item.optString("quantity", "1"),
                    category = item.optString("category", "Autres"),
                    checked = item.optBoolean("checked", false)
                )
            }
        }.getOrDefault(emptyList())
    }

    fun save(items: List<ShoppingItem>) {
        val json = JSONArray()
        items.forEach { item ->
            json.put(JSONObject().apply {
                put("id", item.id); put("name", item.name); put("quantity", item.quantity)
                put("category", item.category); put("checked", item.checked)
            })
        }
        preferences.edit().putString(KEY_ITEMS, json.toString()).apply()
    }

    private companion object { const val KEY_ITEMS = "items" }
}

