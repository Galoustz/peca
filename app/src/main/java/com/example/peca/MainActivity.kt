package com.example.peca

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.example.peca.data.OnboardingPreferences
import com.example.peca.notifications.ReminderScheduler
import com.example.peca.ui.i18n.LocalStrings
import com.example.peca.ui.i18n.englishStrings
import com.example.peca.ui.i18n.swahiliStrings
import com.example.peca.ui.navigation.PecaNavGraph
import com.example.peca.ui.screens.OnboardingScreen
import com.example.peca.ui.screens.SignupScreen
import com.example.peca.ui.screens.SplashScreen
import com.example.peca.ui.theme.PecaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)

        // Schedule the daily period reminder worker
        ReminderScheduler.schedule(applicationContext)

        setContent {
            val preferences = remember { OnboardingPreferences(applicationContext) }

            val onboardingDone by preferences.onboardingCompleted.collectAsState(initial = null)
            val signupDone by preferences.signupCompleted.collectAsState(initial = null)
            val darkMode by preferences.darkMode.collectAsState(initial = false)
            val language by preferences.language.collectAsState(initial = "en")

            val strings = remember(language) {
                if (language == "sw") swahiliStrings else englishStrings
            }

            var splashDone by remember { mutableStateOf(false) }
            val onboarding = onboardingDone
            val signup = signupDone

            PecaTheme(darkTheme = darkMode) {
                CompositionLocalProvider(LocalStrings provides strings) {
                    Surface(
                        modifier = Modifier.fillMaxSize(),
                        color = MaterialTheme.colorScheme.background
                    ) {
                        if (!splashDone) {
                            SplashScreen(onFinished = { splashDone = true })
                        } else {
                            when {
                                onboarding == null || signup == null -> {
                                    Box(
                                        modifier = Modifier.fillMaxSize(),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        CircularProgressIndicator()
                                    }
                                }
                                onboarding == false -> {
                                    OnboardingScreen(
                                        preferences = preferences,
                                        onGetStarted = {}
                                    )
                                }
                                signup == false -> {
                                    SignupScreen(
                                        preferences = preferences,
                                        onSignupComplete = {}
                                    )
                                }
                                else -> PecaNavGraph()
                            }
                        }
                    }
                }
            }
        }
    }
}