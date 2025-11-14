package com.example.petcollarapp.webview

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.petcollarapp.ui.screens.webview.WebViewScreen

class WebViewActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val url = intent.getStringExtra("url") ?: "https://petnova.example.com"
        setContent {
            WebViewScreen(url = url)
        }
    }
}
