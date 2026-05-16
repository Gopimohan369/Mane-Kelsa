package com.example.mane_kelsa

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.mane_kelsa.ui.ManeKelsaApp
import com.example.mane_kelsa.ui.theme.ManeKelsaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ManeKelsaTheme {
                ManeKelsaApp()
            }
        }
    }
}
