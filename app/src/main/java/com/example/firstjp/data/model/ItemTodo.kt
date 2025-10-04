package com.example.firstjp.data.model

import androidx.compose.ui.graphics.vector.ImageVector

data class ItemTodo(
    val id: Int,
    val name: String,
    val icon: ImageVector,
    val iconCancel: ImageVector
)