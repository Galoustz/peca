package com.example.peca.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.peca.ui.i18n.LocalStrings
import com.example.peca.ui.i18n.PecaStrings
import com.example.peca.ui.viewmodel.CyclePhase
import com.example.peca.ui.viewmodel.HomeViewModel
import com.example.peca.ui.viewmodel.TipViewModel
import java.time.LocalDate
import java.time.YearMonth
import java.time.format.DateTimeFormatter
import java.time.temporal.ChronoUnit
import java.util.Locale

@Composable
fun HomeScreen(
    viewModel: HomeViewModel = viewModel(),
    tipViewModel: TipViewModel = viewModel()
) {
    val state by viewModel.uiState.collectAsState()
    val tip by tipViewModel.uiState.collectAsState()
    val s = LocalStrings.current
    val primary = MaterialTheme.colorScheme.primary
    val onBg = MaterialTheme.colorScheme.onBackground
    val sub = onBg.copy(alpha = 0.55f)
    val cardBg = MaterialTheme.colorScheme.surfaceVariant
    val locale = remember(s.languageCode) { Locale.forLanguageTag(s.languageCode) }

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

        Column(modifier = Modifier.padding(horizontal = 20.dp)) {
            Spacer(Modifier.height(20.dp))

            // GREETING
            Text(
                text = if (state.userName.isNotBlank()) s.helloWithName.format(state.userName)
                else s.hello,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = primary
            )
            Spacer(Modifier.height(2.dp))
            Text(
                text = s.dayOfCycleSubtitle.format(state.dayOfCycle),
                fontSize = 13.sp,
                color = sub
            )

            Spacer(Modifier.height(20.dp))

            // CALENDAR
            Surface(
                color = cardBg,
                shape = RoundedCornerShape(20.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(18.dp)) {
                    MonthCalendar(
                        periodStart = state.periodStartDate,
                        cycleLength = state.cycleLength,
                        locale = locale,
                        weekDays = s.weekDayLabels
                    )
                    Spacer(Modifier.height(14.dp))
                    CalendarLegend(
                        periodLabel = s.period,
                        fertileLabel = s.fertile,
                        safeLabel = s.safe
                    )
                }
            }

            Spacer(Modifier.height(16.dp))

            // NEXT PERIOD
            NextPeriodCard(
                daysUntil = state.daysUntilNext,
                date = state.nextPeriodDate,
                title = s.nextPeriod,
                expectedToday = s.expectedToday,
                inDaysTemplate = s.inDays,
                locale = locale
            )

            Spacer(Modifier.height(12.dp))

            // MINI STATS
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                MiniStat(
                    modifier = Modifier.weight(1f),
                    label = s.cycleLengthLabel,
                    value = "${state.cycleLength}",
                    unit = s.daysUnit()
                )
                MiniStat(
                    modifier = Modifier.weight(1f),
                    label = s.dayOfCycleLabel,
                    value = "${state.dayOfCycle}",
                    unit = "of ${state.cycleLength}"
                )
            }

            Spacer(Modifier.height(16.dp))

            // PHASE CARD
            val phaseTitle = when (state.phase) {
                CyclePhase.Menstrual -> s.menstrualTitle
                CyclePhase.Follicular -> s.follicularTitle
                CyclePhase.Ovulation -> s.ovulationTitle
                CyclePhase.Luteal -> s.lutealTitle
            }
            val phaseDesc = when (state.phase) {
                CyclePhase.Menstrual -> s.menstrualDesc
                CyclePhase.Follicular -> s.follicularDesc
                CyclePhase.Ovulation -> s.ovulationDesc
                CyclePhase.Luteal -> s.lutealDesc
            }

            Surface(
                color = cardBg,
                shape = RoundedCornerShape(20.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(18.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = s.currentPhase,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = sub,
                            letterSpacing = 1.sp
                        )
                        Spacer(Modifier.weight(1f))
                        Box(
                            modifier = Modifier.size(8.dp).clip(CircleShape)
                                .background(MaterialTheme.colorScheme.secondary)
                        )
                    }
                    Spacer(Modifier.height(10.dp))
                    Text(
                        text = phaseTitle,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = primary
                    )
                    Spacer(Modifier.height(6.dp))
                    Text(
                        text = phaseDesc,
                        fontSize = 13.sp,
                        color = sub,
                        lineHeight = 19.sp
                    )
                }
            }

            // DAILY TIP CARD
            if (tip.tipText.isNotBlank() || tip.isLoading) {
                Spacer(Modifier.height(16.dp))
                Surface(
                    color = cardBg,
                    shape = RoundedCornerShape(20.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(20.dp))
                        .clickable { tipViewModel.refresh() }
                ) {
                    Column(modifier = Modifier.padding(18.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = if (s.languageCode == "sw") "USHAURI WA LEO" else "TODAY'S TIP",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = sub,
                                letterSpacing = 1.sp
                            )
                            Spacer(Modifier.weight(1f))
                            if (tip.isOffline && tip.tipText.isNotBlank()) {
                                Text(
                                    text = if (s.languageCode == "sw") "IMEHIFADHIWA" else "OFFLINE",
                                    fontSize = 9.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.secondary,
                                    letterSpacing = 0.6.sp
                                )
                            }
                        }
                        Spacer(Modifier.height(10.dp))
                        if (tip.tipText.isNotBlank()) {
                            Text(
                                text = tip.tipText,
                                fontSize = 14.sp,
                                color = onBg,
                                lineHeight = 20.sp
                            )
                        } else {
                            Text(
                                text = if (s.languageCode == "sw") "Inapakia..." else "Loading...",
                                fontSize = 14.sp,
                                color = sub
                            )
                        }
                    }
                }
            }

            Spacer(Modifier.height(24.dp))
        }
    }
}

@Composable
private fun PecaStrings.daysUnit(): String =
    if (languageCode == "sw") "siku" else "days"

@Composable
private fun MonthCalendar(
    periodStart: LocalDate,
    cycleLength: Int,
    locale: Locale,
    weekDays: List<String>
) {
    var displayedMonth by remember { mutableStateOf(YearMonth.now()) }
    val primary = MaterialTheme.colorScheme.primary
    val onBg = MaterialTheme.colorScheme.onBackground
    val sub = onBg.copy(alpha = 0.55f)

    val today = LocalDate.now()
    val daysInMonth = displayedMonth.lengthOfMonth()
    val firstOffset = displayedMonth.atDay(1).dayOfWeek.value - 1

    val cells: MutableList<Int?> = mutableListOf()
    repeat(firstOffset) { cells.add(null) }
    (1..daysInMonth).forEach { cells.add(it) }
    while (cells.size % 7 != 0) cells.add(null)

    Column {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "‹", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = primary,
                modifier = Modifier.clip(RoundedCornerShape(8.dp))
                    .clickable { displayedMonth = displayedMonth.minusMonths(1) }
                    .padding(horizontal = 14.dp, vertical = 4.dp)
            )
            Text(
                text = displayedMonth.format(DateTimeFormatter.ofPattern("MMMM yyyy", locale)),
                fontSize = 14.sp, fontWeight = FontWeight.SemiBold, color = primary
            )
            Text(
                text = "›", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = primary,
                modifier = Modifier.clip(RoundedCornerShape(8.dp))
                    .clickable { displayedMonth = displayedMonth.plusMonths(1) }
                    .padding(horizontal = 14.dp, vertical = 4.dp)
            )
        }
        Spacer(Modifier.height(12.dp))
        Row(modifier = Modifier.fillMaxWidth()) {
            weekDays.forEach { d ->
                Text(
                    text = d, fontSize = 10.sp, fontWeight = FontWeight.Medium, color = sub,
                    textAlign = TextAlign.Center, modifier = Modifier.weight(1f)
                )
            }
        }
        Spacer(Modifier.height(8.dp))
        cells.chunked(7).forEach { week ->
            Row(modifier = Modifier.fillMaxWidth()) {
                week.forEach { day ->
                    Box(
                        modifier = Modifier.weight(1f).aspectRatio(1f),
                        contentAlignment = Alignment.Center
                    ) {
                        if (day != null) {
                            val date = displayedMonth.atDay(day)
                            val isToday = date == today
                            val category = categoryFor(date, periodStart, cycleLength)
                            val bgColor = when {
                                isToday -> primary
                                category == DayCategory.Period -> Color(0xFFFFCDD2)
                                category == DayCategory.Fertile -> Color(0xFFFFE0B2)
                                else -> Color(0xFFC8E6C9)
                            }
                            val textColor = when {
                                isToday -> Color.White
                                category == DayCategory.Period -> Color(0xFFC62828)
                                category == DayCategory.Fertile -> Color(0xFFE65100)
                                else -> Color(0xFF2E7D32)
                            }
                            Box(
                                modifier = Modifier.size(32.dp).clip(CircleShape).background(bgColor),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "$day",
                                    fontSize = 12.sp,
                                    fontWeight = if (isToday) FontWeight.Bold else FontWeight.Medium,
                                    color = textColor
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun CalendarLegend(periodLabel: String, fertileLabel: String, safeLabel: String) {
    val sub = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.55f)
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        LegendItem(Color(0xFFFFCDD2), periodLabel, sub)
        LegendItem(Color(0xFFFFE0B2), fertileLabel, sub)
        LegendItem(Color(0xFFC8E6C9), safeLabel, sub)
    }
}

@Composable
private fun LegendItem(color: Color, label: String, textColor: Color) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(modifier = Modifier.size(10.dp).clip(CircleShape).background(color))
        Spacer(Modifier.width(5.dp))
        Text(text = label, fontSize = 10.sp, color = textColor)
    }
}

@Composable
private fun NextPeriodCard(
    daysUntil: Int,
    date: LocalDate,
    title: String,
    expectedToday: String,
    inDaysTemplate: String,
    locale: Locale
) {
    val primary = MaterialTheme.colorScheme.primary
    Surface(
        color = primary.copy(alpha = 0.08f),
        shape = RoundedCornerShape(20.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(18.dp)) {
            Text(
                text = title, fontSize = 10.sp, fontWeight = FontWeight.Bold,
                color = primary.copy(alpha = 0.7f), letterSpacing = 1.sp
            )
            Spacer(Modifier.height(8.dp))
            Text(
                text = date.format(DateTimeFormatter.ofPattern("EEEE, MMM d", locale)),
                fontSize = 20.sp, fontWeight = FontWeight.Bold, color = primary
            )
            Spacer(Modifier.height(4.dp))
            Text(
                text = if (daysUntil == 0) expectedToday else inDaysTemplate.format(daysUntil),
                fontSize = 13.sp, color = primary.copy(alpha = 0.75f)
            )
        }
    }
}

@Composable
private fun MiniStat(modifier: Modifier, label: String, value: String, unit: String) {
    val primary = MaterialTheme.colorScheme.primary
    val sub = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.55f)
    Surface(
        color = MaterialTheme.colorScheme.surfaceVariant,
        shape = RoundedCornerShape(18.dp),
        modifier = modifier
    ) {
        Column(modifier = Modifier.fillMaxWidth().padding(16.dp)) {
            Text(
                text = label, fontSize = 10.sp, fontWeight = FontWeight.Bold,
                color = sub, letterSpacing = 1.sp
            )
            Spacer(Modifier.height(10.dp))
            Row(verticalAlignment = Alignment.Bottom) {
                Text(text = value, fontSize = 26.sp, fontWeight = FontWeight.Bold, color = primary)
                Spacer(Modifier.width(4.dp))
                Text(
                    text = unit, fontSize = 11.sp, color = sub,
                    modifier = Modifier.padding(bottom = 6.dp)
                )
            }
        }
    }
}

private enum class DayCategory { Period, Fertile, Safe }

private fun categoryFor(date: LocalDate, periodStart: LocalDate, cycleLength: Int): DayCategory {
    val daysSince = ChronoUnit.DAYS.between(periodStart, date).toInt()
    val dayInCycle = ((daysSince % cycleLength) + cycleLength) % cycleLength
    return when {
        dayInCycle in 0..4 -> DayCategory.Period
        dayInCycle in 8..14 -> DayCategory.Fertile
        else -> DayCategory.Safe
    }
}