package com.example.peca.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.peca.R
import com.example.peca.data.OnboardingPreferences
import com.example.peca.ui.theme.PecaGreen
import com.example.peca.ui.theme.PecaTeal
import kotlinx.coroutines.launch

@Composable
fun OnboardingScreen(
    preferences: OnboardingPreferences,
    onGetStarted: () -> Unit
) {
    val scope = rememberCoroutineScope()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Logo ndani ya box jeupe (ili ionekane vizuri kwenye dark mode pia)
        Box(
            modifier = Modifier
                .clip(RoundedCornerShape(24.dp))
                .background(androidx.compose.ui.graphics.Color.White)
                .padding(24.dp)
        ) {
            Image(
                painter = painterResource(id = R.drawable.peca_logo),
                contentDescription = "PECA Logo",
                modifier = Modifier
                    .width(220.dp)
                    .height(120.dp)
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = stringResource(R.string.onboarding_subtitle),
            fontSize = 16.sp,
            textAlign = TextAlign.Center,
            color = MaterialTheme.colorScheme.onBackground
        )

        Spacer(modifier = Modifier.height(48.dp))

        Button(
            onClick = {
                scope.launch {
                    preferences.setOnboardingCompleted()
                    onGetStarted()
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = PecaTeal,
                contentColor = androidx.compose.ui.graphics.Color.White
            )
        ) {
            Text(
                text = stringResource(R.string.get_started),
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Mstari wa mapambo kwa rangi ya kijani
        Box(
            modifier = Modifier
                .width(60.dp)
                .height(4.dp)
                .clip(RoundedCornerShape(2.dp))
                .background(PecaGreen)
        )
    }
}