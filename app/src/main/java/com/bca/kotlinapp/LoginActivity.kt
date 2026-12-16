package com.bca.kotlinapp

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.bca.kotlinapp.ui.theme.KotlinAppTheme

class LoginActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            KotlinAppTheme {
                Scaffold(topBar = {},
                    modifier = Modifier.fillMaxSize()) { innerPadding ->
                    LoginScreen()
                }
            }
        }

        val data = intent.getStringExtra("what_happened")
        println("Intent Data: $data")
    }
}

@Composable
fun LoginScreen() {

    val context = LocalContext.current
    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.fillMaxHeight().padding(horizontal = 20.dp, vertical = 25.dp)
    ) {
        displayImage()
        Text("Cooksy",
            modifier = Modifier.padding(bottom = 20.dp),
            style = MaterialTheme.typography.labelLarge)
        borderInputUsername()
        borderInputPassword()
        displayButton()
        Row() {
            Text("Don't have account? ",
                modifier = Modifier.padding(top = 40.dp),
                style = MaterialTheme.typography.labelSmall)
            Text("Sign up here",
                modifier = Modifier.padding(top = 40.dp)
                    .clickable(true, onClick = {
                        context.startActivity(
                            Intent(context,
                                SignupActivity::class.java))
                    }),
                style = MaterialTheme.typography.labelSmall)
        }
    }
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
fun borderInputUsername() {

    OutlinedTextField(value = "",
        modifier = Modifier.fillMaxWidth().padding(vertical = 10.dp),
        label = { Text("Username", style = MaterialTheme.typography.labelSmall) },
        placeholder = { Text("eg. henry123", style = MaterialTheme.typography.labelSmall) },
        onValueChange = {})
}

@Composable
fun borderInputPassword() {

    OutlinedTextField(value = "",
        modifier = Modifier.fillMaxWidth().padding(vertical = 10.dp),
        label = { Text("Password", style = MaterialTheme.typography.labelSmall) },
        placeholder = { Text("****", style = MaterialTheme.typography.labelSmall) },
        onValueChange = {})
}

@Composable
fun displayButton() {

    val context = LocalContext.current
    ElevatedButton(onClick = {
        context.startActivity(Intent(context, HomeActivity::class.java))
        (context as ComponentActivity).finish()
    },
        shape = RoundedCornerShape(4.dp),
        modifier = Modifier.fillMaxWidth()
            .padding(vertical = 20.dp).height(50.dp),
        colors = ButtonDefaults.buttonColors(containerColor = Color.Black,
            contentColor = Color.White)) {
        Text("Login", fontSize = 19.sp, style = MaterialTheme.typography.labelMedium)
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PreviewScreen() {
    KotlinAppTheme {
        LoginScreen()
    }
}
