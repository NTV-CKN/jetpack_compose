package com.example.firstjp.ui.pages

import android.net.Uri
import androidx.activity.compose.ManagedActivityResultLauncher
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FileUpload
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.firstjp.R

@Composable
fun HomeScreen(
    paddingValue: PaddingValues,
    nestedScrollConnection: NestedScrollConnection,
    uriImage: Uri?,
    launcher: ManagedActivityResultLauncher<PickVisualMediaRequest, Uri?>
) {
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
                uriImage,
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
                        launcher.launch(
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