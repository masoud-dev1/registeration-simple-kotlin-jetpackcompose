package com.example.myapplicationiii

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.myapplicationiii.ui.theme.MyApplicationiiiTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationiiiTheme {

            }
        }
    }
}

@Composable
fun Email(email: String , emailOnChange:(String)-> Unit){
    Column() {
        TextField(
            value = email,
            onValueChange = emailOnChange
        )
        Text(
            text = "this is email : $email"
        )
    }
}

@Composable
fun Password(password: String , passwordOnChange:(String) -> Unit){
    Column() {
        TextField(
            value = password,
            onValueChange = passwordOnChange
        )
        Text(
            text = "this is password : $password"
        )
    }
}

@Composable
fun Registeration(){
    var email by remember{mutableStateOf("")}
    var password by remember{mutableStateOf("")}
    var message by remember { mutableStateOf("") }

    Column() {
        Email(email , {email = it})
        Password(password , {password = it})
        Button(
            onClick = {message = "yes"}
        ) {
            Text(
                text = "Register"
            )
        }

        if(message.isNotEmpty()){
            Text(
                text = "user Successfuly ! (${message})"
            )
        }

    }
}

@Preview(
    showBackground = true,
    showSystemUi = true
)
@Composable
fun GreetingPreview() {
    MyApplicationiiiTheme {
        Registeration()
    }
}