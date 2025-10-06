package com.example.firstjp

import android.annotation.SuppressLint
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material.icons.filled.Save
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.InputChip
import androidx.compose.material3.InputChipDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.State
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.firstjp.data.model.ItemTodo
import com.example.firstjp.ui.DataStoreViewModel
import com.example.firstjp.ui.theme.FirstJPTheme
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val context = LocalContext.current
            val dataStoreViewModel: DataStoreViewModel = viewModel()

            val listTodoState = dataStoreViewModel.listTodo.collectAsState()
            val darkModeState = dataStoreViewModel.isDarkMode.collectAsState()
            val notifyState = dataStoreViewModel.notifyState.collectAsState()
            val isLoading = dataStoreViewModel.isLoading.collectAsState()

            LaunchedEffect(key1 = Unit) {
                dataStoreViewModel.getListTodo(context)
            }

            FirstJPTheme(
                darkTheme = darkModeState.value
            ) {
                MyScaffold(
                    isDarkMode = darkModeState.value,
                    onSwitchDarkModeChanged = {
                        dataStoreViewModel.setDarkMode(context, !darkModeState.value)
                    },
                    listTodoState = listTodoState,
                    notifyMsg = notifyState.value,
                    isLoading = isLoading.value,
                    onDismissItemTodo = { id ->
                        dataStoreViewModel.removeItemTodo(id)
                    },
                    onItemTodoAdd = {
                        dataStoreViewModel.addItemTodo(it)
                    },
                    onSaveMyTodo = {
                        dataStoreViewModel.saveListTodo(context)
                    }
                )
            }
        }
    }

    @Preview
    @SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
    @OptIn(ExperimentalMaterial3Api::class)
    @Composable
    fun MyScaffold(
        isDarkMode: Boolean = true,
        onSwitchDarkModeChanged: () -> Unit = {},
        listTodoState: State<List<ItemTodo>?> = object : State<List<ItemTodo>?> {
            override val value: List<ItemTodo>?
                get() = null
        },
        notifyMsg: String? = null,
        onDismissItemTodo: (Int) -> Unit = {},
        onItemTodoAdd: (ItemTodo) -> Unit = {},
        onSaveMyTodo: () -> Unit = {},
        isLoading: Boolean = true
    ) {
        val snackbarHostState = remember { SnackbarHostState() }
        val enableSave = remember {
            mutableStateOf(true)
        }
        val scope = rememberCoroutineScope()

        LaunchedEffect(key1 = notifyMsg) {
            if (notifyMsg != null)
                snackbarHostState.showSnackbar(
                    message = notifyMsg,
                    duration = SnackbarDuration.Short,
                    withDismissAction = true
                )
        }

        Scaffold(
            snackbarHost = { Utils.ShowSnackbar(snackbarHostState = snackbarHostState) },
            topBar = {
                TopAppBar(
                    title = { Text(text = "Todo") },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer,
                        titleContentColor = MaterialTheme.colorScheme.onSurface
                    ),
                    actions = {
                        //action1
                        Switch(
                            checked = isDarkMode,
                            onCheckedChange = { onSwitchDarkModeChanged.invoke() },
                            thumbContent = {
                                if (isDarkMode) {
                                    Icon(
                                        imageVector = Icons.Filled.DarkMode,
                                        contentDescription = null,
                                        modifier = Modifier.size(SwitchDefaults.IconSize)
                                    )
                                } else {
                                    Icon(
                                        imageVector = Icons.Filled.LightMode,
                                        contentDescription = null,
                                        modifier = Modifier.size(SwitchDefaults.IconSize)
                                    )
                                }
                            }
                        )

                        //action2
                        IconButton(
                            enabled = enableSave.value,
                            onClick = {
                                enableSave.value = false
                                scope.launch {
                                    onSaveMyTodo.invoke()
                                    delay(1500)
                                    enableSave.value = true
                                }
                            }) {
                            Icon(
                                imageVector = Icons.Filled.Save, contentDescription = null,
                                modifier = Modifier.size(30.dp)
                            )
                        }
                    }
                )
            }
        ) { paddingValues ->
            if (isLoading) {
                Box(modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.5f))) {
                    CircularProgressIndicator(
                        modifier = Modifier.align(Alignment.Center),
                        color = MaterialTheme.colorScheme.surfaceTint,
                        trackColor = Color.White
                    )
                }
            }

            MainContent(
                paddingValues = paddingValues,
                listTodoState,
                onDismissItemTodo,
                onItemTodoAdd
            )
        }
    }

    @OptIn(ExperimentalLayoutApi::class)
    @Composable
    fun MainContent(
        paddingValues: PaddingValues,
        listTodoState: State<List<ItemTodo>?>,
        onDismissItemTodo: (Int) -> Unit,
        onItemTodoAdd: (ItemTodo) -> Unit
    ) {

        Column(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Top
        ) {

            //top
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(4.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp)
                    .weight(1f)
                    .verticalScroll(rememberScrollState()),
                maxItemsInEachRow = 3
            ) {
                if (listTodoState.value != null) {
                    listTodoState.value!!.forEach { itemTodo ->
                        InputChip(
                            true,
                            onClick = {
                                onDismissItemTodo.invoke(itemTodo.id)
                            },
                            label = {
                                Text(text = itemTodo.name)
                            },
                            avatar = {
                                Icon(
                                    imageVector = itemTodo.icon,
                                    contentDescription = null,
                                    modifier = Modifier.size(InputChipDefaults.IconSize)
                                )
                            },
                            trailingIcon = {
                                Icon(
                                    imageVector = itemTodo.iconCancel,
                                    contentDescription = null,
                                    modifier = Modifier.size(InputChipDefaults.IconSize)
                                )
                            }
                        )
                    }
                }

            }

            HorizontalDivider(
                modifier = Modifier
                    .height(4.dp)
                    .padding(start = 18.dp, end = 18.dp),
                color = MaterialTheme.colorScheme.surfaceTint
            )

            //bottom
            LazyVerticalGrid(
                columns = GridCells.Fixed(2), modifier = Modifier
                    .weight(1f)
                    .padding(8.dp),
                horizontalArrangement = Arrangement.spacedBy(7.dp)
            ) {
                items(Utils.getListItem(), key = { it.id }) { item ->
//                    val isSelected = remember {
//                        Log.d("SVU", "ISLELELELEL")
//                        if (listTodoState.value == null)
//                            return@remember mutableStateOf(false)
//
//                        if (listTodoState.value != null && listTodoState.value!!.contains(item))
//                            return@remember mutableStateOf(true)
//
//                        return@remember mutableStateOf(false)
//                    }

                    val isSelected = if (listTodoState.value != null) {
                        listTodoState.value!!.contains(item)
                    } else {
                        false
                    }

                    FilterChip(
                        selected = isSelected,
                        onClick = {
                            onItemTodoAdd.invoke(item)
                        },
                        label = {
                            Text(text = item.name)
                            Spacer(modifier = Modifier.padding(4.dp))
                            Icon(
                                imageVector = item.icon, contentDescription = null,
                                modifier = Modifier.size(FilterChipDefaults.IconSize)
                            )
                        },
                        enabled = !isSelected,
                        leadingIcon = {
                            if (isSelected) {
                                Icon(
                                    imageVector = Icons.Filled.Check, contentDescription = null,
                                    modifier = Modifier.size(FilterChipDefaults.IconSize)
                                )
                            }
                        }

                    )
                }
            }
        }
    }
}
