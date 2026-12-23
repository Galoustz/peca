package com.example.peca.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.peca.ui.i18n.LocalStrings
import com.example.peca.ui.viewmodel.ProfileViewModel

@Composable
fun ProfileScreen(viewModel: ProfileViewModel = viewModel()) {
    val state by viewModel.uiState.collectAsState()
    val s = LocalStrings.current
    val primary = MaterialTheme.colorScheme.primary
    val onBg = MaterialTheme.colorScheme.onBackground
    val sub = onBg.copy(alpha = 0.55f)
    val cardBg = MaterialTheme.colorScheme.surfaceVariant

    var showEdit by remember { mutableStateOf(false) }
    var showLogout by remember { mutableStateOf(false) }
    var showAbout by remember { mutableStateOf(false) }
    var showPrivacy by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState())
    ) {
        // HEADER
        Surface(color = primary, modifier = Modifier.fillMaxWidth()) {
            Box(
                modifier = Modifier.fillMaxWidth().padding(vertical = 18.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "PECA",
                    fontFamily = FontFamily.Serif,
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 6.sp,
                    color = Color.White
                )
            }
        }

        Spacer(Modifier.height(28.dp))

        // AVATAR + NAME
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .size(84.dp)
                    .clip(CircleShape)
                    .background(primary.copy(alpha = 0.12f)),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = state.userName.firstOrNull()?.uppercase() ?: "P",
                    fontSize = 34.sp,
                    fontWeight = FontWeight.Bold,
                    color = primary
                )
            }
            Spacer(Modifier.height(14.dp))
            Text(
                text = state.userName,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = primary
            )
            Spacer(Modifier.height(4.dp))
            Text(
                text = s.dayOfCycleSubtitle.format(state.dayOfCycle),
                fontSize = 13.sp,
                color = sub
            )
        }

        Spacer(Modifier.height(28.dp))

        // STATS CARD
        Surface(
            color = cardBg,
            shape = RoundedCornerShape(20.dp),
            modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth().padding(vertical = 20.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                StatBlock(s.dayLabel, "${state.dayOfCycle}", primary, sub)
                Box(
                    modifier = Modifier
                        .width(1.dp).height(36.dp)
                        .background(primary.copy(alpha = 0.12f))
                )
                StatBlock(s.cycleLabel, "${state.cycleLength}", primary, sub)
                Box(
                    modifier = Modifier
                        .width(1.dp).height(36.dp)
                        .background(primary.copy(alpha = 0.12f))
                )
                StatBlock(s.nextLabel, "${state.daysUntilNext}d", primary, sub)
            }
        }

        Spacer(Modifier.height(24.dp))

        // SETTINGS
        Text(
            text = s.settingsLabel,
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            color = sub,
            letterSpacing = 1.sp,
            modifier = Modifier.padding(horizontal = 24.dp)
        )
        Spacer(Modifier.height(10.dp))

        Surface(
            color = cardBg,
            shape = RoundedCornerShape(18.dp),
            modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp)
        ) {
            Column(modifier = Modifier.padding(4.dp)) {
                // Edit Details
                SettingsRow(
                    title = s.editDetails,
                    subtitle = s.editDetailsDesc,
                    trailing = s.edit,
                    onClick = { showEdit = true },
                    primary = primary, onBg = onBg, sub = sub
                )

                HorizontalDivider(
                    modifier = Modifier.padding(horizontal = 14.dp),
                    color = primary.copy(alpha = 0.1f)
                )

                // Dark Mode
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 14.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(text = s.darkMode, fontSize = 14.sp, fontWeight = FontWeight.Medium, color = onBg)
                        Text(text = s.darkModeDesc, fontSize = 11.sp, color = sub)
                    }
                    Switch(
                        checked = state.darkMode,
                        onCheckedChange = { viewModel.setDarkMode(it) },
                        colors = SwitchDefaults.colors(
                            checkedThumbColor = Color.White,
                            checkedTrackColor = primary,
                            uncheckedThumbColor = Color.White,
                            uncheckedTrackColor = primary.copy(alpha = 0.3f)
                        )
                    )
                }

                HorizontalDivider(
                    modifier = Modifier.padding(horizontal = 14.dp),
                    color = primary.copy(alpha = 0.1f)
                )

                // Reminder
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 14.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(text = s.reminder, fontSize = 14.sp, fontWeight = FontWeight.Medium, color = onBg)
                        Text(text = s.reminderDesc, fontSize = 11.sp, color = sub)
                    }
                    Switch(
                        checked = state.reminderEnabled,
                        onCheckedChange = { viewModel.setReminderEnabled(it) },
                        colors = SwitchDefaults.colors(
                            checkedThumbColor = Color.White,
                            checkedTrackColor = primary,
                            uncheckedThumbColor = Color.White,
                            uncheckedTrackColor = primary.copy(alpha = 0.3f)
                        )
                    )
                }

                HorizontalDivider(
                    modifier = Modifier.padding(horizontal = 14.dp),
                    color = primary.copy(alpha = 0.1f)
                )

                // Language
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 14.dp, vertical = 12.dp)
                ) {
                    Text(text = s.language, fontSize = 14.sp, fontWeight = FontWeight.Medium, color = onBg)
                    Text(text = s.languageDesc, fontSize = 11.sp, color = sub)
                    Spacer(Modifier.height(10.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        LanguageChip(
                            modifier = Modifier.weight(1f),
                            label = s.english,
                            selected = state.language == "en",
                            primary = primary,
                            onBg = onBg
                        ) { viewModel.setLanguage("en") }
                        LanguageChip(
                            modifier = Modifier.weight(1f),
                            label = s.kiswahili,
                            selected = state.language == "sw",
                            primary = primary,
                            onBg = onBg
                        ) { viewModel.setLanguage("sw") }
                    }
                }

                HorizontalDivider(
                    modifier = Modifier.padding(horizontal = 14.dp),
                    color = primary.copy(alpha = 0.1f)
                )

                // About
                SettingsRow(
                    title = s.about,
                    subtitle = s.aboutDesc,
                    trailing = "›",
                    onClick = { showAbout = true },
                    primary = primary, onBg = onBg, sub = sub
                )

                HorizontalDivider(
                    modifier = Modifier.padding(horizontal = 14.dp),
                    color = primary.copy(alpha = 0.1f)
                )

                // Privacy
                SettingsRow(
                    title = s.privacyTitle,
                    subtitle = "",
                    trailing = "›",
                    onClick = { showPrivacy = true },
                    primary = primary, onBg = onBg, sub = sub
                )
            }
        }

        Spacer(Modifier.height(20.dp))

        // LOGOUT
        Surface(
            color = Color(0xFFFFEBEE),
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp)
                .clip(RoundedCornerShape(16.dp))
                .clickable { showLogout = true }
        ) {
            Box(
                modifier = Modifier.fillMaxWidth().padding(vertical = 14.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = s.logout,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color(0xFFC62828)
                )
            }
        }

        Spacer(Modifier.height(32.dp))
    }

    // EDIT DETAILS DIALOG
    if (showEdit) {
        EditDetailsDialog(
            initialName = state.userName,
            initialCycleLength = state.cycleLength,
            initialDaysSince = state.daysSinceLastPeriod,
            onDismiss = { showEdit = false },
            onSave = { name, cycle, days ->
                viewModel.updateDetails(name, cycle, days)
                showEdit = false
            }
        )
    }

    // LOGOUT CONFIRM DIALOG
    if (showLogout) {
        AlertDialog(
            onDismissRequest = { showLogout = false },
            containerColor = MaterialTheme.colorScheme.surface,
            title = {
                Text(text = s.logout, fontWeight = FontWeight.Bold, color = onBg)
            },
            text = {
                Text(text = s.logoutConfirm, color = sub)
            },
            confirmButton = {
                TextButton(onClick = {
                    viewModel.logout()
                    showLogout = false
                }) {
                    Text(text = s.logout, color = Color(0xFFC62828), fontWeight = FontWeight.SemiBold)
                }
            },
            dismissButton = {
                TextButton(onClick = { showLogout = false }) {
                    Text(text = s.cancel, color = primary)
                }
            }
        )
    }

    // ABOUT DIALOG
    if (showAbout) {
        TextInfoDialog(
            title = s.aboutTitle,
            body = s.aboutBody,
            closeLabel = s.close,
            onDismiss = { showAbout = false }
        )
    }

    // PRIVACY DIALOG
    if (showPrivacy) {
        TextInfoDialog(
            title = s.privacyTitle,
            body = s.privacyBody,
            closeLabel = s.close,
            onDismiss = { showPrivacy = false }
        )
    }
}

@Composable
private fun SettingsRow(
    title: String,
    subtitle: String,
    trailing: String,
    onClick: () -> Unit,
    primary: Color,
    onBg: Color,
    sub: Color
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .clickable(onClick = onClick)
            .padding(horizontal = 14.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(text = title, fontSize = 14.sp, fontWeight = FontWeight.Medium, color = onBg)
            if (subtitle.isNotBlank()) {
                Text(text = subtitle, fontSize = 11.sp, color = sub)
            }
        }
        Text(
            text = trailing,
            fontSize = 13.sp,
            fontWeight = FontWeight.SemiBold,
            color = primary
        )
    }
}

@Composable
private fun TextInfoDialog(
    title: String,
    body: String,
    closeLabel: String,
    onDismiss: () -> Unit
) {
    val primary = MaterialTheme.colorScheme.primary
    val onBg = MaterialTheme.colorScheme.onBackground

    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = MaterialTheme.colorScheme.surface,
        title = {
            Text(text = title, fontWeight = FontWeight.Bold, color = primary)
        },
        text = {
            Column(
                modifier = Modifier
                    .heightIn(max = 400.dp)
                    .verticalScroll(rememberScrollState())
            ) {
                Text(
                    text = body,
                    fontSize = 13.sp,
                    color = onBg,
                    lineHeight = 19.sp
                )
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) {
                Text(
                    text = closeLabel,
                    fontWeight = FontWeight.SemiBold,
                    color = primary
                )
            }
        }
    )
}

@Composable
private fun StatBlock(label: String, value: String, primary: Color, sub: Color) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = label,
            fontSize = 9.sp,
            fontWeight = FontWeight.Bold,
            color = sub,
            letterSpacing = 0.8.sp
        )
        Spacer(Modifier.height(6.dp))
        Text(
            text = value,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = primary
        )
    }
}

@Composable
private fun EditDetailsDialog(
    initialName: String,
    initialCycleLength: Int,
    initialDaysSince: Int,
    onDismiss: () -> Unit,
    onSave: (String, Int, Int) -> Unit
) {
    val s = LocalStrings.current
    val primary = MaterialTheme.colorScheme.primary
    var name by remember { mutableStateOf(initialName) }
    var cycle by remember { mutableStateOf(initialCycleLength.toString()) }
    var days by remember { mutableStateOf(initialDaysSince.toString()) }
    val cycleVal = cycle.toIntOrNull()
    val daysVal = days.toIntOrNull()
    val valid = name.isNotBlank() &&
            cycleVal != null && cycleVal in 21..45 &&
            daysVal != null && daysVal in 0..60

    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = MaterialTheme.colorScheme.surface,
        title = {
            Text(text = s.editDetailsTitle, fontWeight = FontWeight.Bold, color = primary)
        },
        text = {
            Column {
                DialogField(s.yourName, name, { name = it }, s.yourNamePlaceholder)
                Spacer(Modifier.height(12.dp))
                DialogField(
                    s.cycleLength, cycle,
                    { if (it.length <= 2) cycle = it.filter { c -> c.isDigit() } },
                    "28", KeyboardType.Number
                )
                Spacer(Modifier.height(12.dp))
                DialogField(
                    s.daysSinceLastPeriod, days,
                    { if (it.length <= 2) days = it.filter { c -> c.isDigit() } },
                    "0", KeyboardType.Number
                )
            }
        },
        confirmButton = {
            TextButton(
                onClick = { if (valid) onSave(name.trim(), cycleVal!!, daysVal!!) },
                enabled = valid
            ) {
                Text(
                    text = s.save,
                    fontWeight = FontWeight.SemiBold,
                    color = if (valid) primary else primary.copy(alpha = 0.35f)
                )
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(
                    text = s.cancel,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f)
                )
            }
        }
    )
}

@Composable
private fun DialogField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    keyboardType: KeyboardType = KeyboardType.Text
) {
    Column {
        Text(
            text = label,
            fontSize = 12.sp,
            fontWeight = FontWeight.SemiBold,
            color = MaterialTheme.colorScheme.primary
        )
        Spacer(Modifier.height(6.dp))
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            placeholder = { Text(placeholder, fontSize = 13.sp) },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            singleLine = true,
            textStyle = androidx.compose.ui.text.TextStyle(
                fontSize = 15.sp,
                color = MaterialTheme.colorScheme.onBackground
            ),
            keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = MaterialTheme.colorScheme.primary,
                unfocusedBorderColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.3f),
                cursorColor = MaterialTheme.colorScheme.primary
            )
        )
    }
}

@Composable
private fun LanguageChip(
    modifier: Modifier = Modifier,
    label: String,
    selected: Boolean,
    primary: Color,
    onBg: Color,
    onClick: () -> Unit
) {
    Surface(
        onClick = onClick,
        color = if (selected) primary else primary.copy(alpha = 0.08f),
        shape = RoundedCornerShape(10.dp),
        modifier = modifier.height(42.dp)
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = label,
                fontSize = 13.sp,
                fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal,
                color = if (selected) Color.White else onBg
            )
        }
    }
}