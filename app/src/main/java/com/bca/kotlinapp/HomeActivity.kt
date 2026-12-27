package com.bca.kotlinapp

import android.app.AlertDialog
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.util.Log
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.bca.kotlinapp.ui.theme.KotlinAppTheme
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.cancel
import kotlinx.coroutines.job
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class HomeActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            KotlinAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    homeScreen()
                }
            }
        }

        if (ContextCompat.checkSelfPermission(this, android.Manifest.permission.CAMERA)
            == PackageManager.PERMISSION_GRANTED) {
            Toast.makeText(this, "Permission already is granted.", Toast.LENGTH_LONG).show()
        }
        else {
            requestPermission.launch(android.Manifest.permission.CAMERA)
        }
    }

    private val requestPermission = registerForActivityResult(
        ActivityResultContracts.RequestPermission()) { isGranted ->
        if (isGranted) {
            Toast.makeText(this, "Permission is granted.", Toast.LENGTH_LONG).show()
        } else {
            if (!shouldShowRequestPermissionRationale(android.Manifest.permission.CAMERA)) {
                // Show dialog box
                AlertDialog.Builder(this)
                    .setTitle("Camera Permission")
                    .setMessage("This app needs camera to capture images.")
                    .setPositiveButton("GOTO SETTINGS") { dialog, which ->
                        // Goto camera permission settings
                        val intent = Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS)
                        intent.data = Uri.fromParts("package", "com.bca.kotlinapp", null)
                        startActivity(intent)
                        dialog.dismiss()
                    }
                    .setNegativeButton("Cancel") {
                        dialog, which ->
                        dialog.dismiss()
                    }.show()
            }
            else {
                Toast.makeText(this, "Permission is denied.", Toast.LENGTH_LONG).show()
            }
        }
    }

}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun GreetingPreview() {
    KotlinAppTheme {
        homeScreen()
    }
}

@Composable
fun homeScreen() {

    val scope = rememberCoroutineScope()
    var isLoading by remember { mutableStateOf(false) }
    var progress by remember { mutableFloatStateOf(0f) }
    var message by remember { mutableStateOf("Ready to start") }
    var counter by remember { mutableIntStateOf(0) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center) {

        Text(
            text = "Coroutine Demonstration",
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(modifier = Modifier.height(30.dp))

        // Progress indicator
        LinearProgressIndicator(
            progress = { progress },
            modifier = Modifier.fillMaxWidth().height(12.dp),
            color = MaterialTheme.colorScheme.primary,
            trackColor = MaterialTheme.colorScheme.surfaceVariant
        )

        Spacer(modifier = Modifier.height(12.dp))
        Text("${(progress * 100).toInt()}%")

        Text(message)
        Spacer(modifier = Modifier.height(24.dp))

        // Start background task
        Button(
            onClick = {
                scope.launch {
                    isLoading = true
                    message = "Work on progress .."
                    // Simulating long running task
                    /*val job = CoroutineScope(Dispatchers.Default).launch {
                        for (i in 1 .. 10000000L) {
                            progress = i / 10000000f
                        }
                    }
                    job.join()*/

                    val job = CoroutineScope(Dispatchers.Default).async {
                        for (i in 1 .. 10000000L) {
                            CoroutineScope(Dispatchers.Main).launch {
                                progress = i / 10000000f
                            }
                        }
                        progress
                    }
                    job.await()

                    isLoading = false
                    message = "Completed"
                }
            },
            enabled = !isLoading
        ) {
            Text("Start Background Task", style = MaterialTheme.typography.labelSmall)
        }

        Spacer(modifier = Modifier.height(20.dp))
        HorizontalDivider()
        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Vote Counter: $counter",
            modifier = Modifier.padding(bottom = 10.dp),
            style = MaterialTheme.typography.labelSmall
        )

        Button(
            onClick = {
                counter++
            }
        ) {
            Text("Vote Now",
                style = MaterialTheme.typography.labelSmall)
        }
    }
}

