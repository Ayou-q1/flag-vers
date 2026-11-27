# FLAGVERSE — Interactive 5v5 Flag Football Demo (Android)

**FLAGVERSE** is an interactive Kotlin + Jetpack Compose Android application showcasing a modern digital ecosystem for international 5v5 Flag Football.

> **Demo Notice:** All athlete rosters, match scores, play-by-play feeds, polls, and IFAF Insights metrics included in this demo are **illustrative sample data** stored locally. No external live IFAF API is connected. User progress (drafted fantasy squad, lock state, simulated points, XP, quiz answers, and poll votes) persists locally via Jetpack DataStore.

---

## Core Modules

1. **Universe (Home):** Animated night-stadium hero banner, `ENTER THE ARENA` call-to-action, fantasy pulse bar, featured demo athletes, live/upcoming match cards, and quick navigation tiles.
2. **Fantasy Arena:** Build a 5-player 5v5 squad under a `$55.0M` budget cap, filter by position (`QB`, `WR`, `C`, `DB`, `RUSH`), search athletes, auto-draft, compare any two athletes side-by-side, lock your roster, and simulate a Matchweek to earn Fantasy Points and XP.
3. **Live Match Center:** Filterable `LIVE`, `UPCOMING`, and `FINAL` showcase fixtures with an interactive Match Telemetry sheet (box-score comparison bars, clickable key performers, and play-by-play highlights).
4. **Athlete Profiles:** Tap any athlete card anywhere in the app to view their studio portrait, national flag badge, jersey number, performance rating bars, bio, and recent match log.
5. **Playmaker IQ Arena:** Interactive 5v5 Flag Football rules and tactical decision challenges with instant coach explanations and XP rewards.
6. **Hub (Global Voice • Rewards • IFAF Insights):**
   - **Global Voice:** Interactive community fan polls with animated percentage bars.
   - **Rewards & Ranks:** Level/XP progression, daily challenges, achievement badges, and a dynamic Global Leaderboard that updates with your simulated fantasy score.
   - **IFAF Insights:** Executive federation telemetry dashboard with KPI cards, a 6-month engagement velocity chart, and country-level adoption metrics.

---

## Launching Locally

### Prerequisites
- **Android Studio** (Meerkat / Ladybug or newer) with Android SDK 36 installed
- **JDK 17** or **JDK 21** (configured in Android Studio / Gradle)

### Run in Android Studio
1. Open this project folder in Android Studio.
2. Let Gradle sync dependencies.
3. Select an Android Emulator (Pixel 7/8, API 34+) or a connected physical Android device.
4. Click **Run** (`Shift + F10` on Windows / Linux, `Ctrl + R` on macOS).

### Run via Command Line
```bash
# Build debug APK
gradle :app:assembleDebug

# Run local JVM unit tests
gradle :app:testDebugUnitTest
```

---

## Packaging & Running on a Windows PC

### Option 1: Build an Installable APK (`assembleDebug` / `assembleRelease`)
1. On Windows (PowerShell or Command Prompt) in the project root:
   ```powershell
   .\gradlew.bat :app:assembleDebug
   ```
   *(Or use `gradle :app:assembleDebug` if Gradle is installed globally.)*
2. The compiled APK is output at:
   `app\build\outputs\apk\debug\app-debug.apk`
3. You can share or install `app-debug.apk` onto any Android phone/tablet (`adb install app\build\outputs\apk\debug\app-debug.apk`) or drag-and-drop it directly onto a running **Android Studio Emulator** window on your Windows PC.

### Option 2: Run Directly on Windows via Android Studio Emulator
1. Install **Android Studio for Windows**.
2. Open **Device Manager** -> **Create Virtual Device** (e.g., Pixel 8, Android 14/15).
3. Start the emulator and drag `app-debug.apk` onto the emulator screen (or click **Run** inside Android Studio).
