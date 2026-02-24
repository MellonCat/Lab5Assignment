package com.example.project5

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.project5.ui.theme.Project5Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Project5Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Switch(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun Switch(modifier: Modifier = Modifier) {
    //default state for toggle switch
    val switchState = remember { mutableStateOf(false) }
    val myText = remember { mutableStateOf("The image is visible") }
    val myAlphaValue = remember { mutableStateOf(1F) }
    //create a column to add UI Components to them
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(50.dp))
        Switch(
            checked = switchState.value,
            onCheckedChange = { switchState.value = it },
            colors = SwitchDefaults.colors(
                checkedThumbColor = Color.Blue,
                checkedTrackColor = Color.Red,
                uncheckedThumbColor = Color.Red,
                uncheckedTrackColor = Color.Blue
            )
        )
        Spacer(modifier = Modifier.height(30.dp))
        if (!switchState.value) {
            myText.value = "The image is visible"
            myAlphaValue.value = 1F
        } else {
            myText.value = "The image is invisible"
            myAlphaValue.value = 0F
        }
        Image(
            painter = painterResource(id = R.drawable.first_image),
            contentDescription = "My Image",
            modifier = Modifier
                .size(300.dp)
                .alpha(myAlphaValue.value)
        )
        Spacer(modifier = Modifier.height(30.dp))
        Text(
            text = myText.value,
            fontSize = 20.sp,
            color = Color.White,
            modifier = Modifier
                .background(Color.Blue)
                .width(300.dp)
                .padding(vertical = 10.dp),
            textAlign = TextAlign.Center
        )
    }
}

@Preview(
    showBackground = true, showSystemUi = true,
    device = "spec:width=300dp,height=500dp,dpi=200"
)
@Composable
fun Preview() {
    Project5Theme {
        Switch()
    }
}