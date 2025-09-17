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
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Login
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.ArrowBackIosNew
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.FileUpload
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.ImportExport
import androidx.compose.material.icons.filled.Login
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.BottomAppBarScrollBehavior
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.DrawerState
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LargeTopAppBar
import androidx.compose.material3.MediumTopAppBar
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.TopAppBarScrollBehavior
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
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

        Scaffold(
            topBar = { MyLargeTopBar(scrollBehavior, scope, drawerState) },
            bottomBar = { MyBottomBar() },
            floatingActionButton = { MyFloatingButton(launcherPickImage) }
        ) { paddingValue ->
            val range = 0..100

            LazyColumn(
                modifier = Modifier
                    .padding(paddingValue)
                    .fillMaxSize()
                    .nestedScroll(nestedScrollConnection),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {

                item {
                    AsyncImage(
                        uriImage.value,
                        contentDescription = null,
                        modifier = Modifier
                            .padding(dimensionResource(id = R.dimen.dimen_8dp)),
                        placeholder = painterResource(id = R.drawable.loading),
                        error = painterResource(id = R.drawable.zeztz)
                    )
                }

                item {
                    Image(
                        imageVector = Icons.Filled.FileUpload,
                        contentDescription = null,
                        modifier = Modifier
                            .padding(dimensionResource(id = R.dimen.dimen_8dp))
                            .size(dimensionResource(id = R.dimen.dimen_image_vector))
                            .clickable {
                                launcherPickImage.launch(
                                    PickVisualMediaRequest(mediaType = ActivityResultContracts.PickVisualMedia.ImageOnly)
                                )
                            },
                        colorFilter = ColorFilter.tint(colorResource(id = R.color.rainbow_indigo))
                    )
                }

                items(range.count(), key = { it }) {
                    Text(
                        text = "item at index: $it",
                        modifier = Modifier.fillMaxWidth(),
                        style = TextStyle(
                            fontSize = 24.sp,
                            textAlign = TextAlign.Center
                        )
                    )
                }
            }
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
    fun MyBottomBar() {
        BottomAppBar(
            actions = {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    IconButton(
                        modifier = Modifier.weight(1f),
                        onClick = { /*TODO*/ }
                    ) {
                        Column {
                            Icon(
                                imageVector = Icons.Filled.Home,
                                contentDescription = null,
                                modifier = Modifier.align(Alignment.CenterHorizontally)
                            )

                            Text(text = "Home")
                        }
                    }
                    IconButton(
                        modifier = Modifier.weight(1f),
                        onClick = { /*TODO*/ }
                    ) {
                        Column {
                            Icon(
                                imageVector = Icons.Filled.BarChart,
                                contentDescription = null,
                                modifier = Modifier.align(Alignment.CenterHorizontally)
                            )

                            Text(text = "Chart")
                        }
                    }
                    IconButton(
                        modifier = Modifier.weight(1f),
                        onClick = { /*TODO*/ }
                    ) {
                        Column {
                            Icon(
                                imageVector = Icons.Filled.Settings,
                                contentDescription = null,
                                modifier = Modifier.align(Alignment.CenterHorizontally)
                            )

                            Text(text = "Setting")
                        }
                    }
                }
            },
            containerColor = Green,
            contentColor = colorResource(id = R.color.black),
            modifier = Modifier.clip(RoundedCornerShape(topStart = 12.dp, topEnd = 12.dp))
        )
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
