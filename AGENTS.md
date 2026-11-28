# Project Guidelines

- Identify the relevant feature and read its nearest `AGENTS.md`. Load only necessary code, skills, and documentation.
- Co-locate feature-specific UI, state, logic, and data. Place shared capabilities in `core`. Avoid cross-feature dependencies and unnecessary abstractions or Gradle modules.
- Follow Kotlin, Compose, and Android best practices. Prefer unidirectional data flow, immutable state, and existing project patterns. Centralize dependency versions and design tokens.
- Build compact, consistent, and accessible UI using shared components and theme tokens. Avoid hardcoded styling and unnecessary elevation.
- Enforce least privilege, isolate privileged operations, and verify permissions and platform compatibility.
- Keep changes focused and minimal. Update module guidance when architecture changes. Avoid duplicating instructions.
- Test modified behavior and relevant integrations. Validate UI changes on a device or emulator. Report failures and unverified changes.

## Commands

- **Build, lint, test, and format check:** `./gradlew assembleDebug lintDebug testDebugUnitTest spotlessCheck`
- **Device tests:** `./gradlew connectedDebugAndroidTest`
- **Install:** `./gradlew :app:installDebug`
- **Launch:** `adb shell am start -n dev.androidstarter.template.debug/dev.androidstarter.template.MainActivity`
