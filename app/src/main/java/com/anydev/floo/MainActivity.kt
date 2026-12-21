package com.anydev.floo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.anydev.floo.navigation.FlooNavHost
import com.anydev.floo.ui.theme.FlooTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FlooTheme {
                FlooNavHost()
            }
        }
    }
}
