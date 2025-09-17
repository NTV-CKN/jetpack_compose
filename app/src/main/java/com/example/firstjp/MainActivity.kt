package com.example.firstjp

import android.annotation.SuppressLint
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.ManagedActivityResultLauncher
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Login
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.FileUpload
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.ImportExport
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.DrawerState
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LargeTopAppBar
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.TopAppBarScrollBehavior
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.firstjp.ui.pages.ChartScreen
import com.example.firstjp.ui.pages.HomeScreen
import com.example.firstjp.ui.pages.SettingScreen
import com.example.firstjp.ui.theme.Green
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Greeting()
        }
    }

    @Preview(showBackground = true)
    @Composable
    fun Greeting() {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.fillMaxSize()
        ) {
            MyNavigationDrawer()
        }
    }

    @Composable
    fun MyNavigationDrawer() {
        val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
        val scope = rememberCoroutineScope()

        ModalNavigationDrawer(
            drawerContent = {
                ModalDrawerSheet {

                    Text(text = "This is my navigation drawer", modifier = Modifier.padding(8.dp))

                    NavigationDrawerItem(
                        label = { Text(text = "Login") },
                        icon = {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.Login,
                                contentDescription = null
                            )
                        },
                        selected = false,
                        onClick = { /*TODO*/ })

                    NavigationDrawerItem(
                        label = { Text(text = "Logout") },
                        icon = {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.Logout,
                                contentDescription = null
                            )
                        },
                        selected = false,
                        onClick = { /*TODO*/ })

                    HorizontalDivider()

                    NavigationDrawerItem(
                        label = {
                            Row {
                                Text(
                                    text = "Dark Mode",
                                    modifier = Modifier
                                        .weight(1f)
                                        .align(Alignment.CenterVertically)
                                )

                                Switch(
                                    checked = true,
                                    onCheckedChange = {},
                                )
                            }
                        },
                        icon = {
                            Icon(
                                imageVector = Icons.Filled.DarkMode,
                                contentDescription = null
                            )
                        },
                        selected = false,
                        onClick = { /*TODO*/ })
                }

            },

            gesturesEnabled = true,
            drawerState = drawerState
        ) {
            ScaffoldScreen(scope, drawerState)
        }
    }

    @OptIn(ExperimentalMaterial3Api::class)
    @SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
    @Composable
    fun ScaffoldScreen(scope: CoroutineScope, drawerState: DrawerState) {
        val uriImage = remember {
            mutableStateOf<Uri?>(null)
        }

        val launcherPickImage = rememberLauncherForActivityResult(
            ActivityResultContracts.PickVisualMedia()
        ) { uri ->
            uriImage.value = uri
        }

        val scrollBehavior = TopAppBarDefaults.enterAlwaysScrollBehavior()
        val nestedScrollConnection = scrollBehavior.nestedScrollConnection

        val indexSelected = remember {
            mutableIntStateOf(0)
        }

        Scaffold(
            topBar = { MyLargeTopBar(scrollBehavior, scope, drawerState) },
            bottomBar = {
                MyBottomBar(indexSelected.intValue) {
                    indexSelected.intValue = it
                }
            },
            floatingActionButton = { MyFloatingButton(launcherPickImage) }
        ) { paddingValue ->
            ContentScreen(
                paddingValue,
                indexSelected.intValue,
                nestedScrollConnection,
                uriImage.value,
                launcherPickImage
            )
        }
    }

    @Composable
    fun ContentScreen(
        paddingValue: PaddingValues,
        value: Int,
        nestedScrollConnection: NestedScrollConnection,
        uriImage: Uri?,
        launcher: ManagedActivityResultLauncher<PickVisualMediaRequest, Uri?>
    ) {
        when (value) {
            0 -> HomeScreen(
                paddingValue = paddingValue,
                nestedScrollConnection = nestedScrollConnection,
                uriImage = uriImage,
                launcher = launcher
            )

            1 -> ChartScreen(paddingValue)
            2 -> SettingScreen(paddingValue)
            else -> ChartScreen(paddingValue)
        }

    }

    @Composable
    fun MyFloatingButton(
        launcher: ManagedActivityResultLauncher<PickVisualMediaRequest, Uri?>
    ) {
        FloatingActionButton(
            containerColor = Green,
            contentColor = colorResource(id = R.color.rainbow_indigo),
            onClick = {
                launcher.launch(
                    PickVisualMediaRequest(mediaType = ActivityResultContracts.PickVisualMedia.ImageOnly)
                )
            }
        ) {
            Icon(imageVector = Icons.Filled.FileUpload, contentDescription = null)
        }
    }

    @Composable
    fun MyBottomBar(indexSelected: Int, onClick: (Int) -> Unit) {

        NavigationBar(
            containerColor = Green,
            modifier = Modifier.clip(RoundedCornerShape(topStart = 12.dp, topEnd = 12.dp))
        ) {
            NavigationBarItem(
                modifier = Modifier.padding(top = 8.dp),
                label = { Text(text = "Home") },
                selected = indexSelected == 0,
                onClick = { onClick.invoke(0) },
                icon = {
                    Icon(imageVector = Icons.Filled.Home, contentDescription = null)
                })

            NavigationBarItem(
                modifier = Modifier.padding(top = 8.dp),
                label = { Text(text = "Chart") },
                selected = indexSelected == 1,
                onClick = { onClick.invoke(1) },
                icon = {
                    Icon(imageVector = Icons.Filled.BarChart, contentDescription = null)
                })

            NavigationBarItem(
                modifier = Modifier.padding(top = 8.dp),
                label = { Text(text = "Setting") },
                selected = indexSelected == 2,
                onClick = { onClick.invoke(2) },
                icon = {
                    Icon(imageVector = Icons.Filled.Settings, contentDescription = null)
                })
        }
    }

    @OptIn(ExperimentalMaterial3Api::class)
    @Composable
    fun MyLargeTopBar(
        scrollBehavior: TopAppBarScrollBehavior,
        scope: CoroutineScope,
        drawerState: DrawerState
    ) {
        LargeTopAppBar(
            actions = {
                IconButton(onClick = { /*TODO*/ }) {
                    Icon(imageVector = Icons.Filled.Search, contentDescription = null)
                }

                IconButton(onClick = { /*TODO*/ }) {
                    Icon(imageVector = Icons.Filled.ImportExport, contentDescription = null)
                }
                IconButton(onClick = { /*TODO*/ }) {
                    Icon(imageVector = Icons.Filled.AccountCircle, contentDescription = null)
                }

                IconButton(onClick = { /*TODO*/ }) {
                    Icon(imageVector = Icons.Filled.MoreVert, contentDescription = null)
                }
            },
            scrollBehavior = scrollBehavior,
            navigationIcon = {
                IconButton(
                    content = {
                        Icon(imageVector = Icons.Filled.Menu, contentDescription = null)
                    },
                    onClick = {
                        scope.launch {
                            if (drawerState.isOpen)
                                drawerState.close()
                            else
                                drawerState.open()
                        }
                    })
            },
            title = {
                Text(text = stringResource(id = R.string.app_name))
            },
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = Green,
                titleContentColor = colorResource(id = R.color.black),
            )
        )
    }
}
