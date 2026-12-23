package com.example.peca.domain

import java.time.LocalDate
import java.time.temporal.ChronoUnit

enum class CyclePhase { Menstrual, Follicular, Ovulation, Luteal }

enum class DayCategory { Period, Fertile, Safe }

/**
 * Pure logic for cycle calculations.
 * Extracted from ViewModel/UI so it can be unit tested without Android.
 */
object CycleLogic {

    /**
     * Determines the phase for a given day of the cycle (1-indexed).
     *  1-5   → Menstrual
     *  6-13  → Follicular
     *  14-16 → Ovulation
     *  17+   → Luteal
     */
    fun phaseFor(dayOfCycle: Int): CyclePhase = when (dayOfCycle) {
        in 1..5 -> CyclePhase.Menstrual
        in 6..13 -> CyclePhase.Follicular
        in 14..16 -> CyclePhase.Ovulation
        else -> CyclePhase.Luteal
    }

    /**
     * Determines whether a date falls in the period, fertile, or safe window.
     * Wraps around across multiple cycles (handles dates in the future or past).
     */
    fun categoryFor(date: LocalDate, periodStart: LocalDate, cycleLength: Int): DayCategory {
        val daysSince = ChronoUnit.DAYS.between(periodStart, date).toInt()
        val dayInCycle = ((daysSince % cycleLength) + cycleLength) % cycleLength
        return when {
            dayInCycle in 0..4 -> DayCategory.Period
            dayInCycle in 8..14 -> DayCategory.Fertile
            else -> DayCategory.Safe
        }
    }
}