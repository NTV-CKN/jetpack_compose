package com.example.firstjp

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.LargeTopAppBar
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.material3.SwipeToDismissBox
import androidx.compose.material3.SwipeToDismissBoxValue
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberSwipeToDismissBoxState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.firstjp.ui.theme.Green
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MainScreen()
        }
    }

    @Preview
    @Composable
    fun MainScreen() {
        MyScaffold()
    }

    @SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
    @OptIn(ExperimentalMaterial3Api::class)
    @Composable
    fun MyScaffold() {
        val snackbarHostState = remember { SnackbarHostState() }
        val scope = rememberCoroutineScope()

        Scaffold(
            snackbarHost = { Utils.ShowSnackbar(snackbarHostState = snackbarHostState) },
            topBar = {
                LargeTopAppBar(
                    title = { Text(text = "Welcome") },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = Green,
                        titleContentColor = Color.Black
                    )
                )
            }
        ) { paddingValues ->
            MainContent(paddingValues = paddingValues, snackbarHostState, scope)
        }
    }

    @Composable
    fun MainContent(paddingValues: PaddingValues, state: SnackbarHostState, scope: CoroutineScope) {
        val shouldShowAlertDialog = remember {
            mutableStateOf(false)
        }

        val text = remember {
            mutableStateOf("Hello mother")
        }

        Column(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            if (shouldShowAlertDialog.value) {
                AlertDialogScreen(
                    message = "Are you sure delete this text?",
                    onConfirm = {
                        text.value = ""
                        shouldShowAlertDialog.value = false

                        scope.launch {
                            state.showSnackbar(
                                "Delete successful!",
                                withDismissAction = true,
                                duration = SnackbarDuration.Short
                            )
                        }

                    }
                ) {
                    shouldShowAlertDialog.value = false
                }
            }

            Text(text = text.value)

            Button(onClick = { shouldShowAlertDialog.value = true }) {
                Text(text = "Show Alert Dialog")
            }
        }
    }

    @Composable
    fun AlertDialogScreen(message: String, onConfirm: () -> Unit, onDismiss: () -> Unit) {
        AlertDialog(
            onDismissRequest = { /*TODO*/ },
            confirmButton = {
                Button(onClick = { onConfirm.invoke() }) {
                    Text(text = "Sure")
                }
            },
            icon = {
                Icon(imageVector = Icons.Filled.Warning, contentDescription = null)
            },
            text = { Text(text = message) },
            dismissButton = {
                OutlinedButton(onClick = { onDismiss.invoke() }) {
                    Text(text = "Cancel")
                }
            },
            tonalElevation = 16.dp
        )
    }
}
