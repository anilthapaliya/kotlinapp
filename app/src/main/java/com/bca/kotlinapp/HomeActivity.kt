package com.bca.kotlinapp

import android.app.AlertDialog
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
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.core.content.ContextCompat
import com.bca.kotlinapp.ui.theme.KotlinAppTheme
import java.util.jar.Manifest

class HomeActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            KotlinAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Home Screen",
                        modifier = Modifier.padding(innerPadding)
                    )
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

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    KotlinAppTheme {
        Greeting("Android")
    }
}