package com.example.firstjp.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.firstjp.ui.theme.Green

@Composable
fun CardSimpleScreen(name: String, idImage: Int) {
    val brushApi = remember {
        Brush.sweepGradient(
            listOf(Color.Red, Green)
        )
    }

    Card(
        modifier = Modifier.width(160.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 18.dp
        )
    ) {
        Text(
            modifier = Modifier
                .padding(8.dp)
                .align(Alignment.CenterHorizontally),
            text = name,
            style = TextStyle(
                textAlign = TextAlign.Center,
                brush = brushApi
            )
        )

        Box(modifier = Modifier.fillMaxWidth()) {
            Image(
                painter = painterResource(idImage),
                contentDescription = null,
                contentScale = ContentScale.Fit
            )
            IconButton(
                modifier = Modifier.align(Alignment.BottomEnd),
                onClick = { /*TODO*/ }
            ) {
                Icon(
                    imageVector = Icons.Filled.ShoppingCart,
                    contentDescription = null,
                    tint = Color.Magenta
                )
            }
        }
    }
}