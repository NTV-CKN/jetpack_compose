package com.example.firstjp

import android.graphics.drawable.shapes.OvalShape
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.MarqueeAnimationMode
import androidx.compose.foundation.background
import androidx.compose.foundation.basicMarquee
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Done
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material.icons.sharp.Visibility
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedIconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextOverflow

import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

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
        TextFieldScreen()
    }

    @Composable
    fun TextFieldScreen() {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(8.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            OutlineTextFieldExample()
            TextFieldExample()
            BasicTextFieldExample()
        }
    }

    @Composable
    private fun OutlineTextFieldExample() {
        val stateTextField = rememberSaveable {
            mutableStateOf("")
        }

        OutlinedTextField(
            modifier = Modifier
                .padding(bottom = 10.dp)
                .fillMaxWidth(),
            maxLines = 2,
            textStyle = TextStyle(
                color = colorResource(id = R.color.purple_700),
                fontSize = 24.sp,
                fontStyle = FontStyle.Italic
            ),
            trailingIcon = {
                IconButton(onClick = {}) {
                    Icon(imageVector = Icons.Filled.Done, contentDescription = null)
                }
            },
            label = { Text(text = "This is an Outline Text Field") },
            value = stateTextField.value,
            onValueChange = { stateTextField.value = it }
        )
    }

    @Composable
    private fun TextFieldExample() {
        val stateTextField = rememberSaveable {
            mutableStateOf("")
        }
        val rainbow = listOf(
            Color(0xFFFF0000), // Red
            Color(0xFFFF7F00), // Orange
            Color(0xFFFFFF00), // Yellow
            Color(0xFF00FF00), // Green
            Color(0xFF0000FF), // Blue
            Color(0xFF4B0082), // Indigo
            Color(0xFF8B00FF)  // Violet
        )
        val brush = remember {
            Brush.linearGradient(rainbow)
        }
        val visualTransformation = remember {
            mutableStateOf<VisualTransformation>(PasswordVisualTransformation())
        }

        Row {
            TextField(
                modifier = Modifier
                    .padding(bottom = 10.dp)
                    .weight(1f)
                    .fillMaxWidth(),
                textStyle = TextStyle(
                    brush = brush
                ),
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Password
                ),
                visualTransformation = visualTransformation.value,
                label = { Text(text = "This is a Text Field") },
                value = stateTextField.value,
                onValueChange = { stateTextField.value = it }
            )
            Icon(
                imageVector = checkVisualTextField(visualTransformation.value),
                contentDescription = null,
                modifier = Modifier
                    .size(29.dp)
                    .align(alignment = Alignment.CenterVertically)
                    .clickable {
                        if (visualTransformation.value is PasswordVisualTransformation) {
                            visualTransformation.value = VisualTransformation.None
                        } else {
                            visualTransformation.value = PasswordVisualTransformation()
                        }
                    }
            )
        }
    }

    @Composable
    private fun BasicTextFieldExample() {
        val stateTextField = rememberSaveable {
            mutableStateOf("Here")
        }
        BasicTextField(
            modifier = Modifier
                .padding(bottom = 10.dp)
                .fillMaxWidth(),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Ascii,
                capitalization = KeyboardCapitalization.Words
            ),
            value = stateTextField.value,
            onValueChange = { stateTextField.value = it }
        )
    }

    @OptIn(ExperimentalFoundationApi::class)
    @Composable
    fun ButtonSample(fullName: String, onValueChange: (String) -> Unit) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(colorResource(id = R.color.teal_200)),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            val fullNameLocal = rememberSaveable {
                mutableStateOf("")
            }

            val maxLines = rememberSaveable {
                mutableIntStateOf(3)
            }

            val action = rememberSaveable {
                mutableStateOf("View More")
            }
            Text(
                text = "Jetpack compose".repeat(25),
                maxLines = maxLines.value,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier
                    .padding(5.dp)
                    .border(
                        width = 1.dp,
                        shape = RoundedCornerShape(10.dp),
                        color = Color.Yellow
                    )
            )

            //Text button
            TextButton(
                onClick = {
                    maxLines.intValue = if (maxLines.intValue == 3) {
                        action.value = "Collapse"
                        Int.MAX_VALUE
                    } else {
                        action.value = "View More"
                        3
                    }
                },
                modifier = Modifier
                    .padding(10.dp)
                    .align(Alignment.End),
            ) {
                Icon(imageVector = Icons.Filled.Done, contentDescription = null)
                Spacer(modifier = Modifier.padding(5.dp))
                Text(text = action.value)
            }

            Text(
                text = "Hello $fullName!",
                modifier = Modifier.basicMarquee(
                    iterations = Int.MAX_VALUE,
                    animationMode = MarqueeAnimationMode.Immediately
                ),
                style = TextStyle(
                    fontSize = 30.sp,
                    color = colorResource(id = R.color.white)
                )
            )
            OutlinedTextField(
                value = fullNameLocal.value,
                onValueChange = { fullNameLocal.value = it },
                label = {
                    Text(
                        text = stringResource(
                            id = R.string.txt_hint
                        )
                    )
                }
            )
            Column(
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                //Filled
                Button(
                    onClick = { onValueChange.invoke(fullNameLocal.value) },
                    modifier = Modifier.padding(10.dp)
                ) {
                    Icon(imageVector = Icons.Filled.Done, contentDescription = null)
                    Spacer(modifier = Modifier.padding(5.dp))
                    Text(text = "Filled")
                }

                //Elevated
                ElevatedButton(
                    onClick = { onValueChange.invoke(fullNameLocal.value) },
                    modifier = Modifier
                        .padding(10.dp)
                        .shadow(3.dp, shape = RoundedCornerShape(19.dp))
                ) {
                    Icon(imageVector = Icons.Filled.Done, contentDescription = null)
                    Spacer(modifier = Modifier.padding(5.dp))
                    Text(text = "Elevated")
                }
                //Filled Tonal
                FilledTonalButton(
                    onClick = { onValueChange.invoke(fullNameLocal.value) },
                    modifier = Modifier.padding(10.dp)
                ) {
                    Icon(imageVector = Icons.Filled.Done, contentDescription = null)
                    Spacer(modifier = Modifier.padding(5.dp))
                    Text(text = "Filled Tonal")
                }

                //Outline Button
                OutlinedButton(
                    onClick = { onValueChange.invoke(fullNameLocal.value) },
                    modifier = Modifier.padding(10.dp),
//                    colors = ButtonColors(contentColor = colorResource(id = R.color.purple_200),
//                        disabledContentColor = colorResource(id = R.color.black),
//                        containerColor = colorResource(id = R.color.purple_500),
//                        disabledContainerColor = colorResource(id = R.color.purple_500))
                ) {
                    Icon(imageVector = Icons.Filled.Done, contentDescription = null)
                    Spacer(modifier = Modifier.padding(5.dp))
                    Text(text = "Outline Button")
                }
            }
        }
    }

    private fun checkVisualTextField(visualTransformation: VisualTransformation): ImageVector {
        return if (visualTransformation is PasswordVisualTransformation) {
            Icons.Filled.Visibility
        } else {
            Icons.Filled.VisibilityOff
        }
    }
}