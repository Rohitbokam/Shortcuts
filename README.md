# Shortcuts — Android Automation App

An on-device Android automation and workflow builder crafted with **Kotlin** and **Jetpack Compose**. Create custom multi-step shortcuts triggered by manual taps, schedules, hardware sensors, power states, connectivity events, or GPS geofences.

---

## ✨ Features

- **21 Automation Triggers** — Automate workflows based on manual tap, battery level, charger state, screen/lock state, time of day, Wi-Fi, Bluetooth, headphones, device boot, shake gesture, ambient light, proximity face-down, and geofence enter/exit.
- **35 Executable Actions** — Chain together device controls and external actions including notifications, Text-to-Speech (TTS), volume/brightness/ringer controls, flashlight, dark mode, app launching, URL/webhook opening, phone calls, SMS dispatch, clipboard/share actions, discreet audio memos, quick camera capture, GPS lookups, and sensor wait conditions.
- **53 Gallery Recipes** — Browse ready-to-use automation templates across **Personal**, **Work**, **Home**, **Media**, and **Safety** categories with instant search and one-tap addition.
- **Visual Shortcut Builder** — Customize shortcut names, icons, and colors; configure trigger thresholds; reorder action chains; and attach flexible schedules (days of the week, time windows, and date ranges).
- **Interactive Geofence Map Picker** — Search places, center on your GPS location, and configure geofence radius and entry/exit modes (`OnlineMapPickerSheet`).
- **Home Screen Widgets & Launcher Shortcuts** — Trigger automations directly from the home screen via 5 widget layouts (`1x1` icon, `2x2` detail, `2x2` group, `4x2` group, and standard shortcut widget) plus dynamic Android launcher shortcuts.
- **Persistent Background Engine & Execution Logs** — Runs via a foreground `AutomationService` with automatic boot recovery (`BootReceiver`) and Room-backed execution history logs.
- **Backup, Restore & Safe Editing** — Export/import shortcuts as JSON, toggle Light/Dark/System themes, and recover accidentally deleted shortcuts with a 5-second global Undo banner.

---

## 🧩 Trigger & Action Catalog

<details>
<summary><strong>21 Supported Triggers</strong></summary>

| Category | Triggers |
| :--- | :--- |
| **Manual** | `MANUAL` |
| **Power & Battery** | `BATTERY_LEVEL`, `CHARGER_CONNECTED`, `CHARGER_DISCONNECTED` |
| **Display & Lock** | `SCREEN_ON`, `SCREEN_OFF`, `DEVICE_LOCKED`, `DEVICE_UNLOCKED` |
| **Time & System** | `TIME_OF_DAY`, `SYSTEM_BOOT` |
| **Connectivity** | `WIFI_CONNECTED`, `WIFI_DISCONNECTED`, `BLUETOOTH_CONNECTED`, `BLUETOOTH_DISCONNECTED`, `HEADPHONES_CONNECTED`, `HEADPHONES_DISCONNECTED` |
| **Sensors** | `DEVICE_SHAKEN`, `AMBIENT_LIGHT`, `PROXIMITY_FACE_DOWN` |
| **Location** | `GEOFENCE_ENTER`, `GEOFENCE_EXIT` |

</details>

<details>
<summary><strong>35 Supported Actions</strong></summary>

| Category | Actions |
| :--- | :--- |
| **Communication & External** | `MAKE_PHONE_CALL`, `SEND_SMS_MESSAGE`, `OPEN_URL`, `LAUNCH_APP`, `SHARE_TEXT`, `COPY_TO_CLIPBOARD` |
| **Media & Speech** | `TEXT_TO_SPEECH`, `SPEAK_TIME`, `SPEAK_CLIPBOARD`, `SPEAK_SMART_GREETING`, `PLAY_RINGTONE`, `DISCREET_AUDIO_MEMO`, `CAMERA_CAPTURE`, `LAUNCH_CAMERA` |
| **Device & Settings** | `SET_VOLUME`, `SET_BRIGHTNESS`, `SET_RINGER_MODE`, `TOGGLE_FLASHLIGHT`, `TOGGLE_DARK_MODE`, `TOGGLE_AIRPLANE_MODE`, `SET_WIFI`, `SET_BLUETOOTH`, `OPEN_WIFI_SETTINGS`, `OPEN_BLUETOOTH_SETTINGS` |
| **Alerts & Feedback** | `SHOW_NOTIFICATION`, `SHOW_TOAST`, `VIBRATE` |
| **Sensors, Flow & Location** | `DELAY`, `WAIT_FOR_SHAKE`, `WAIT_UNTIL_IDLE`, `CHECK_LIGHT_LEVEL`, `CHECK_PROXIMITY`, `GET_GPS_LOCATION`, `LOCATION_GEOFENCE_RULE`, `OPEN_LOCATION_MAP` |

</details>

---

## 🛠️ Tech Stack

- **Language:** Kotlin (`2.2.10`)
- **UI Framework:** Jetpack Compose (Material 3, Navigation Compose, Shared Element Transitions)
- **Architecture:** MVVM with `ViewModel`, Kotlin Coroutines, and `StateFlow`
- **Local Database:** Room (`2.7.0`) with KSP + Moshi (`1.15.2`) type converters
- **Location & Networking:** Google Play Services Location (`21.3.0`), OkHttp (`4.10.0`)
- **Build System:** Gradle Kotlin DSL (`AGP 9.1.1`), Version Catalog (`gradle/libs.versions.toml`)
- **SDK Targets:** `minSdk 24` · `compileSdk 36` · `targetSdk 36`

---

## 📁 Project Structure

```text
app/src/main/java/com/example/
├── MainActivity.kt                  # Entry point, permission checks, theme & NavHost
├── automation/
│   ├── AutomationService.kt         # Foreground service monitoring triggers, sensors & location
│   ├── ShortcutExecutor.kt          # Sequential action chain runner & TTS/Camera2/MediaStore handlers
│   ├── BootReceiver.kt              # Restarts automation monitoring on boot / package replace
│   ├── RestartReceiver.kt           # Service restart helper
│   ├── LauncherShortcutHelper.kt    # Dynamic app launcher shortcuts
│   ├── ShortcutWidgetProvider.kt    # Standard shortcut AppWidget
│   ├── Widget1x1IconProvider.kt     # 1x1 icon widget
│   ├── Widget2x2DetailProvider.kt   # 2x2 shortcut detail widget
│   ├── Widget2x2GroupProvider.kt    # 2x2 shortcut group widget
│   ├── Widget4x2GroupProvider.kt    # 4x2 shortcut group widget
│   └── WidgetHelper.kt              # Widget bitmap & icon rendering
├── data/
│   ├── Action.kt                    # 35 ActionType definitions & Action model
│   ├── ShortcutEntity.kt            # 21 TriggerType definitions, schedule logic & Room entity
│   ├── LogEntity.kt                 # Execution history entity
│   ├── Converters.kt                # Moshi Room type converters
│   ├── ShortcutDao.kt               # Room DAO for shortcuts & logs
│   ├── AppDatabase.kt               # Room database configuration
│   └── ShortcutRepository.kt        # Data repository layer
└── ui/
    ├── DashboardScreen.kt           # Bottom navigation shell (Shortcuts, Gallery, Settings) & Undo bar
    ├── MyShortcutsTab.kt            # Shortcuts grid/list, search, sort, multi-select & widget pinning
    ├── GalleryTab.kt                # 53 pre-built automation recipes by category
    ├── ShortcutBuilderScreen.kt     # Visual trigger, schedule & action-chain editor
    ├── OnlineMapPickerSheet.kt      # Interactive map & geocoding dialog for geofences
    ├── LogsTab.kt                   # Automation execution history viewer
    ├── SettingsTab.kt               # Theme selector, service/permission controls & JSON backup
    ├── IconHelper.kt                # Shortcut icons and color presets
    ├── ShortcutViewModel.kt         # Shared UI state, import/export & execution orchestration
    └── theme/                       # Material 3 color schemes & typography
```

---

## 🚀 Getting Started

### Prerequisites
- Android Studio with Android Gradle plugin 9.1.1 support
- JDK 17 or newer to run Gradle
- Android SDK Platform 36.1 (`compileSdk` 36 with minor API level 1)

### Build & Run

The included wrapper uses Gradle 9.3.1. On Windows PowerShell, use `.\gradlew.bat` in place of `./gradlew` in the examples below.

1. **Clone the repository**
   ```bash
   git clone https://github.com/Rohitbokam/Shortcuts.git
   cd Shortcuts
   ```

2. **Build the debug APK**
   ```bash
   ./gradlew assembleDebug
   ```

3. **Run unit tests**
   ```bash
   ./gradlew testDebugUnitTest
   ```

4. **Install on a device or emulator**
   ```bash
   ./gradlew installDebug
   ```

---

## 🔐 Permissions Overview

Depending on the triggers and actions you enable, the app requests runtime and system permissions declared in `AndroidManifest.xml`, including:

- **Foreground Service & Boot:** `FOREGROUND_SERVICE` (`specialUse`, `camera`, `microphone`, `location`), `RECEIVE_BOOT_COMPLETED`, `POST_NOTIFICATIONS`, `REQUEST_IGNORE_BATTERY_OPTIMIZATIONS`
- **Location & Geofencing:** `ACCESS_FINE_LOCATION`, `ACCESS_COARSE_LOCATION`, `ACCESS_BACKGROUND_LOCATION`
- **Connectivity & Device Controls:** `ACCESS_WIFI_STATE`, `CHANGE_WIFI_STATE`, `BLUETOOTH_CONNECT`, `MODIFY_AUDIO_SETTINGS`, `WRITE_SETTINGS`, `VIBRATE`, `SYSTEM_ALERT_WINDOW`
- **Communication & Media:** `CALL_PHONE`, `SEND_SMS`, `CAMERA`, `RECORD_AUDIO`
