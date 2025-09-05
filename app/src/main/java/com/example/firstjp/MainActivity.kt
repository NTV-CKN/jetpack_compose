package com.example.firstjp

import android.os.Bundle
import android.util.Patterns
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.MarqueeAnimationMode
import androidx.compose.foundation.background
import androidx.compose.foundation.basicMarquee
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Login
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage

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
        ImageScreen()
    }

    @Composable
    private fun ImageScreen() {
        val rainbow = listOf(
            Color(0xFFFF0000), // Red
            Color(0xFFFF7F00), // Orange
            Color(0xFFFFFF00), // Yellow
            Color(0xFF00FF00), // Green
            Color(0xFF0000FF), // Blue
            Color(0xFF4B0082), // Indigo
            Color(0xFF8B00FF)  // Violet
        )
        val rainbowBrush = remember {
            Brush.sweepGradient(rainbow)
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Cyan)
                .padding(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Image(
                painter = painterResource(id = R.drawable.noel),
                contentDescription = null,
                contentScale = ContentScale.Inside,
                modifier = Modifier
                    .padding(bottom = 8.dp)
                    .weight(1f)
            )

            Image(
                painter = painterResource(id = R.drawable.zeztz),
                contentDescription = null,
                modifier = Modifier
                    .width(200.dp)
                    .height(200.dp)
                    .padding(bottom = 8.dp)
                    .clip(CircleShape)
                    .border(BorderStroke(3.dp, rainbowBrush), CircleShape),

                contentScale = ContentScale.FillBounds
            )

            Row {
                Icon(
                    imageVector = Icons.Filled.Email,
                    contentDescription = null,
                    modifier = Modifier.size(100.dp),
                )
                Image(
                    imageVector = ImageVector.vectorResource(id = R.drawable.ic_email),
                    contentDescription = null,
                    modifier = Modifier
                        .size(100.dp),
                    contentScale = ContentScale.Fit
                )
            }

            AsyncImage(
                modifier = Modifier.background(Color.Red),
                model = URL_IMAGE_1,
                contentDescription = null,
                placeholder = painterResource(id = R.drawable.loading),
                contentScale = ContentScale.Inside,
                error = painterResource(id = R.drawable.ic_launcher_background)
            )
        }
    }

    companion object {
        const val URL_IMAGE_1 = "https://th.bing.com/th/id/R.3fe53" +
                "2ccea39fb0f53d03dca9472f46e?rik=DETZiSPBKgT0Eg&riu=http" +
                "%3a%2f%2fwww.pixelstalk.net%2fwp-content%2fuploads%2f2016%" +
                "2f10%2fDoraemon-Wallpapers-HD.jpg&ehk=kUpnxKmCGBGG0jEM%2b" +
                "iONn2%2b93zhUqlAWwFHG9p6dN0E%3d&risl=&pid=ImgRaw&r=0"
    }
}
