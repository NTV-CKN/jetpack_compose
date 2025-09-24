package com.example.firstjp

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.DataObject
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Lan
import androidx.compose.material.icons.filled.Password
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Wifi

import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

object Utils {
    private val listBSMainScreen = listOf(
        ItemBSMainScreen("Setting", Icons.Filled.Settings),
        ItemBSMainScreen("Account", Icons.Filled.AccountCircle),
        ItemBSMainScreen("Data", Icons.Filled.DataObject),
        ItemBSMainScreen("Edit", Icons.Filled.Edit),
        ItemBSMainScreen("Password", Icons.Filled.Password),
        ItemBSMainScreen("Wifi", Icons.Filled.Wifi),
        ItemBSMainScreen("LAN", Icons.Filled.Lan)
    )

    fun getListBSMainScreen() = listBSMainScreen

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