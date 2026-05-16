package com.example.sahyadrisamrakshane

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.sahyadrisamrakshane.app.SamrakshaneApp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SamrakshaneApp()
        }
    }
}
