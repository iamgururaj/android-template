# Android Template

## Prerequisites

- Android Studio with support for the Android Gradle Plugin pinned in the [version catalog](gradle/libs.versions.toml).
- Android SDK Platform 37.1, Build Tools 36.0.0, and Platform Tools. Install them in **SDK Manager**. Enable **Show Package Details** if needed.
- For terminal builds, set `JAVA_HOME` to a compatible JDK (verified with Android Studio’s bundled JDK 25). Set `ANDROID_HOME` to your SDK folder and add `$ANDROID_HOME/platform-tools` to `PATH` for `adb`. The wrapper needs internet access on first use.
- To run the app, start an emulator or connect and authorize a USB debugging device on Android 10 (API 29) or newer.

## Run in Android Studio

Choose **File → Open**, select this project root, and let Gradle sync. Select the `app` run configuration and your device, then click **Run**.

## Run from the command line

From this project root, with one device or emulator connected:

```sh
adb devices
./gradlew :app:installDebug
adb shell am start -n dev.androidstarter.template.debug/dev.androidstarter.template.MainActivity
```

After changing the app ID or Kotlin package, update the two parts of the launch command to `applicationId/fully.qualified.MainActivity`.

## Customize the starter

- **Launcher icon:** In Android Studio, right-click `app/src/main/res` → **New → Image Asset**. Choose **Launcher Icons (Adaptive and Legacy)** and give it a new name, such as `ic_my_app`. Set `android:icon="@mipmap/ic_my_app"` in the [manifest](app/src/main/AndroidManifest.xml).
- **App identity:** From a fresh checkout run `python3 init.py "My App" com.example.myapp`. This updates source and test packages, launch commands, and launcher labels. Debug builds install alongside release builds.

## Files to know

| File | Purpose |
| --- | --- |
| [AndroidManifest.xml](app/src/main/AndroidManifest.xml) | Registers `StarterApplication` and marks `MainActivity` as the launcher. |
| [MainActivity.kt](app/src/main/kotlin/dev/androidstarter/template/MainActivity.kt) | `onCreate()` starts Compose. Home and Settings navigation is wired here. |
| [StarterApplication.kt](app/src/main/kotlin/dev/androidstarter/template/StarterApplication.kt) | Creates the settings repository for manual dependency wiring. |
| [SettingsRepository.kt](app/src/main/kotlin/dev/androidstarter/template/feature/settings/SettingsRepository.kt) | Reads and writes the theme setting with DataStore. |
| [strings.xml](app/src/main/res/values/strings.xml) | App display name and screen labels. |
| [app/build.gradle.kts](app/build.gradle.kts) | App ID, namespace, app version, and dependencies. |
| [libs.versions.toml](gradle/libs.versions.toml) | Library, plugin, and SDK version pins. |

## What’s included

| Area | What the starter uses |
| --- | --- |
| App identity | Replace the display name in `strings.xml`. Set `versionCode` and `versionName` in the app build file. The version catalog sets the minimum, target, and compile SDK levels. |
| User experience | Compose Material 3 and Compact UI provide Home and Settings. Navigation 3 saves the back stack. The layout scrolls, respects system insets, and uses standard controls with accessible labels. |
| App behavior | The Settings ViewModel owns the state flow and updates the preference using its coroutine scope. Compose observes state with lifecycle awareness. The application creates the repository and the ViewModel factory passes it through the constructor. Add scheduled work when a feature requires it. |
| Data and privacy | Preferences DataStore keeps the theme choice locally. The manifest declares no permissions and disables app backup. Review permissions, backup, and disclosures when adding data features. |
| Build and dependencies | Gradle wrapper, Android Gradle Plugin, Kotlin, and the Compose BOM. See [DEPENDENCIES.md](DEPENDENCIES.md). |
| Quality checks | Spotless/ktlint, Android lint, a JUnit repository test, and a Compose navigation smoke test. |
| Release | Set a unique application ID and increment the version code. Use Android Studio’s **Generate Signed Bundle / APK** with a project-owned keystore. Keep keys and passwords outside Git. For Google Play, build an AAB and prepare the store listing, privacy and data declarations, and applicable policy checks in Play Console. |

## Quality checks

```sh
./gradlew spotlessCheck assembleDebug testDebugUnitTest lintDebug
./gradlew connectedDebugAndroidTest # authorized device or emulator
```
