package com.playground.android

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.playground.android.presentation.ShopApp
import com.playground.android.ui.theme.PlaygroundTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // WindowInsets / edge-to-edge — system bars consumidos pelo Scaffold das screens.
        enableEdgeToEdge()
        setContent {
            PlaygroundTheme {
                ShopApp()
            }
        }
    }
}
