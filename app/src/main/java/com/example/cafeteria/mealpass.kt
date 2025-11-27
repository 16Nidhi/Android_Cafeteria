package com.example.cafeteria

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.cafeteria.ui.theme.CafeteriaTheme

class mealpass : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CafeteriaTheme {
                pass()
            }
        }
    }
}


@Composable
fun pass() {
    var Name by remember { mutableStateOf("") }
    var registrationN0 by remember { mutableStateOf("") }
    var mealtype by remember { mutableStateOf("") }
    var amount by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxSize().padding(20.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(painter= painterResource(id = R.drawable.img3), contentDescription = null,
            modifier = Modifier.size(120.dp).clip(CircleShape))

        Text(text = "Student Name",
            modifier = Modifier.fillMaxWidth(), textAlign = TextAlign.Center
        )

        TextField(value = Name, onValueChange = { Name = it },
            modifier = Modifier.fillMaxWidth())
        Text(
            text = "Registration Number",
            modifier = Modifier.fillMaxWidth(),textAlign = TextAlign.Center
        )

        TextField(
            value = registrationN0, onValueChange = { registrationN0 = it },
            modifier = Modifier.fillMaxWidth()
        )
        Text(text = "Meal Plan Type",
            modifier = Modifier.fillMaxWidth(),textAlign = TextAlign.Center
        )

        TextField(
            value = mealtype, onValueChange = { mealtype = it },
            modifier = Modifier.fillMaxWidth()
        )
        Text(text = "Fee Amount",
            modifier = Modifier.fillMaxWidth(),textAlign = TextAlign.Center
        )

        TextField(value = amount, onValueChange = {amount= it},
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = { }, modifier = Modifier.fillMaxWidth().height(55.dp)
        ) { Text("Get Meal Pass") }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview2() {
    CafeteriaTheme {
        pass()
    }
}
