package com.sujith.appdeeplinks.ui.screens

import android.util.Log
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.google.firebase.Firebase
import com.google.firebase.analytics.FirebaseAnalytics
import com.google.firebase.crashlytics.FirebaseCrashlytics
import com.google.firebase.messaging.FirebaseMessaging
import com.google.firebase.perf.FirebasePerformance
import com.sujith.appdeeplinks.MainViewModel
import com.sujith.appdeeplinks.Routes
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import android.os.Bundle
import androidx.compose.ui.platform.LocalContext
import androidx.core.os.bundleOf
import androidx.navigation.NavController
import kotlinx.coroutines.DelicateCoroutinesApi
import java.net.HttpURLConnection

@Suppress("EffectKeys")
@Composable
fun HomeScreen(viewModel: MainViewModel, navController: NavController) {
    val scrollState = rememberScrollState()
    var token by remember { mutableStateOf("Loading...") }
    var performanceResult by remember { mutableStateOf("") }
    var context = LocalContext.current
    // Get Firebase token
    LaunchedEffect(Unit) {
        FirebaseMessaging.getInstance().token.addOnCompleteListener { task ->
            if (task.isSuccessful) {
                token = task.result ?: "Failed to get token"
                Log.d("AppDeepLinks", "FCM Token (LaunchedEffect): $token")
            } else {
                token = "Error: ${task.exception?.message}"
                Log.e("AppDeepLinks", "FCM Token Error: ${task.exception?.message}")
            }
        }
    }
    
    Column(
        modifier = Modifier
            .padding(16.dp)
            .verticalScroll(scrollState),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Home Screen",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(Modifier.height(16.dp))

        // Navigation Buttons
        Card(
            modifier = Modifier.fillMaxWidth(),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "Navigation",
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp
                )
                
                Button(onClick = {
                    navController.navigate(Routes.Product.createRoute("101"))
                }) {
                    Text("Go to Product 101")
                }

                Button(onClick = {
                    navController.navigate(Routes.Profile.route)
                }) {
                    Text("Go to Profile")
                }

                Button(onClick = {
                    navController.navigate(Routes.Offer.route)
                }) {
                    Text("Go to Offer")
                }
            }
        }

        // Firebase Token Display
        Card(
            modifier = Modifier.fillMaxWidth(),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "FCM Token:",
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp
                )
                Text(
                    text = token,
                    fontSize = 12.sp
                )
                Button(
                    onClick = {
                        FirebaseMessaging.getInstance().token.addOnCompleteListener { task ->
                            if (task.isSuccessful) {
                                token = task.result ?: "Failed to get token"
                                Log.d("AppDeepLinks", "FCM Token: $token")
                            } else {
                                token = "Error: ${task.exception?.message}"
                            }
                        }
                    }
                ) {
                    Text("Refresh Token")
                }
            }
        }

        // Firebase Test Buttons
        Card(
            modifier = Modifier.fillMaxWidth(),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "Firebase Testing",
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp
                )
                
                Button(
                    onClick = {
                        throw RuntimeException("Test Crash - This is a deliberate crash for testing Crashlytics")
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.error
                    )
                ) {
                    Text("Test Crash")
                }
                
                Button(
                    onClick = {
                        try {
                            throw RuntimeException("Test Non-Fatal Error - This is a deliberate non-fatal error")
                        } catch (e: Exception) {
                            FirebaseCrashlytics.getInstance().recordException(e)
                        }
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.errorContainer
                    )
                ) {
                    Text("Test Non-Fatal Error")
                }
                
                Button(
                    onClick = {
                        val trace = FirebasePerformance.getInstance().newTrace("home_screen_trace")
                        trace.start()
                        
                        // Simulate some work
                        var result = 0
                        for (i in 1..1000000) {
                            result += i
                        }
                        
                        trace.putMetric("result", result.toLong())
                        trace.stop()
                        
                        performanceResult = "Performance trace completed. Result: $result"
                    }
                ) {
                    Text("Test Performance")
                }
                
                if (performanceResult.isNotEmpty()) {
                    Text(
                        text = performanceResult,
                        fontSize = 12.sp
                    )
                }
                
                Button(
                    onClick = {
                        val params = Bundle().apply {
                            putString("button_name", "analytics_test")
                            putLong("timestamp", System.currentTimeMillis())
                        }
                        FirebaseAnalytics.getInstance(context).logEvent("home_screen_button_click", params)
                    }
                ) {
                    Text("Test Analytics")
                }
                
                Button(
                    onClick = {
                        // Test network request for automatic performance monitoring
                        GlobalScope.launch(Dispatchers.IO) {
                            try {
                                val url = java.net.URL("https://jsonplaceholder.typicode.com/posts/1")
                                val connection = url.openConnection() as HttpURLConnection
                                connection.requestMethod = "GET"
                                connection.connectTimeout = 5000
                                connection.readTimeout = 5000
                                
                                val response = connection.inputStream.bufferedReader().readText()
                                Log.d("NetworkTest", "Response: $response")
                                connection.disconnect()
                            } catch (e: Exception) {
                                Log.e("NetworkTest", "Network request failed", e)
                            }
                        }
                    }
                ) {
                    Text("Test Network Request")
                }
            }
        }

        // Deep Links Test Section
        Card(
            modifier = Modifier.fillMaxWidth(),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "Deep Links Test",
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp
                )
                
                Text(
                    text = "Click these links to test deep linking:",
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                
                Button(
                    onClick = {
                        // Open deep link in browser
                        val intent = android.content.Intent(
                            android.content.Intent.ACTION_VIEW,
                            android.net.Uri.parse("https://appdeeplinks.com/home")
                        )
                        context.startActivity(intent)
                    }
                ) {
                    Text("Open Home Deep Link")
                }
                
                Button(
                    onClick = {
                        // Open deep link in browser
                        val intent = android.content.Intent(
                            android.content.Intent.ACTION_VIEW,
                            android.net.Uri.parse("https://appdeeplinks.com/product/101")
                        )
                        context.startActivity(intent)
                    }
                ) {
                    Text("Open Product Deep Link")
                }
                
                Button(
                    onClick = {
                        // Open deep link in browser
                        val intent = android.content.Intent(
                            android.content.Intent.ACTION_VIEW,
                            android.net.Uri.parse("https://appdeeplinks.com/profile")
                        )
                        context.startActivity(intent)
                    }
                ) {
                    Text("Open Profile Deep Link")
                }
                
                Button(
                    onClick = {
                        // Open deep link in browser
                        val intent = android.content.Intent(
                            android.content.Intent.ACTION_VIEW,
                            android.net.Uri.parse("https://appdeeplinks.com/offer")
                        )
                        context.startActivity(intent)
                    }
                ) {
                    Text("Open Offer Deep Link")
                }
                
                Spacer(Modifier.height(8.dp))
                
                // Deep Link Notification Test
                Button(
                    onClick = {
                        val notificationIntent = android.content.Intent(
                            android.content.Intent.ACTION_VIEW,
                            android.net.Uri.parse("https://appdeeplinks.com/product/101")
                        )
                        // Important: Make sure this explicitly targets your own package if you haven't verified the domain,
                        // otherwise it might prompt the disambiguation dialog when the notification is clicked!
                        notificationIntent.setPackage(context.packageName)
                        
                        val pendingIntent = android.app.PendingIntent.getActivity(
                            context,
                            0,
                            notificationIntent,
                            android.app.PendingIntent.FLAG_UPDATE_CURRENT or android.app.PendingIntent.FLAG_IMMUTABLE
                        )

                        val channelId = "deep_links_channel"
                        val notificationManager = context.getSystemService(android.content.Context.NOTIFICATION_SERVICE) as android.app.NotificationManager

                        // Create the NotificationChannel, required on Android O+
                        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
                            val channel = android.app.NotificationChannel(
                                channelId,
                                "Deep Links",
                                android.app.NotificationManager.IMPORTANCE_DEFAULT
                            )
                            notificationManager.createNotificationChannel(channel)
                        }

                        val notification = androidx.core.app.NotificationCompat.Builder(context, channelId)
                            .setSmallIcon(android.R.drawable.ic_dialog_info) // Default system icon
                            .setContentTitle("Amazing Offer on Product 101!")
                            .setContentText("Tap to navigate directly to the product screen")
                            .setPriority(androidx.core.app.NotificationCompat.PRIORITY_DEFAULT)
                            .setContentIntent(pendingIntent) // Attaching the Deep Link Intent
                            .setAutoCancel(true) // Dismiss when clicked
                            .build()

                        // Make sure your app has POST_NOTIFICATIONS permission on Android 13+
                        try {
                            notificationManager.notify(101, notification)
                        } catch (e: SecurityException) {
                            Log.e("AppDeepLinks", "Missing POST_NOTIFICATIONS permission", e)
                        }
                    }
                ) {
                    Text("Send Notification -> Product 101")
                }
            }
        }
    }
}
