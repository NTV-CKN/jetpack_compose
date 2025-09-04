package com.example.firstjp

import android.graphics.drawable.shapes.OvalShape
import android.os.Bundle
import android.util.Patterns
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
import androidx.compose.material.icons.automirrored.filled.Login
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Done
import androidx.compose.material.icons.filled.Login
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
        LoginScreen()
    }

    @Composable
    private fun LoginScreen() {
        Column(
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .fillMaxSize()
                .padding(8.dp, top = 30.dp)
        ) {
            val email = rememberSaveable {
                mutableStateOf("")
            }
            val passwd = rememberSaveable {
                mutableStateOf("")
            }
            val notifyText = rememberSaveable {
                mutableStateOf("")
            }

            NotifyText(text = notifyText.value)
            EmailTextField(text = email.value) {
                email.value = it
            }
            PasswordTextField(text = passwd.value) {
                passwd.value = it
            }
            LoginButton {
                if (checkEmailFormat(email.value) && passwd.value.isNotEmpty()) {
                    notifyText.value = "Login successfully! Welcome ${email.value}"
                } else {
                    notifyText.value = "Incorrect format or email/password is empty!"
                }
            }
        }
    }

    @OptIn(ExperimentalFoundationApi::class)
    @Composable
    private fun NotifyText(text: String) {
        Text(
            text = text,
            style = TextStyle(
                fontSize = 24.sp,
                color = colorResource(id = R.color.purple_200),
                fontWeight = FontWeight.Bold
            ),
            modifier = Modifier
                .padding(bottom = 9.dp)
                .basicMarquee(
                iterations = Int.MAX_VALUE,
                animationMode = MarqueeAnimationMode.Immediately
            )
        )
    }

    @Composable
    private fun EmailTextField(text: String, onTextChanged: (String) -> Unit) {
        OutlinedTextField(
            label = { Text(text = "Enter your email") },
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Email
            ),
            value = text,
            onValueChange = onTextChanged
        )
    }

    @Composable
    private fun PasswordTextField(text: String, onTextChanged: (String) -> Unit) {
        val isVisibilityPasswd = remember {
            mutableStateOf(false)
        }

        val visualTransformation = remember {
            mutableStateOf<VisualTransformation>(PasswordVisualTransformation())
        }

        OutlinedTextField(
            label = { Text(text = "Enter your password") },
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Password
            ),
            trailingIcon = {
                IconButton(onClick = {
                    isVisibilityPasswd.value = !isVisibilityPasswd.value
                    if (!isVisibilityPasswd.value) {
                        visualTransformation.value = PasswordVisualTransformation()
                    } else {
                        visualTransformation.value = VisualTransformation.None
                    }
                }) {
                    Icon(
                        imageVector = checkVisibilityOfPasswd(isVisibilityPasswd.value),
                        contentDescription = null
                    )
                }
            },
            visualTransformation = visualTransformation.value,
            value = text,
            onValueChange = onTextChanged
        )
    }

    @Composable
    private fun LoginButton(onButtonClick: () -> Unit) {
        Button(
            modifier = Modifier.padding(top = 34.dp),
            onClick = onButtonClick
        ) {
            Text(text = "Login")
            Spacer(modifier = Modifier.padding(2.dp))
            Icon(imageVector = Icons.AutoMirrored.Filled.Login, contentDescription = null)
        }
    }

    private fun checkVisibilityOfPasswd(value: Boolean): ImageVector {
        return if (value)
            Icons.Filled.VisibilityOff
        else
            Icons.Filled.Visibility
    }

    private fun checkEmailFormat(email: String): Boolean {
        if (email.contains("@")) {
            return Patterns.EMAIL_ADDRESS.matcher(email).matches()
        }
        return false
    }
}
