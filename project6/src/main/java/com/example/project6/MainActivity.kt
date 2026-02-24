package com.example.project6

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import com.example.project6.ui.theme.Project6Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Project6Theme {
                Scaffold( modifier = Modifier.fillMaxSize() ) { innerPadding ->
                    DropDown(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun DropDown(modifier: Modifier = Modifier) {
    val dropDownStatus = remember { mutableStateOf(false) }
    val itemPosition = remember { mutableStateOf(0) }
    val countryList = listOf("Germany", "France", "Spain", "Italy", "United Kingdom")
    Column(
        modifier = Modifier
            .fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box {
            Row(
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .clickable { dropDownStatus.value = true }
            ) {
                Text(
                    text = countryList[itemPosition.value],
                    fontSize = 20.sp,
                )
                Icon(
                    imageVector = Icons.Default.ArrowDropDown,
                    contentDescription = "Dropdown arrow"
                )
            }
            DropdownMenu(
                expanded = dropDownStatus.value,
                onDismissRequest = { dropDownStatus.value = false }
            ) {
                countryList.forEachIndexed { index, country ->
                    DropdownMenuItem(
                        text = { Text(text = country) },
                        onClick = {
                            itemPosition.value = index
                            dropDownStatus.value = false
                        }
                    )
                }
            }
        }
    }
}


@Preview(
    showBackground = true, showSystemUi = true,
    device = "spec:width=300dp,height=500dp,dpi=200"
)
@Composable
fun Preview() {
    Project6Theme {
        DropDown()
    }
}