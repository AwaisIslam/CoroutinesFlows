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
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {

    //Creating custom coroutines scope
    private val customLifeCycScope = CoroutineScope(Dispatchers.Main)
    private val TAG = "Coroutines"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // Assignment #1
        GlobalScope.launch {
            val cooBird = launch {
                repeat(4){
                    delay(1000)
                    Log.d(TAG, "onCreate: Coo")
                }
            }
            val cawBird = launch {
                repeat(4){
                    delay(1000)
                    Log.d(TAG, "onCreate: Caw")
                }
            }
            val chirpBird = launch {
                repeat(4){
                    delay(1000)
                    Log.d(TAG, "onCreate: Chirp")
                }
            }
            cooBird.join()
            cawBird.join()
            chirpBird.join()
            Log.d(TAG, "onCreate: All birds are make their sound")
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
        customLifeCycScope.cancel()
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