# Dependencies

Use the [version catalog](gradle/libs.versions.toml) for library, plugin, and SDK versions and the [wrapper properties](gradle/wrapper/gradle-wrapper.properties) for Gradle.

- **Gradle, AGP, Kotlin and the Compose compiler** build the app. Kotlin serialization supports saved Navigation 3 keys.
- **Activity Compose, Material 3 and the Compose BOM** host the UI and align Compose libraries.
- **Navigation 3** manages destinations and the back stack.
- **Lifecycle and coroutines** connect the ViewModel, UI, and asynchronous work.
- **Preferences DataStore** persists small local settings.
- **Spotless and ktlint** check formatting. **Android lint** checks Android code and resources.
- **JUnit and AndroidX Compose test tools** run local and device tests.
