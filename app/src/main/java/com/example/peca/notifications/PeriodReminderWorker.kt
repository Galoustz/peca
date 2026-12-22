package com.example.peca.notifications

import android.content.Context
import androidx.work.Worker
import androidx.work.WorkerParameters
import com.example.peca.data.OnboardingPreferences
import com.example.peca.data.PecaDatabase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.time.temporal.ChronoUnit
import java.util.Locale

/**
 * Daily worker that checks whether the period is approaching
 * and posts a notification if it is within the reminder window (3 days).
 */
class PeriodReminderWorker(
    context: Context,
    params: WorkerParameters
) : Worker(context, params) {

    override fun doWork(): Result {
        val appContext = applicationContext

        // 1. Check user preference: is reminder enabled?
        val prefs = OnboardingPreferences(appContext)
        val reminderEnabled = runBlocking(Dispatchers.IO) {
            prefs.reminderEnabled.first()
        }
        if (!reminderEnabled) return Result.success()

        // 2. Read the latest cycle from Room
        val db = PecaDatabase.getInstance(appContext)
        val cycle = runBlocking(Dispatchers.IO) {
            db.userCycleDao().getLatestCycle().first()
        } ?: return Result.success()

        // 3. Calculate days until next period
        val today = LocalDate.now()
        val start = Instant.ofEpochMilli(cycle.startDate)
            .atZone(ZoneId.systemDefault())
            .toLocalDate()
        val nextPeriod = start.plusDays(cycle.cycleLength.toLong())
        val daysUntil = ChronoUnit.DAYS.between(today, nextPeriod).toInt()

        // 4. Only notify if within 3 days
        if (daysUntil !in 0..3) return Result.success()

        // 5. Language-aware date formatting
        val language = runBlocking(Dispatchers.IO) {
            prefs.language.first()
        }
        val locale = Locale.forLanguageTag(language)
        val dateText = nextPeriod.format(
            DateTimeFormatter.ofPattern("EEEE, MMM d", locale)
        )

        // 6. Post notification
        NotificationHelper(appContext).showPeriodReminder(daysUntil, dateText)

        return Result.success()
    }
}