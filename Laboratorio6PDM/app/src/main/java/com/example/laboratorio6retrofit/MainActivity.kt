package com.example.laboratorio6retrofit

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.laboratorio6retrofit.ui.screens.MealScreen
import com.example.laboratorio6retrofit.ui.theme.Laboratorio6RetrofitTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Laboratorio6RetrofitTheme {

                MealScreen()

            }
        }
    }
}
