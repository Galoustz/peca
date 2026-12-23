package com.example.peca.ui.screens

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(onFinished: () -> Unit) {

    var started by remember { mutableStateOf(false) }

    val alpha by animateFloatAsState(
        targetValue = if (started) 1f else 0f,
        animationSpec = tween(durationMillis = 700),
        label = "splash_alpha"
    )
    val scale by animateFloatAsState(
        targetValue = if (started) 1f else 0.85f,
        animationSpec = tween(durationMillis = 700),
        label = "splash_scale"
    )
    val lineWidth by animateFloatAsState(
        targetValue = if (started) 70f else 0f,
        animationSpec = tween(durationMillis = 800, delayMillis = 250),
        label = "splash_line"
    )

    LaunchedEffect(Unit) {
        started = true
        delay(1600)
        onFinished()
    }

    val primary = MaterialTheme.colorScheme.primary
    val secondary = MaterialTheme.colorScheme.secondary

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .alpha(alpha)
                .scale(scale)
        ) {
            Text(
                text = "PECA",
                fontFamily = FontFamily.Serif,
                fontSize = 64.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 8.sp,
                color = primary
            )
            Spacer(Modifier.height(12.dp))
            Box(
                modifier = Modifier
                    .width(lineWidth.dp)
                    .height(4.dp)
                    .clip(RoundedCornerShape(2.dp))
                    .background(secondary)
            )
            Spacer(Modifier.height(20.dp))
            Text(
                text = "Period Care",
                fontSize = 13.sp,
                letterSpacing = 4.sp,
                color = primary.copy(alpha = 0.55f),
                fontWeight = FontWeight.Medium
            )
        }
    }
}