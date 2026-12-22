package com.example.peca.data

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(name = "peca_prefs")

class OnboardingPreferences(private val context: Context) {

    private val onboardingKey = booleanPreferencesKey("onboarding_completed")
    private val signupKey = booleanPreferencesKey("signup_completed")
    private val userNameKey = stringPreferencesKey("user_name")
    private val darkModeKey = booleanPreferencesKey("dark_mode")
    private val languageKey = stringPreferencesKey("language")
    private val reminderKey = booleanPreferencesKey("reminder_enabled")

    val onboardingCompleted: Flow<Boolean> =
        context.dataStore.data.map { it[onboardingKey] ?: false }

    val signupCompleted: Flow<Boolean> =
        context.dataStore.data.map { it[signupKey] ?: false }

    val userName: Flow<String> =
        context.dataStore.data.map { it[userNameKey] ?: "" }

    val darkMode: Flow<Boolean> =
        context.dataStore.data.map { it[darkModeKey] ?: false }

    val language: Flow<String> =
        context.dataStore.data.map { it[languageKey] ?: "en" }

    val reminderEnabled: Flow<Boolean> =
        context.dataStore.data.map { it[reminderKey] ?: true }

    suspend fun setOnboardingCompleted() {
        context.dataStore.edit { it[onboardingKey] = true }
    }

    suspend fun setSignupCompleted(name: String) {
        context.dataStore.edit {
            it[signupKey] = true
            it[userNameKey] = name
        }
    }

    suspend fun updateName(name: String) {
        context.dataStore.edit { it[userNameKey] = name }
    }

    suspend fun setDarkMode(enabled: Boolean) {
        context.dataStore.edit { it[darkModeKey] = enabled }
    }

    suspend fun setLanguage(lang: String) {
        context.dataStore.edit { it[languageKey] = lang }
    }

    suspend fun setReminderEnabled(enabled: Boolean) {
        context.dataStore.edit { it[reminderKey] = enabled }
    }

    suspend fun clearAll() {
        context.dataStore.edit { it.clear() }
    }
}