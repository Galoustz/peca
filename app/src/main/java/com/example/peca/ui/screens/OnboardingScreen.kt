package com.example.peca.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.peca.data.OnboardingPreferences
import com.example.peca.ui.i18n.LocalStrings
import kotlinx.coroutines.launch

@Composable
fun OnboardingScreen(
    preferences: OnboardingPreferences,
    onGetStarted: () -> Unit
) {
    val scope = rememberCoroutineScope()
    val s = LocalStrings.current
    val bg = MaterialTheme.colorScheme.background
    val primary = MaterialTheme.colorScheme.primary
    val secondary = MaterialTheme.colorScheme.secondary
    val sub = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.55f)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(bg)
            .padding(horizontal = 28.dp, vertical = 32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "PECA",
            fontFamily = FontFamily.Serif,
            fontSize = 56.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 8.sp,
            color = primary
        )
        Spacer(Modifier.height(10.dp))
        Box(
            modifier = Modifier
                .width(60.dp)
                .height(3.dp)
                .clip(RoundedCornerShape(2.dp))
                .background(secondary)
        )
        Spacer(Modifier.height(36.dp))
        Text(
            text = s.welcome,
            fontSize = 26.sp,
            fontWeight = FontWeight.SemiBold,
            color = primary
        )
        Spacer(Modifier.height(14.dp))
        Text(
            text = s.welcomeDesc,
            fontSize = 15.sp,
            color = sub,
            textAlign = TextAlign.Center,
            lineHeight = 22.sp,
            modifier = Modifier.padding(horizontal = 8.dp)
        )
        Spacer(Modifier.height(56.dp))
        Button(
            onClick = {
                scope.launch {
                    preferences.setOnboardingCompleted()
                    onGetStarted()
                }
            },
            modifier = Modifier.fillMaxWidth().height(56.dp),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = primary,
                contentColor = Color.White
            )
        ) {
            Text(
                text = s.getStarted,
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold
            )
        }
        Spacer(Modifier.height(16.dp))
        Text(
            text = s.privacyNote,
            fontSize = 11.sp,
            color = sub,
            textAlign = TextAlign.Center
        )
    }
}