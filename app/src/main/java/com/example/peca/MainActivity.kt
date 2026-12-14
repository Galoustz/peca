package com.example.peca

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.example.peca.data.OnboardingPreferences
import com.example.peca.ui.screens.OnboardingScreen
import com.example.peca.ui.theme.PecaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PecaTheme {
                val preferences = remember { OnboardingPreferences(applicationContext) }
                val completed by preferences.onboardingCompleted.collectAsState(initial = null)

                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    when (completed) {
                        null -> {
                            Box(
                                modifier = Modifier.fillMaxSize(),
                                contentAlignment = Alignment.Center
                            ) {
                                CircularProgressIndicator()
                            }
                        }
                        true -> {
                            Box(
                                modifier = Modifier.fillMaxSize(),
                                contentAlignment = Alignment.Center
                            ) {
                                Text("Home Screen")
                            }
                        }
                        false -> {
                            OnboardingScreen(
                                preferences = preferences,
                                onGetStarted = {
                                    // Baadaye: navigation kwenda Home
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}