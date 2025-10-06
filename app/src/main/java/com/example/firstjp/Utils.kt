package com.example.firstjp

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Android
import androidx.compose.material.icons.filled.AutoGraph
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Dataset
import androidx.compose.material.icons.filled.FastForward
import androidx.compose.material.icons.filled.Girl
import androidx.compose.material.icons.filled.GroupWork
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.LunchDining
import androidx.compose.material.icons.filled.ManageAccounts
import androidx.compose.material.icons.filled.NetworkPing
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.ScreenSearchDesktop
import androidx.compose.material.icons.filled.SelfImprovement
import androidx.compose.material.icons.filled.Task
import androidx.compose.material.icons.filled.WbTwilight
import androidx.compose.material.icons.filled.Web

import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.firstjp.data.model.ItemTodo

object Utils {
    private val listItemTodo = listOf(
        ItemTodo(0, "Learn Android", Icons.Filled.Android, Icons.Filled.Cancel),
        ItemTodo(1, "Lean Website", Icons.Filled.Web, Icons.Filled.Cancel),
        ItemTodo(2, "Introduction to A.I", Icons.Filled.AutoGraph, Icons.Filled.Cancel),
        ItemTodo(3, "Network Advance", Icons.Filled.NetworkPing, Icons.Filled.Cancel),
        ItemTodo(4, ".Net", Icons.Filled.SelfImprovement, Icons.Filled.Cancel),
        ItemTodo(5, "DBMS", Icons.Filled.Dataset, Icons.Filled.Cancel),
        ItemTodo(6, "HoChiMinh Ideology", Icons.Filled.WbTwilight, Icons.Filled.Cancel),
        ItemTodo(7, "Learn English", Icons.Filled.Language, Icons.Filled.Cancel),
        ItemTodo(8, "Do Exercise", Icons.Filled.Task, Icons.Filled.Cancel),
        ItemTodo(9, "Eat with friend", Icons.Filled.LunchDining, Icons.Filled.Cancel),
        ItemTodo(10, "Call Girlfriend", Icons.Filled.Girl, Icons.Filled.Cancel),
        ItemTodo(11, "Learn AI", Icons.Filled.ScreenSearchDesktop, Icons.Filled.Cancel),
        ItemTodo(12, "Teamwork", Icons.Filled.GroupWork, Icons.Filled.Cancel),
        ItemTodo(13, "Sleep Early", Icons.Filled.FastForward, Icons.Filled.Cancel),
        ItemTodo(14, "Resolve Problem", Icons.Filled.Clear, Icons.Filled.Cancel),
        ItemTodo(15, "Test", Icons.Filled.Quiz, Icons.Filled.Cancel),
        ItemTodo(16, "Git/Github", Icons.Filled.ManageAccounts, Icons.Filled.Cancel)
    )

    fun getItemTodoById(id: Int): ItemTodo? {
        if (id >= listItemTodo.size || id < 0) {
            return null
        }
        return listItemTodo[id]
    }

    fun getListItem() = listItemTodo

    @Composable
    fun ShowSnackbar(
        snackbarHostState: SnackbarHostState
    ) {
        SnackbarHost(
            hostState = snackbarHostState,
            modifier = Modifier.fillMaxWidth()
        )
    }
}