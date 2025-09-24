package com.example.firstjp

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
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
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SheetState
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.material3.SwipeToDismissBox
import androidx.compose.material3.SwipeToDismissBoxValue
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.material3.rememberSwipeToDismissBoxState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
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

    @OptIn(ExperimentalMaterial3Api::class)
    @Composable
    fun MainContent(
        paddingValues: PaddingValues,
        state: SnackbarHostState,
        scopeSnack: CoroutineScope
    ) {
        val scopeBottomSheet = rememberCoroutineScope()
        val stateBottomSheet = rememberModalBottomSheetState()

        val shouldShowBottomSheet = remember {
            mutableStateOf(false)
        }

        Column(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            if (shouldShowBottomSheet.value) {
                ShowBottomSheet(stateBottomSheet,
                    onClick = { msg ->
                        scopeBottomSheet.launch {
                            stateBottomSheet.hide()
                            shouldShowBottomSheet.value = false
                        }.invokeOnCompletion {
                            scopeSnack.launch {
                                state.showSnackbar(
                                    message = msg,
                                    withDismissAction = true,
                                    duration = SnackbarDuration.Short
                                )
                            }
                        }
                    }, onDismiss = {
                        scopeBottomSheet.launch {
                            stateBottomSheet.hide()
                        }
                    })
            }

            Button(onClick = {
                shouldShowBottomSheet.value = true
            }) {
                Text(text = "Show Bottom Sheet")
            }

        }

    }

    @OptIn(ExperimentalMaterial3Api::class)
    @Composable
    fun ShowBottomSheet(
        stateBottomSheet: SheetState,
        onClick: (String) -> Unit,
        onDismiss: () -> Unit
    ) {
        ModalBottomSheet(
            onDismissRequest = { onDismiss.invoke() },
            sheetState = stateBottomSheet
        ) {
                LazyColumn(modifier = Modifier.fillMaxHeight()) {
                    items(items = Utils.getListBSMainScreen(), key = {it.name}) { item ->
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Start,
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { onClick.invoke(item.name) }
                        ) {
                            Icon(imageVector = item.icon, contentDescription = null)
                            Spacer(modifier = Modifier.padding(8.dp))
                            Text(
                                text = item.name, style = TextStyle(
                                    fontSize = 24.sp
                                )
                            )
                        }
                    }
                }
//
//            Utils.getListBSMainScreen().forEach { item ->
//                Row(
//                    verticalAlignment = Alignment.CenterVertically,
//                    horizontalArrangement = Arrangement.Start,
//                    modifier = Modifier
//                        .fillMaxWidth()
//                        .clickable { onClick.invoke(item.name) }
//                ) {
//                    Icon(imageVector = item.icon, contentDescription = null)
//                    Spacer(modifier = Modifier.padding(8.dp))
//                    Text(
//                        text = item.name, style = TextStyle(
//                            fontSize = 24.sp
//                        )
//                    )
//                }
//            }
        }
    }
}
