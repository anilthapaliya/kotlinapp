package com.bca.kotlinapp

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import com.bca.kotlinapp.ui.theme.KotlinAppTheme

class LoginActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            KotlinAppTheme {
                Scaffold(topBar = {},
                    modifier = Modifier.fillMaxSize()) { innerPadding ->
                    //displayImage()
                    previewFunction()
                }
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun previewFunction() {

    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.fillMaxHeight().padding(horizontal = 20.dp, vertical = 25.dp)
    ) {
        displayImage()
        borderInput("Please enter your username", "Username")
        borderInput("Please enter your password","Password")
        displayButton()
        Text("Don't have account? Sign up here",
            modifier = Modifier.padding(top = 40.dp),
            fontSize = 17.sp)
    }
}

@Composable
fun displayText() {

    Text(text = "This is a simple text.",
        fontSize = 30.sp,
        fontWeight = FontWeight.Bold,
        color = Color.Red,
        fontStyle = FontStyle.Italic)
}

@Composable
fun displayImage() {

    Image(
        painter = painterResource(R.drawable.app_logo),
        modifier = Modifier.size(width = 150.dp, height = 150.dp),
        contentDescription = "App Logo"
    )
}

@Composable
fun borderInput(label: String, place: String) {

    OutlinedTextField(value = "",
        modifier = Modifier.fillMaxWidth().padding(vertical = 10.dp),
        label = { Text(label) },
        placeholder = { Text(place) },
        onValueChange = {})
}

@Composable
fun displayButton() {

    val context = LocalContext.current
    Button(onClick = {
        val intent = Intent(context, SignupActivity::class.java)
        intent.putExtra("what_happened", "signup_requested")
        context.startActivity(intent)
    },
        modifier = Modifier.fillMaxWidth()
            .padding(vertical = 10.dp).height(50.dp)) {
        Text("Login", fontSize = 17.sp)
    }
}

@Composable
fun displayInput() {

    TextField(value = "",
        label = { Text("Username") },
        placeholder = { Text("Enter your username") },
        onValueChange = {
            // do something
        }
    )
}

