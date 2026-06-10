package com.example.ulartanggaar

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.ulartanggaar.ui.navigation.AppNavGraph
import com.example.ulartanggaar.ui.theme.UlarTanggaARTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            UlarTanggaARTheme {
                AppNavGraph()
            }
        }
    }
}
