package com.bca.kotlinapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import com.bca.kotlinapp.ui.theme.KotlinAppTheme

class LandingActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {

        installSplashScreen()
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            KotlinAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    landingScreen()
                }
            }
        }
    }
}

@Preview(showSystemUi = true)
@Composable
fun landingScreen() {

    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        // Background Image
        Image(painter = painterResource(R.drawable.fuchs),
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop,
            contentDescription = "")

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(20.dp)
                .align(Alignment.BottomCenter)
        ) {
            button("Login", Color.White, Color.Black)
            button("Signup", Color.Black, Color.White)
            Text("Continue as a guest",
                modifier = Modifier.padding(vertical = 30.dp),
                fontSize = 18.sp)
        }
    }
}

@Composable
fun button(value: String, bgColor: Color, fontColor: Color) {
    
    ElevatedButton(onClick = {},
        shape = RoundedCornerShape(4.dp),
        modifier = Modifier.fillMaxWidth()
            .padding(vertical = 20.dp).height(50.dp),
        colors = ButtonDefaults.buttonColors(containerColor = bgColor,
            contentColor = fontColor)) {
        Text(value, fontSize = 19.sp)
    }
}
