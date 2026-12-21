package com.example.peca.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.SentimentDissatisfied
import androidx.compose.material.icons.rounded.SentimentNeutral
import androidx.compose.material.icons.rounded.SentimentSatisfied
import androidx.compose.material.icons.rounded.SentimentVerySatisfied
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.peca.ui.theme.PecaGreen
import com.example.peca.ui.theme.PecaTeal
import com.example.peca.ui.viewmodel.LogViewModel

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun LogScreen(
    viewModel: LogViewModel = viewModel()
) {
    val symptoms = listOf(
        "Cramps", "Headache", "Bloating", "Fatigue",
        "Backache", "Nausea", "Acne", "Cravings"
    )
    val moods: List<Pair<String, ImageVector>> = listOf(
        "Happy" to Icons.Rounded.SentimentVerySatisfied,
        "Calm" to Icons.Rounded.SentimentSatisfied,
        "Neutral" to Icons.Rounded.SentimentNeutral,
        "Irritable" to Icons.Rounded.SentimentDissatisfied
    )

    var selectedSymptoms by remember { mutableStateOf(setOf<String>()) }
    var selectedMood by remember { mutableStateOf("") }
    var notes by remember { mutableStateOf("") }
    var savedMessage by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(horizontal = 20.dp)
    ) {
        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Log Symptoms",
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = viewModel.today,
            fontSize = 13.sp,
            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.55f)
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Symptoms
        Text(
            text = "Symptoms",
            fontSize = 15.sp,
            fontWeight = FontWeight.SemiBold,
            color = MaterialTheme.colorScheme.onBackground
        )
        Spacer(modifier = Modifier.height(10.dp))

        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            symptoms.forEach { symptom ->
                val selected = symptom in selectedSymptoms
                FilterChip(
                    selected = selected,
                    onClick = {
                        selectedSymptoms = if (selected) {
                            selectedSymptoms - symptom
                        } else {
                            selectedSymptoms + symptom
                        }
                    },
                    label = { Text(symptom) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = PecaTeal.copy(alpha = 0.15f),
                        selectedLabelColor = PecaTeal
                    ),
                    leadingIcon = if (selected) {
                        {
                            Icon(
                                Icons.Rounded.Check,
                                contentDescription = null,
                                modifier = Modifier.size(FilterChipDefaults.IconSize),
                                tint = PecaTeal
                            )
                        }
                    } else null
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Mood
        Text(
            text = "Mood",
            fontSize = 15.sp,
            fontWeight = FontWeight.SemiBold,
            color = MaterialTheme.colorScheme.onBackground
        )
        Spacer(modifier = Modifier.height(10.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            moods.forEach { (moodName, icon) ->
                val selected = moodName == selectedMood
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier
                        .clip(RoundedCornerShape(12.dp))
                        .background(
                            if (selected) PecaGreen.copy(alpha = 0.2f)
                            else MaterialTheme.colorScheme.surface
                        )
                        .padding(vertical = 10.dp)
                        .width(72.dp)
                ) {
                    IconButton(
                        onClick = { selectedMood = moodName },
                        modifier = Modifier.size(40.dp)
                    ) {
                        Icon(
                            imageVector = icon,
                            contentDescription = moodName,
                            tint = if (selected) PecaGreen else MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
                        )
                    }
                    Text(
                        text = moodName,
                        fontSize = 11.sp,
                        color = if (selected) PecaGreen else MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Notes
        Text(
            text = "Notes",
            fontSize = 15.sp,
            fontWeight = FontWeight.SemiBold,
            color = MaterialTheme.colorScheme.onBackground
        )
        Spacer(modifier = Modifier.height(10.dp))

        OutlinedTextField(
            value = notes,
            onValueChange = { notes = it },
            modifier = Modifier
                .fillMaxWidth()
                .height(100.dp),
            placeholder = { Text("How are you feeling today?") },
            shape = RoundedCornerShape(14.dp)
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Save Button
        Button(
            onClick = {
                viewModel.save(selectedSymptoms, selectedMood, notes) {
                    savedMessage = true
                    selectedSymptoms = emptySet()
                    selectedMood = ""
                    notes = ""
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = PecaTeal,
                contentColor = androidx.compose.ui.graphics.Color.White
            ),
            enabled = selectedSymptoms.isNotEmpty() || selectedMood.isNotEmpty()
        ) {
            Text(
                text = "Save Record",
                fontSize = 15.sp,
                fontWeight = FontWeight.SemiBold
            )
        }

        if (savedMessage) {
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = "Saved! Your record is stored.",
                fontSize = 13.sp,
                color = PecaGreen,
                modifier = Modifier.fillMaxWidth()
            )
        }

        Spacer(modifier = Modifier.height(24.dp))
    }
}