package com.example.peca

import com.example.peca.domain.CycleLogic
import com.example.peca.domain.CyclePhase
import com.example.peca.domain.DayCategory
import org.junit.Assert.assertEquals
import org.junit.Test
import java.time.LocalDate

class CycleLogicTest {

    // === Phase tests ===

    @Test
    fun phaseFor_returnsMenstrual_forDays1to5() {
        assertEquals(CyclePhase.Menstrual, CycleLogic.phaseFor(1))
        assertEquals(CyclePhase.Menstrual, CycleLogic.phaseFor(3))
        assertEquals(CyclePhase.Menstrual, CycleLogic.phaseFor(5))
    }

    @Test
    fun phaseFor_returnsFollicular_forDays6to13() {
        assertEquals(CyclePhase.Follicular, CycleLogic.phaseFor(6))
        assertEquals(CyclePhase.Follicular, CycleLogic.phaseFor(10))
        assertEquals(CyclePhase.Follicular, CycleLogic.phaseFor(13))
    }

    @Test
    fun phaseFor_returnsOvulation_forDays14to16() {
        assertEquals(CyclePhase.Ovulation, CycleLogic.phaseFor(14))
        assertEquals(CyclePhase.Ovulation, CycleLogic.phaseFor(15))
        assertEquals(CyclePhase.Ovulation, CycleLogic.phaseFor(16))
    }

    @Test
    fun phaseFor_returnsLuteal_forDays17plus() {
        assertEquals(CyclePhase.Luteal, CycleLogic.phaseFor(17))
        assertEquals(CyclePhase.Luteal, CycleLogic.phaseFor(22))
        assertEquals(CyclePhase.Luteal, CycleLogic.phaseFor(28))
    }

    // === Category tests ===

    @Test
    fun categoryFor_returnsPeriod_forDays0to4OfCycle() {
        val start = LocalDate.of(2026, 12, 1)
        assertEquals(DayCategory.Period, CycleLogic.categoryFor(start, start, 28))
        assertEquals(DayCategory.Period, CycleLogic.categoryFor(start.plusDays(2), start, 28))
        assertEquals(DayCategory.Period, CycleLogic.categoryFor(start.plusDays(4), start, 28))
    }

    @Test
    fun categoryFor_returnsSafe_forDays5to7OfCycle() {
        val start = LocalDate.of(2026, 12, 1)
        assertEquals(DayCategory.Safe, CycleLogic.categoryFor(start.plusDays(5), start, 28))
        assertEquals(DayCategory.Safe, CycleLogic.categoryFor(start.plusDays(6), start, 28))
        assertEquals(DayCategory.Safe, CycleLogic.categoryFor(start.plusDays(7), start, 28))
    }

    @Test
    fun categoryFor_returnsFertile_forDays8to14OfCycle() {
        val start = LocalDate.of(2026, 12, 1)
        assertEquals(DayCategory.Fertile, CycleLogic.categoryFor(start.plusDays(8), start, 28))
        assertEquals(DayCategory.Fertile, CycleLogic.categoryFor(start.plusDays(11), start, 28))
        assertEquals(DayCategory.Fertile, CycleLogic.categoryFor(start.plusDays(14), start, 28))
    }

    @Test
    fun categoryFor_returnsSafe_forDays15to27OfCycle() {
        val start = LocalDate.of(2026, 12, 1)
        assertEquals(DayCategory.Safe, CycleLogic.categoryFor(start.plusDays(15), start, 28))
        assertEquals(DayCategory.Safe, CycleLogic.categoryFor(start.plusDays(27), start, 28))
    }

    @Test
    fun categoryFor_wrapsAroundAfterOneCycle() {
        val start = LocalDate.of(2026, 12, 1)
        // Day 28 (index) = day 0 of new cycle = Period
        assertEquals(DayCategory.Period, CycleLogic.categoryFor(start.plusDays(28), start, 28))
        // Day 36 (index) = day 8 of new cycle = Fertile
        assertEquals(DayCategory.Fertile, CycleLogic.categoryFor(start.plusDays(36), start, 28))
    }

    @Test
    fun categoryFor_handlesDatesBeforeStart() {
        val start = LocalDate.of(2026, 12, 1)
        // 1 day before start = day 27 of previous cycle = Safe
        assertEquals(DayCategory.Safe, CycleLogic.categoryFor(start.minusDays(1), start, 28))
    }
}