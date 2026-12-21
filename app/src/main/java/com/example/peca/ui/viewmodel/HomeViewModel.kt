package com.example.peca.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.peca.data.OnboardingPreferences
import com.example.peca.data.PecaDatabase
import com.example.peca.data.UserCycle
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId
import java.time.temporal.ChronoUnit

enum class CyclePhase { Menstrual, Follicular, Ovulation, Luteal }

data class HomeUiState(
    val userName: String = "",
    val dayOfCycle: Int = 1,
    val cycleLength: Int = 28,
    val daysUntilNext: Int = 28,
    val nextPeriodDate: LocalDate = LocalDate.now().plusDays(28),
    val periodStartDate: LocalDate = LocalDate.now().minusDays(5),
    val phase: CyclePhase = CyclePhase.Menstrual,
    val isLoading: Boolean = true
)

class HomeViewModel(application: Application) : AndroidViewModel(application) {

    private val db = PecaDatabase.getInstance(application)
    private val prefs = OnboardingPreferences(application)

    val uiState: StateFlow<HomeUiState> = combine(
        db.userCycleDao().getLatestCycle(),
        prefs.userName
    ) { cycle, name ->
        val effective = cycle ?: defaultCycle()
        val today = LocalDate.now()
        val start = effective.startDate.toLocalDate()
        val dayOfCycle = (ChronoUnit.DAYS.between(start, today).toInt() + 1)
            .coerceIn(1, effective.cycleLength)
        val nextPeriod = start.plusDays(effective.cycleLength.toLong())
        val daysUntilNext = ChronoUnit.DAYS.between(today, nextPeriod).toInt()
            .coerceAtLeast(0)

        HomeUiState(
            userName = name,
            dayOfCycle = dayOfCycle,
            cycleLength = effective.cycleLength,
            daysUntilNext = daysUntilNext,
            nextPeriodDate = nextPeriod,
            periodStartDate = start,
            phase = phaseFor(dayOfCycle),
            isLoading = false
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = HomeUiState()
    )

    private fun phaseFor(day: Int): CyclePhase = when (day) {
        in 1..5 -> CyclePhase.Menstrual
        in 6..13 -> CyclePhase.Follicular
        in 14..16 -> CyclePhase.Ovulation
        else -> CyclePhase.Luteal
    }

    private fun defaultCycle(): UserCycle {
        val fiveDaysAgo = LocalDate.now().minusDays(5)
            .atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli()
        return UserCycle(startDate = fiveDaysAgo, cycleLength = 28)
    }

    private fun Long.toLocalDate(): LocalDate =
        Instant.ofEpochMilli(this).atZone(ZoneId.systemDefault()).toLocalDate()
}