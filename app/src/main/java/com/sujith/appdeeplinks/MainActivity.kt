package com.sujith.appdeeplinks

import android.os.Bundle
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
import androidx.navigation.compose.rememberNavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.sujith.appdeeplinks.ui.theme.AppDeepLinksTheme
import androidx.navigation.NavHostController

import android.content.Intent
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue

class MainActivity : ComponentActivity() {
    // Keep track of the intent so compose can react dynamically when onNewIntent fires
    private var currentIntent by mutableStateOf<Intent?>(null)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Handle Firebase deep link custom data payload
        handleFirebaseDeepLink(intent)
        currentIntent = intent

        enableEdgeToEdge()
        setContent {
            AppDeepLinksTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    AppNavigation(intent = currentIntent)
                }
            }
        }
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        // Intercept new intents when app is running in the background
        handleFirebaseDeepLink(intent)
        currentIntent = intent
    }

    private fun handleFirebaseDeepLink(intent: Intent?) {
        // If the intent contains a custom data payload from Firebase with the key "deep_link",
        // we extract it and set it as the Intent's data. 
        // This tricks the navigation system into treating it like a standard clicked link!
        val deepLinkString = intent?.extras?.getString("deep_link")
        if (!deepLinkString.isNullOrEmpty()) {
            intent.data = android.net.Uri.parse(deepLinkString)
        }
    }
}
