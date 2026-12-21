package com.example.peca.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.peca.data.PecaDatabase
import com.example.peca.data.SymptomLog
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.time.LocalDate

class LogViewModel(application: Application) : AndroidViewModel(application) {

    private val db = PecaDatabase.getInstance(application)

    val today = LocalDate.now().toString()

    val logs: StateFlow<List<SymptomLog>> = db.symptomLogDao()
        .getAll()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun save(symptoms: Set<String>, mood: String, notes: String, onDone: () -> Unit) {
        viewModelScope.launch {
            db.symptomLogDao().insert(
                SymptomLog(
                    date = today,
                    symptoms = symptoms.joinToString(","),
                    mood = mood,
                    notes = notes
                )
            )
            onDone()
        }
    }
}