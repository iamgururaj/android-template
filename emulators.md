# Android emulators

API 37.0 · Intel Atom x86_64. Set `JAVA_HOME` to Android Studio’s `jbr` if needed.

## Setup once

Run in the same terminal as the commands below.

```bash
export ANDROID_HOME="$HOME/Android/Sdk"
export PATH="$ANDROID_HOME/emulator:$PATH"
android --sdk="$ANDROID_HOME" sdk install cmdline-tools/latest
avdmanager="$ANDROID_HOME/cmdline-tools/latest/bin/avdmanager"
```

## Lightweight AOSP (optimized for automated tests)

```bash
android --sdk="$ANDROID_HOME" sdk install system-images/android-37.0/aosp_atd/x86_64
printf 'no\n' | "$avdmanager" create avd -n Atom_ATD_API_37 -k 'system-images;android-37.0;aosp_atd;x86_64' -d small_phone
emulator -avd Atom_ATD_API_37
```

## Default AOSP

```bash
android --sdk="$ANDROID_HOME" sdk install system-images/android-37.0/default/x86_64
printf 'no\n' | "$avdmanager" create avd -n Atom_AOSP_API_37 -k 'system-images;android-37.0;default;x86_64' -d medium_phone
emulator -avd Atom_AOSP_API_37
```

## Google APIs

```bash
android --sdk="$ANDROID_HOME" sdk install system-images/android-37.0/google_apis/x86_64
printf 'no\n' | "$avdmanager" create avd -n Atom_Google_APIs_API_37 -k 'system-images;android-37.0;google_apis;x86_64' -d pixel_6
emulator -avd Atom_Google_APIs_API_37
```

## Google Play Store

```bash
android --sdk="$ANDROID_HOME" sdk install system-images/android-37.0/google_apis_playstore/x86_64
printf 'no\n' | "$avdmanager" create avd -n Atom_Google_Play_API_37 -k 'system-images;android-37.0;google_apis_playstore;x86_64' -d pixel_6
emulator -avd Atom_Google_Play_API_37
```
