package com.example.peca.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.peca.data.PecaDatabase
import com.example.peca.data.UserCycle
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.ZoneId

class SignupViewModel(application: Application) : AndroidViewModel(application) {

    private val db = PecaDatabase.getInstance(application)

    fun save(cycleLength: Int, daysSinceLast: Int, onDone: suspend () -> Unit) {
        viewModelScope.launch {
            val startDate = LocalDate.now()
                .minusDays(daysSinceLast.toLong())
                .atStartOfDay(ZoneId.systemDefault())
                .toInstant()
                .toEpochMilli()
            db.userCycleDao().insert(
                UserCycle(startDate = startDate, cycleLength = cycleLength)
            )
            onDone()
        }
    }
}