# Changelog

All notable changes to PECA (Period Care) are documented here.

Format based on [Keep a Changelog](https://keepachangelog.com/en/1.0.0/).

---

## [1.0.0] — 2026-12-22

### Added

#### Core Features
- **Cycle tracking** — Calendar view with color-coded days (period / fertile / safe)
- **Cycle phase indicator** — Educational descriptions for Menstrual, Follicular, Ovulation, and Luteal phases
- **Next period prediction** — Countdown with exact date
- **Daily wellness tips** — Fetched from `api.adviceslip.com`, cached in Room for offline use
- **Period reminders** — Daily WorkManager notification scheduled at 9 AM local time
- **Multi-language support** — English and Kiswahili (live switching via CompositionLocal)
- **Dark mode** — Full Material 3 theme with light and dark color schemes
- **Edit details** — Update name, cycle length, and days since last period
- **Logout** — Clears all user data (Room + DataStore)

#### Screens
- **Splash screen** — Animated PECA logo with fade-in, scale, and underline animation (~1.6s)
- **Onboarding** — Welcome screen with feature highlights
- **Signup** — Name, cycle length, days since last period (validated)
- **Home** — Personalized greeting, calendar, stat cards, phase card, daily tip
- **Profile** — Avatar, stats, settings (edit, dark mode, reminder, language, about, privacy, logout)

#### Data Layer
- **Room database** (version 2) with entities:
  - `UserCycle` — start date + cycle length
  - `WellnessTip` — tip text + cached timestamp
  - `SymptomLog` — date, symptoms, mood, notes
- **DataStore Preferences** — onboarding state, signup state, username, dark mode, language, reminder toggle
- **TipRepository** — API fetch with Room cache fallback (offline-first)
- **Retrofit + OkHttp** — HTTP client with 10s timeout and logging interceptor

#### Background
- **WorkManager** — `PeriodReminderWorker` runs daily to check if period is approaching
- **NotificationHelper** — Creates channel, posts notification with `PendingIntent` to MainActivity
- **ReminderScheduler** — Schedules periodic work at 9 AM daily; cancels when user disables

#### UI/Theming
- **Brand colors** — Teal (`#135A66`) and Leaf Green (`#8CC63F`) from PECA logo
- **Custom launcher icon** — PECA logo for light and dark themes
- **Custom Material 3 ColorSchemes** — Light and dark with `surfaceVariant` for cards
- **No icons in bottom nav** — Text-only tabs (Home / Profile)

#### Internationalization
- **English** — Full app translation
- **Kiswahili** — Full app translation
- **Live switching** — No restart required (via `CompositionLocal`)
- **Locale-aware formatters** — Date month names and weekday labels translate automatically

#### Build
- **Kotlin 2.2.10** with **KSP 2.3.6**
- **AGP 9.x** with built-in Kotlin support
- **Room 2.8.4** (KSP2-compatible)
- **Compose BOM** with Material 3

### Fixed
- **Room 2.6.1 → 2.8.4** — Fixed "unexpected jvm signature V" error with KSP2
- **KSP 2.1.20 → 2.3.6** — Fixed KSP/Kotlin version mismatch and built-in Kotlin support
- **Duplicate resources** — Removed `.webp` files conflicting with `.png` launcher icons
- **`ic_launcher_background` color** — Added missing color resource for adaptive icons
- **`POST_NOTIFICATIONS` permission** — Added for Android 13+ runtime permission

### Security
- **`INTERNET` permission** — Required for public API
- **`POST_NOTIFICATIONS` permission** — Required for Android 13+ notifications
- **Privacy-first** — All data stored locally; no account; only anonymous API calls to `api.adviceslip.com`
- **Data deletion** — Logout clears both Room database and DataStore

### Known Limitations
- **Language switch** only affects app-internal strings (not system notifications)
- **Symptom logging screen** is prepared (`SymptomLog` entity, `LogScreen`) but not fully wired into navigation
- **Tips API** returns general advice (not medical advice) — clearly labeled in Privacy dialog

---

## [Unreleased]

### Planned
- Wire `LogScreen` into bottom navigation
- Add cycle prediction history
- Add export data feature
- Add widgets

---

## Version History

| Version | Date | Notes |
|---------|------|-------|
| 1.0.0 | 2026-12-22 | Initial release |