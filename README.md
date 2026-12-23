# PECA — Period Care

A simple, private Android app for tracking your menstrual cycle, built with **Kotlin** and **Jetpack Compose**.

**Course:** ITU08111 Mobile Application Development — Assignment A1  
**Category:** B (Utility App in Kotlin)  
**Instructor:** Kelvin Andrew Mbuya

---

## ✨ Features

- **Cycle Tracking** — Calendar with color-coded days
  - Pink = Period days
  - Orange = Fertile window
  - Green = Safe days
  - Teal = Today
- **Cycle Phases** — Educational info about Menstrual, Follicular, Ovulation, and Luteal phases
- **Daily Wellness Tips** — Fetched from public API, cached for offline use
- **Period Reminders** — Daily notifications via WorkManager
- **English & Kiswahili** — Live language switching
- **Light & Dark Theme** — Material Design 3
- **Privacy First** — All data stays on device

---

## 🛠️ Tech Stack

| Layer | Technology |
|-------|-----------|
| Language | Kotlin (100%) |
| UI | Jetpack Compose + Material 3 |
| Architecture | MVVM |
| Local DB | Room |
| Settings | DataStore Preferences |
| Network | Retrofit + OkHttp + Gson |
| Background | WorkManager |
| Navigation | Navigation Compose |

---

## 🚀 Setup

### Prerequisites
- Android Studio (latest)
- Android SDK 24+ (minSdk 24)
- JDK 11

### Build
```bash
./gradlew installDebug