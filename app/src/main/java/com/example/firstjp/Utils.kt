package com.example.firstjp

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth

import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

object Utils {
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