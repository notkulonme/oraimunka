package com.example.oraimunka

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.oraimunka.ui.navigation.AppNavHost
import com.example.oraimunka.ui.theme.OraimunkaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            OraimunkaTheme {
                AppNavHost(modifier = Modifier.fillMaxSize())
            }
        }
    }
}

@Composable
fun AppPreview(modifier: Modifier = Modifier) {
    AppNavHost(modifier = modifier)
}

@Preview(showBackground = true)
@Composable
fun AppPreviewScreen() {
    OraimunkaTheme {
        AppPreview()
    }
}