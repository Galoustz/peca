# PECA (Period Care) – Project Report

**Course:** ITU08111 – Mobile Application Development  
**Assignment:** A1  
**Category:** B – Utility Application in Kotlin  
**Student:** [Galos Magnus Mgaya]  
**Registration Number:** [03.9799.01.01.2024]  
**Instructor:** Kelvin Andrew Mbuya  

---

## 1. Introduction

PECA (Period Care) is an Android application developed to help users track their menstrual cycles and access basic menstrual health information. The application is built using Kotlin and Jetpack Compose.

**Problem Statement**

Many menstrual tracking applications are available in English only, depend heavily on internet connectivity, and may collect personal user information. This can make them less convenient for users who prefer local language support and privacy.

**Proposed Solution**

PECA provides a simple solution by supporting both English and Kiswahili, allowing users to access stored information offline, and keeping personal data on their devices. The application does not require users to create online accounts or send their personal cycle records to an external server.

## 2. System Requirements (Category B)

The application implements the following Category B requirements:

| No. | Requirement | PECA Implementation |
|---|---|---|
| 1 | At least three related tools | Cycle Calendar, Daily Tips and Period Reminders |
| 2 | Room database for stored records | UserCycle, WellnessTip and SymptomLog |
| 3 | DataStore preferences | Name, dark mode, language and reminder settings |
| 4 | Device capability | Notifications using WorkManager and NotificationHelper |
| 5 | Public API with offline support | Retrofit API integration with Room caching |
| 6 | Light and dark themes | Material 3 ColorSchemes |
| 7 | English and Kiswahili support | LocalStrings CompositionLocal |

## 3. System Design

### 3.1 Application Architecture

PECA uses the Model-View-ViewModel (MVVM) architecture to separate the user interface, application logic and data management.

The main components include:

- **UI Layer:** Displays application screens using Jetpack Compose.
- **ViewModel Layer:** Manages screen data and application state.
- **Repository Layer:** Handles communication between the ViewModels and data sources.
- **Data Layer:** Manages local database records, preferences and network requests.
- **Domain Layer:** Contains the cycle calculation logic implemented in Kotlin.

The application uses StateFlow to communicate changes from the ViewModel to the user interface.

### 3.2 Database Design

The application uses Room Database, version 2, to store information locally.

| Table | Main Fields |
|---|---|
| user_cycle | id, startDate, cycleLength |
| wellness_tip | id, tipText, cachedAt |
| symptom_log | id, date, symptoms, mood, notes |

### 3.3 DataStore Preferences

DataStore Preferences is used to save application settings.

| Key | Purpose |
|---|---|
| onboarding_completed | Stores onboarding completion status |
| signup_completed | Stores profile setup status |
| user_name | Stores the user's display name |
| dark_mode | Stores theme preference |
| language | Stores selected language (en/sw) |
| reminder_enabled | Stores notification preference |

### 3.4 Application Screens

The application consists of the following main screens:

1. **Splash Screen:** Displays the PECA logo with a short animation.
2. **Onboarding Screen:** Introduces the application and provides a Get Started option.
3. **Signup Screen:** Allows users to enter their name, cycle length and information about their last period.
4. **Home Screen:** Displays the cycle calendar, cycle statistics, phase information and daily wellness tip.
5. **Profile Screen:** Allows users to manage personal details, language preferences, theme settings and logout.

## 4. Implementation

### 4.1 Technology Stack

The following technologies are used in developing PECA:

| Layer | Technology |
|---|---|
| Programming Language | Kotlin |
| User Interface | Jetpack Compose |
| Design System | Material Design 3 |
| Architecture | MVVM |
| Local Database | Room |
| Settings | DataStore Preferences |
| Networking | Retrofit and OkHttp |
| JSON Parsing | Gson |
| Background Tasks | WorkManager |
| Navigation | Navigation Compose |

### 4.2 Key Features Implementation

**Cycle Calendar**

The calendar displays menstrual cycle information using different colors to help users identify different cycle days.

- Pink represents period days (days 0–4).
- Orange represents the fertile window (days 8–14).
- Green represents other estimated safe days.
- Teal represents the current day.

**Cycle Phases**

The application provides information about the four main menstrual cycle phases:

- Menstrual Phase (days 1–5).
- Follicular Phase (days 6–13).
- Ovulation Phase (days 14–16).
- Luteal Phase (day 17 onwards).

**Daily Wellness Tips**

Daily wellness tips are retrieved from the public API at `api.adviceslip.com`. The application uses Retrofit to retrieve information and Room Database to cache the tips for offline access.

**Language Switching**

Users can switch between English and Kiswahili without restarting the application. This functionality is implemented using CompositionLocalProvider and LocalStrings.

**Period Reminders**

WorkManager is used to schedule daily background tasks at 9:00 AM. The application sends a notification when the expected period is within three days, provided reminders are enabled.

**Dark Mode**

The application supports both light and dark themes using Material Design 3. The selected theme preference is stored using DataStore.

## 5. Testing

Testing was performed to check the functionality of the application and ensure that the main features work as expected.

### 5.1 Unit Testing

A total of 10 unit tests were created for the CycleLogic class.

The tests cover the following areas:

- Menstrual cycle phase boundaries (4 tests).
- Cycle category boundaries (4 tests).
- Cycle calculation wrap-around (1 test).
- Dates before the cycle start date (1 test).

**Testing Command:**

```bash
./gradlew testDebugUnitTest
```

**Test Result:** All 10 unit tests passed.

### 5.2 Manual Testing

Manual testing was performed using a Samsung SM-A037F device running Android 13.

| Test Case | Result |
|---|---|
| Onboarding flow | Passed |
| Signup validation | Passed |
| Home calendar colors | Passed |
| Daily Tips (online and offline) | Passed |
| Language switching (English and Kiswahili) | Passed |
| Dark mode toggle | Passed |
| Edit personal details | Passed |
| Logout clears data | Passed |
| Notification permission | Passed |
| Splash screen animation | Passed |

## 6. Challenges and Solutions

During development, several technical challenges were encountered and resolved.

| Challenge | Solution |
|---|---|
| KSP version incompatibility with Kotlin 2.2.10 | Updated KSP to version 2.3.6 |
| Room 2.6.1 KSP2 crash | Updated Room to version 2.8.4 |
| Duplicate PNG and WebP icon files | Removed duplicate WebP files |
| Deprecated statusBarColor | Used enableEdgeToEdge() |
| Language changes not updating immediately | Implemented CompositionLocalProvider |

## 7. Conclusion

PECA is an Android utility application developed using Kotlin and Jetpack Compose. It provides menstrual cycle tracking, educational information, daily wellness tips and period reminders.

The application addresses the seven Category B requirements through the use of Room Database, DataStore Preferences, WorkManager, Retrofit, Material Design 3 and multilingual support.

The project also demonstrates the use of MVVM architecture, local data storage, API integration and unit testing in Android application development.

### Final Polish
- Fixed signup keyboard overlap using `imePadding()`
- Changed default "days since last period" from 5 to 0
- Generated signed release APK (v1.0.0)

## Appendix: Declaration of Own Work

I, **[Galos Magnus Mgaya]**, Registration Number **[03.9799.01.01.2021]**, declare that this project is my own work and that it has been developed in accordance with the assignment guidelines.

**Signature:** ______________________________

**Date:** December 2026