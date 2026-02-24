package com.example.project2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.project2.ui.theme.Project2Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Project2Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    UIImageTextFieldButton(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun UIImageTextFieldButton(modifier: Modifier = Modifier) {
    val myButtonBackgroundColor = remember { mutableStateOf(Color.Red) }
    val myButtonText = remember { mutableStateOf("Do Your Magic") }
    val myButtonTextColor = remember { mutableStateOf(Color.White) }
    val myText = remember { mutableStateOf("Hello World") }
    val myTextColor = remember { mutableStateOf(Color.Black) }
    val buttonStatus = remember { mutableStateOf(true) }
    val valueOnTextField = remember { mutableStateOf("") }
    val userInput = remember { mutableStateOf("Result:") }
    val myImage = remember { mutableStateOf(R.drawable.first_image) }
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color.White),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(id = myImage.value),
            contentDescription = "My Image",
            modifier = Modifier.size(300.dp),
            contentScale = ContentScale.Fit,
            alignment = Alignment.Center
        )
        Spacer(modifier = modifier.size(30.dp))
        if (!buttonStatus.value) {
            Text(
                text = myText.value,
                color = myTextColor.value,
                fontSize = 24.sp,
                textAlign = TextAlign.Center,
                modifier = modifier
                    .background(Color.Red)
                    .padding(10.dp)
            )
        }
        Spacer(modifier = modifier.size(30.dp))
        Button(
            onClick = {
                if (buttonStatus.value) {
                    myButtonBackgroundColor.value = Color.Green
                    myButtonText.value = "Magic Done"
                    myButtonTextColor.value = Color.Black
                    myText.value = "Magic Done"
                    myTextColor.value = Color.White
                    myText.value = "Hello Compose"
                    myImage.value = R.drawable.second_image
                    buttonStatus.value = false
                } else {
                    myButtonBackgroundColor.value = Color.Red
                    myButtonText.value = "Do Your Magic"
                    myButtonTextColor.value = Color.White
                    myText.value = "Hello World"
                    myTextColor.value = Color.Black
                    myImage.value = R.drawable.first_image
                    buttonStatus.value = true
                }
                userInput.value = valueOnTextField.value
                valueOnTextField.value = ""
            },
            modifier.size(250.dp, 60.dp),
            colors = ButtonDefaults.buttonColors(myButtonBackgroundColor.value),
            border = BorderStroke(3.dp, Color.Black)
        ) {
            Text(
                text = myButtonText.value,
                color = myButtonTextColor.value,
                fontSize = 20.sp,
                textAlign = TextAlign.Center
            )
        }
        Spacer(modifier = modifier.size(30.dp))
        TextField(
            value = valueOnTextField.value,
            onValueChange = { valueOnTextField.value = it },
            label = { Text(text = "Enter your name") },
            modifier = Modifier.width(300.dp),
            colors = TextFieldDefaults.colors(
                focusedTextColor = Color.Black,
                unfocusedTextColor = Color.Red,
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.DarkGray,
            ),
            textStyle = TextStyle.Default.copy(fontSize = 20.sp),
            maxLines = 4,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            visualTransformation = PasswordVisualTransformation()
        )
        Spacer(modifier = modifier.size(30.dp))
        Text(
            text = userInput.value,
            color = myTextColor.value,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .background(Color.Red)
                .padding(10.dp)
        )

    }
}

@Preview(
    showBackground = true, showSystemUi = true,
    device = "spec:width=300dp,height=500dp,dpi=200"
)
@Composable
fun Preview() {
    Project2Theme {
        UIImageTextFieldButton()
    }
}