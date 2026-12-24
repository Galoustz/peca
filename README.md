# PECA – Period Care

## 1. Introduction

PECA (Period Care) is a simple Android application developed to help users track their menstrual cycles and understand different stages of the menstrual cycle. The application provides useful information, daily wellness tips, and period reminders.

The application is developed using Kotlin and Jetpack Compose. It focuses on providing a simple user interface, protecting personal information, and allowing users to access important features conveniently.

## 2. Project Information

- **Project Name:** PECA – Period Care
- **Course:** ITU08111 – Mobile Application Development
- **Assignment:** A1
- **Category:** B – Utility Application
- **Programming Language:** Kotlin
- **Instructor:** Kelvin Andrew Mbuya
- **Platform:** Android

## 3. Main Features

### 3.1 Cycle Tracking

The application allows users to track their menstrual cycles through a calendar. Different days are displayed using colors to make them easy to identify.

- Pink – Period days
- Orange – Fertile window
- Green – Safe days
- Teal – Current day

### 3.2 Cycle Phases

PECA provides educational information about the four main phases of the menstrual cycle:

- Menstrual Phase
- Follicular Phase
- Ovulation Phase
- Luteal Phase

### 3.3 Daily Wellness Tips

The application provides daily health and wellness tips. Information is retrieved from a public API and cached locally to support offline access.

### 3.4 Period Reminders

Users can receive daily period-related reminders. WorkManager is used to schedule and manage background notification tasks.

### 3.5 Language Support

The application supports two languages:

- English
- Kiswahili

Users can switch between the available languages within the application.

### 3.6 Light and Dark Themes

PECA supports both light and dark themes using Material Design 3. This allows users to choose their preferred appearance.

### 3.7 Data Privacy

The application is designed with user privacy in mind. Personal cycle information is stored locally on the device rather than being shared with external servers.

## 4. Technologies Used

| Component | Technology |
|---|---|
| Programming Language | Kotlin |
| User Interface | Jetpack Compose |
| Design System | Material Design 3 |
| Architecture | MVVM |
| Local Database | Room |
| Preferences | DataStore Preferences |
| Networking | Retrofit and OkHttp |
| JSON Parsing | Gson |
| Background Tasks | WorkManager |
| Navigation | Navigation Compose |

## 5. System Requirements

The following tools are required to develop and run the application:

- Android Studio
- Android SDK 24 or higher
- JDK 11
- Kotlin
- Gradle

## 6. Installation and Setup

Follow these steps to set up the project:

**Step 1: Clone the repository**

```bash
git clone https://github.com/Galoustz/peca
```

**Step 2: Open the project**

Open the downloaded project folder in Android Studio.

**Step 3: Sync the project**

Allow Android Studio to synchronize Gradle and download the required dependencies.

**Step 4: Run the application**

Connect an Android device or start an Android Emulator, then execute:

```bash
./gradlew installDebug
```

For Windows users, use:

```powershell
.\gradlew.bat installDebug
```

## 7. Android Compatibility

- **Minimum SDK:** API 24 (Android 7.0)
- **Platform:** Android
- **Development Environment:** Android Studio

## 8. Project Objective

The main objective of PECA is to provide a simple and convenient way for users to monitor their menstrual cycles and access basic menstrual health information. The application aims to improve awareness through cycle tracking, educational content, wellness tips, and reminders.

**Note:** Cycle predictions are estimates and may not always be accurate. PECA is intended for educational and tracking purposes and should not be used as a medical diagnosis tool or a contraceptive method.

## 9. Conclusion

PECA is a utility application developed as part of the Mobile Application Development course. It combines several Android development technologies to provide basic menstrual cycle tracking and health awareness features in one application.

---

**Project:** PECA – Period Care  
**Course:** ITU08111 – Mobile Application Development