package com.ak.coroutinesflows

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.ak.coroutinesflows.ui.theme.CoroutinesFlowsTheme
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.cancel
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {

    //Creating custom coroutines scope
    private val birdsCoroutineScope = CoroutineScope(Dispatchers.Default)
    private val TAG = "Coroutines"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // Assignment #2
        birdsCoroutineScope.launch {
            launch {
                while (isActive){
                    delay(1000)
                    Log.d(TAG, "onCreate: Coo")
                }
            }
            launch {
                while (isActive){
                    delay(1000)
                    Log.d(TAG, "onCreate: Caw")
                }
            }
            launch {
                while (isActive){
                    delay(1000)
                    Log.d(TAG, "onCreate: Chirp")
                }
            }
            delay(10_000)
            birdsCoroutineScope.cancel()
            Log.d(TAG, "onCreate: Window closed after 10 seconds")
        }

        setContent {
            CoroutinesFlowsTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        birdsCoroutineScope.cancel()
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
    CoroutinesFlowsTheme {
        Greeting("Android")
    }
}