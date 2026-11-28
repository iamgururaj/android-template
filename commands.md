# Android commands

Run from the project root. Set `JAVA_HOME` to Android Studio’s `jbr` directory if Java is unavailable.

## 1. Choose a target

**Emulator** — follow [emulators.md](emulators.md) and wait for it to boot.

**Phone** — use Android 10+, enable USB debugging, plug in USB, and accept the authorization prompt.

## 2. Build, run, and test

Keep one target connected. Expect one entry marked `device`.

```bash
adb devices
./gradlew assembleDebug lintDebug testDebugUnitTest spotlessCheck
./gradlew :app:installDebug
adb shell am start -n dev.androidstarter.template.debug/dev.androidstarter.template.MainActivity
./gradlew connectedDebugAndroidTest
```
