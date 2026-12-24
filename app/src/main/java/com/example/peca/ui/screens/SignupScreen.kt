package com.example.peca.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.peca.data.OnboardingPreferences
import com.example.peca.ui.i18n.LocalStrings
import com.example.peca.ui.viewmodel.SignupViewModel
import kotlinx.coroutines.launch

@Composable
fun SignupScreen(
    preferences: OnboardingPreferences,
    onSignupComplete: () -> Unit,
    viewModel: SignupViewModel = viewModel()
) {
    val scope = rememberCoroutineScope()
    val s = LocalStrings.current

    var name by remember { mutableStateOf("") }
    var cycleLength by remember { mutableStateOf("28") }
    var daysSince by remember { mutableStateOf("0") }

    val cycleVal = cycleLength.toIntOrNull()
    val daysVal = daysSince.toIntOrNull()
    val isValid = name.isNotBlank() &&
            cycleVal != null && cycleVal in 21..45 &&
            daysVal != null && daysVal in 0..60

    val bg = MaterialTheme.colorScheme.background
    val onBg = MaterialTheme.colorScheme.onBackground
    val subText = onBg.copy(alpha = 0.55f)
    val primary = MaterialTheme.colorScheme.primary
    val fieldBg = MaterialTheme.colorScheme.surfaceVariant

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(bg)
            .imePadding()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp, vertical = 32.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.height(16.dp))
        Text(
            text = "PECA",
            fontFamily = FontFamily.Serif,
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 6.sp,
            color = primary
        )
        Spacer(Modifier.height(32.dp))
        Text(
            text = s.signupTitle,
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = primary,
            textAlign = TextAlign.Center
        )
        Spacer(Modifier.height(6.dp))
        Text(
            text = s.signupSubtitle,
            fontSize = 13.sp,
            color = subText,
            textAlign = TextAlign.Center
        )
        Spacer(Modifier.height(32.dp))

        SignupField(
            label = s.yourName,
            value = name,
            onValueChange = { name = it },
            placeholder = s.yourNamePlaceholder,
            bg = fieldBg, onBg = onBg, primary = primary, subText = subText
        )
        Spacer(Modifier.height(18.dp))

        SignupField(
            label = s.cycleLength,
            value = cycleLength,
            onValueChange = { if (it.length <= 2) cycleLength = it.filter { c -> c.isDigit() } },
            placeholder = "28",
            bg = fieldBg, onBg = onBg, primary = primary, subText = subText,
            keyboardType = KeyboardType.Number,
            helper = s.cycleLengthHelper
        )
        Spacer(Modifier.height(18.dp))

        SignupField(
            label = s.daysSinceLastPeriod,
            value = daysSince,
            onValueChange = { if (it.length <= 2) daysSince = it.filter { c -> c.isDigit() } },
            placeholder = "0",
            bg = fieldBg, onBg = onBg, primary = primary, subText = subText,
            keyboardType = KeyboardType.Number,
            helper = s.daysSinceHelper
        )
        Spacer(Modifier.height(32.dp))

        Button(
            onClick = {
                if (!isValid) return@Button
                scope.launch {
                    viewModel.save(cycleVal!!, daysVal!!) {
                        preferences.setSignupCompleted(name.trim())
                        onSignupComplete()
                    }
                }
            },
            modifier = Modifier.fillMaxWidth().height(56.dp),
            shape = RoundedCornerShape(16.dp),
            enabled = isValid,
            colors = ButtonDefaults.buttonColors(
                containerColor = primary,
                contentColor = Color.White,
                disabledContainerColor = primary.copy(alpha = 0.35f),
                disabledContentColor = Color.White.copy(alpha = 0.7f)
            )
        ) {
            Text(text = s.continueBtn, fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
        }
        Spacer(Modifier.height(16.dp))
    }
}

@Composable
private fun SignupField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    bg: Color,
    onBg: Color,
    primary: Color,
    subText: Color,
    keyboardType: KeyboardType = KeyboardType.Text,
    helper: String? = null
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(text = label, fontSize = 13.sp, fontWeight = FontWeight.SemiBold, color = primary)
        Spacer(Modifier.height(8.dp))
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(14.dp),
            singleLine = true,
            textStyle = androidx.compose.ui.text.TextStyle(
                fontSize = 16.sp, color = onBg, fontWeight = FontWeight.Medium
            ),
            placeholder = { Text(text = placeholder, fontSize = 15.sp, color = subText) },
            keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = primary,
                unfocusedBorderColor = primary.copy(alpha = 0.25f),
                focusedContainerColor = bg,
                unfocusedContainerColor = bg,
                cursorColor = primary,
                focusedTextColor = onBg,
                unfocusedTextColor = onBg
            )
        )
        if (helper != null) {
            Spacer(Modifier.height(6.dp))
            Text(text = helper, fontSize = 11.sp, color = subText)
        }
    }
}