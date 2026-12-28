package com.bca.kotlinapp

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AlertDialog
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import com.bca.kotlinapp.ui.theme.KotlinAppTheme
import androidx.core.net.toUri
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.async
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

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

        // Perform some task
        val job = lifecycleScope.launch(Dispatchers.IO) {
            // Parallel execution
            async {
                performTask1()
            }
            async(Dispatchers.Default) {
                performTask2()
            }
        }

        job.cancel()
    }

}

suspend fun performTask1() {
    println("Background work 1 started ..")
    delay(4000)
    println("Background work 1 completed ..")
}

suspend fun performTask2() {
    println("Background work 2 started ..")
    delay(3000)
    println("Background work 2 completed ..")
}

@Composable
fun landingScreen() {

    val context = LocalContext.current

    Box(
        modifier = Modifier.fillMaxSize(),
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
                modifier = Modifier.padding(vertical = 30.dp)
                    .clickable(true, onClick = {
                        context.startActivity(Intent(context, GuestActivity::class.java))
                        //(context as ComponentActivity).finish()
                    }),
                style = MaterialTheme.typography.labelSmall)
        }
    }
}

@Composable
fun button(value: String, bgColor: Color, fontColor: Color) {

    val context = LocalContext.current
    ElevatedButton(onClick = {
        // Open Login Activity
        val intent = Intent(context, LoginActivity::class.java)
        intent.putExtra("what_happened", "Login Requested")
        context.startActivity(intent)
        (context as ComponentActivity).finish()
    },
        shape = RoundedCornerShape(4.dp),
        modifier = Modifier.fillMaxWidth()
            .padding(vertical = 20.dp).height(50.dp),
        colors = ButtonDefaults.buttonColors(containerColor = bgColor,
            contentColor = fontColor)) {
        Text(value, fontSize = 19.sp, style = MaterialTheme.typography.labelMedium)
    }
}

@Preview(showSystemUi = true)
@Composable
fun Preview() {
    KotlinAppTheme() {
        landingScreen()
    }
}
