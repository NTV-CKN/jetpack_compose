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
import androidx.compose.foundation.shape.RoundedCornerShape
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
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.firstjp.ui.theme.Green
import com.example.firstjp.ui.theme.Purple40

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
            IntroduceZeztz()
        }
    }


    @Composable
    fun IntroduceZeztz() {
        val rainbow = listOf(
            colorResource(id = R.color.rainbow_red),
            colorResource(id = R.color.rainbow_yellow),
            colorResource(id = R.color.rainbow_orange),
            colorResource(id = R.color.rainbow_blue),
            colorResource(id = R.color.rainbow_green),
            colorResource(id = R.color.rainbow_indigo),
            colorResource(id = R.color.rainbow_violet)
        )
        val brushRainbow = remember {
            Brush.linearGradient(rainbow)
        }

        Row(
            modifier = Modifier.padding(dimensionResource(id = R.dimen.dimen_8dp))
        ) {
            Image(
                painter = painterResource(id = R.drawable.zeztz),
                contentDescription = null,
                modifier = Modifier
                    .weight(1f)
                    .clip(CircleShape)
                    .size(dimensionResource(id = R.dimen.dimen_image_introduce))
                    .border(
                        BorderStroke(
                            dimensionResource(id = R.dimen.dimen_4dp),
                            brushRainbow
                        ),
                        CircleShape
                    ),
                contentScale = ContentScale.Crop
            )

            Text(
                text = stringResource(id = R.string.txt_introduce_zeztz),
                modifier = Modifier
                    .padding(start = dimensionResource(id = R.dimen.dimen_4dp))
                    .align(Alignment.CenterVertically)
                    .border(
                        dimensionResource(id = R.dimen.dimen_2dp),
                        colorResource(id = R.color.purple_200),
                        RoundedCornerShape(dimensionResource(id = R.dimen.dimen_8dp)),
                    )
                    .weight(2f),
                fontFamily = FontFamily(
                    Font(R.font.epunda_slab_bold, FontWeight.Bold),
                    Font(R.font.epunda_slab_regular, FontWeight.Normal)
                ),
                style = TextStyle(
                    fontSize = 24.sp,
                    textAlign = TextAlign.Center,
                    fontWeight = FontWeight.Bold
                )
            )
        }
    }
}
