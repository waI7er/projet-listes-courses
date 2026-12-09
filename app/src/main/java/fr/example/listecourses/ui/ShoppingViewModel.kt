package fr.example.listecourses.ui

import fr.example.listecourses.data.ShoppingItem
import fr.example.listecourses.data.ShoppingRepository
import java.util.UUID

class ShoppingViewModel(private val repository: ShoppingRepository) {
    var items: List<ShoppingItem> = repository.load()
        private set

    val remaining: Int get() = items.count { !it.checked }

    fun add(name: String, quantity: String, category: String): Boolean {
        val cleanName = name.trim()
        if (cleanName.isBlank()) return false
        val cleanQuantity = quantity.trim().ifBlank { "1" }.take(12)
        items = listOf(ShoppingItem(UUID.randomUUID().toString(), cleanName, cleanQuantity, category)) + items
        persist()
        return true
    }

    fun toggle(id: String) {
        items = items.map { if (it.id == id) it.copy(checked = !it.checked) else it }
        persist()
    }

    fun remove(id: String) {
        items = items.filterNot { it.id == id }
        persist()
    }

    fun clearCompleted() {
        items = items.filterNot { it.checked }
        persist()
    }

    private fun persist() = repository.save(items)
}

