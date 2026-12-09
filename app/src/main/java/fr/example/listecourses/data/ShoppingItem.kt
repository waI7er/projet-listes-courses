package fr.example.listecourses.data

data class ShoppingItem(
    val id: String,
    val name: String,
    val quantity: String,
    val category: String,
    val checked: Boolean = false
)
