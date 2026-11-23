package eu.phamtung.drumvp

import android.Manifest
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import eu.phamtung.drumvp.ui.theme.DruMVPTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val requestPermissionLauncher = registerForActivityResult(
            ActivityResultContracts.RequestPermission()) {
                isGranted: Boolean ->
                    if (isGranted) {
                        Log.i("Permission", "Granted")
                    } else {
                        Log.i("Permission", "Denied")
                    }
            }
        enableEdgeToEdge()
        requestPermissionLauncher.launch(Manifest.permission.CAMERA)
        setContent {
            DrumView()
        }
    }
}

@Composable
fun Greeting(name: String) {
    Text(
        text = "Hello $name!",
        color = Color.Blue,
        modifier = Modifier
            .background(Color.Red)
            .padding(all = 20.dp)
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    DruMVPTheme {
        Box(Modifier.background(Color.Yellow)
            .padding(all = 12.dp)) {
            Greeting("Android")
        }
    }
}