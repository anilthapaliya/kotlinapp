package com.bca.kotlinapp

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.core.net.toUri
import com.bca.kotlinapp.ui.theme.KotlinAppTheme

class GuestActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            KotlinAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    GuestScreen()
                }
            }
        }
    }

}
@Composable
fun GuestScreen() {

    val context = LocalContext.current

    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .padding(20.dp)
            .fillMaxSize()
    ) {
        Text("Guest Mode",
            style = MaterialTheme.typography.labelLarge)
        displayImage()
        Text("Cooksy",
            style = MaterialTheme.typography.labelLarge)
        Text("Please get in touch with us:",
            modifier = Modifier.padding(top = 40.dp),
            style = MaterialTheme.typography.labelMedium)
        Box(modifier = Modifier.padding(vertical = 10.dp))

        Item(R.drawable.globe, "www.cooksy.app") {
            val intent = Intent(Intent.ACTION_VIEW)
            intent.data = "https://cooksy.app".toUri()
            context.startActivity(intent)
        }
        Item(R.drawable.call, "+977-984509875", onClick = {
            val intent = Intent(Intent.ACTION_DIAL)
            intent.data = "tel:+977-984509875".toUri()
            context.startActivity(intent)
        })
        Item(R.drawable.sms, "Send us a message") {
            val intent = Intent(Intent.ACTION_SENDTO)
            intent.data = "smsto:+977-984509875".toUri()
            intent.putExtra("sms_body", "Please call me asap when you get this. I miss you.")
            context.startActivity(intent)
        }
    }
}

@Composable
fun Item(image: Int, text: String, onClick: () -> Unit) {
    Row(modifier = Modifier.fillMaxWidth().clickable(true, onClick = { onClick() }),
        verticalAlignment = Alignment.CenterVertically) {
        IconButton(onClick = {}) { Image(painter = painterResource(image), contentDescription = "") }
        Text(text,
            style = MaterialTheme.typography.labelSmall)
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun GuestPreview() {
    KotlinAppTheme {
        GuestScreen()
    }
}
