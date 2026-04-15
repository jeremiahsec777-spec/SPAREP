# SpaRep Build Workflow

To turn SpaRep into an APK, follow these steps:

## Prerequisites
- JDK 21
- Android SDK (installed in the environment)
- Gradle

## Build Steps
1. **Clean the project:**
   ```bash
   gradle clean
   ```
2. **Assemble the Debug APK:**
   ```bash
   gradle assembleDebug
   ```
3. **Locate the APK:**
   The generated APK will be at:
   `app/build/outputs/apk/debug/app-debug.apk`

## Installation
You can install the APK on an Android device or emulator using ADB:
```bash
adb install app/build/outputs/apk/debug/app-debug.apk
```

## Technical Notes
- **FSRS Engine:** The core learning logic is implemented in `com.sparep.srs.FSRSEngine`.
- **Offline-First:** All data is stored locally in SQLite using the schema in `app/src/main/resources/schema.sql`.
- **Liquid Glass:** The UI resources are set up in `app/src/main/res/`.
