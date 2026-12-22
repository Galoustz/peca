package com.example.peca.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.peca.data.OnboardingPreferences
import com.example.peca.data.PecaDatabase
import com.example.peca.data.UserCycle
import com.example.peca.notifications.ReminderScheduler
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId
import java.time.temporal.ChronoUnit

data class ProfileUiState(
    val userName: String = "",
    val cycleLength: Int = 28,
    val dayOfCycle: Int = 1,
    val daysUntilNext: Int = 28,
    val daysSinceLastPeriod: Int = 0,
    val darkMode: Boolean = false,
    val language: String = "en",
    val reminderEnabled: Boolean = true,
    val isLoading: Boolean = true
)

class ProfileViewModel(application: Application) : AndroidViewModel(application) {

    private val db = PecaDatabase.getInstance(application)
    private val prefs = OnboardingPreferences(application)

    val uiState: StateFlow<ProfileUiState> = combine(
        db.userCycleDao().getLatestCycle(),
        prefs.userName,
        prefs.darkMode,
        prefs.language,
        prefs.reminderEnabled
    ) { cycle, name, darkMode, lang, reminder ->
        val effective = cycle ?: defaultCycle()
        val today = LocalDate.now()
        val start = effective.startDate.toLocalDate()
        val rawDaysSince = ChronoUnit.DAYS.between(start, today).toInt().coerceAtLeast(0)
        val dayOfCycle = (rawDaysSince + 1).coerceIn(1, effective.cycleLength)
        val nextPeriod = start.plusDays(effective.cycleLength.toLong())
        val daysUntilNext = ChronoUnit.DAYS.between(today, nextPeriod).toInt().coerceAtLeast(0)

        ProfileUiState(
            userName = name.ifBlank { "Friend" },
            cycleLength = effective.cycleLength,
            dayOfCycle = dayOfCycle,
            daysUntilNext = daysUntilNext,
            daysSinceLastPeriod = rawDaysSince,
            darkMode = darkMode,
            language = lang,
            reminderEnabled = reminder,
            isLoading = false
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = ProfileUiState()
    )

    fun setDarkMode(enabled: Boolean) {
        viewModelScope.launch { prefs.setDarkMode(enabled) }
    }

    fun setLanguage(lang: String) {
        viewModelScope.launch { prefs.setLanguage(lang) }
    }

    fun setReminderEnabled(enabled: Boolean) {
        viewModelScope.launch {
            prefs.setReminderEnabled(enabled)
            val app = getApplication<Application>()
            if (enabled) ReminderScheduler.schedule(app)
            else ReminderScheduler.cancel(app)
        }
    }

    fun updateDetails(name: String, cycleLength: Int, daysSince: Int) {
        viewModelScope.launch {
            prefs.updateName(name)
            db.userCycleDao().deleteAll()
            val startDate = LocalDate.now()
                .minusDays(daysSince.toLong())
                .atStartOfDay(ZoneId.systemDefault())
                .toInstant().toEpochMilli()
            db.userCycleDao().insert(
                UserCycle(startDate = startDate, cycleLength = cycleLength)
            )
        }
    }

    fun logout() {
        viewModelScope.launch {
            db.userCycleDao().deleteAll()
            db.symptomLogDao().deleteAll()
            db.wellnessTipDao().deleteAll()
            prefs.clearAll()
        }
    }

    private fun defaultCycle(): UserCycle {
        val fiveDaysAgo = LocalDate.now().minusDays(5)
            .atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli()
        return UserCycle(startDate = fiveDaysAgo, cycleLength = 28)
    }

    private fun Long.toLocalDate(): LocalDate =
        Instant.ofEpochMilli(this).atZone(ZoneId.systemDefault()).toLocalDate()
}