# Land Survey Companion

An Android learning project for organizing survey-project information and exploring a multi-screen workflow with Jetpack Compose.

## Implemented features

- Browse survey projects and open project details.
- Add and delete projects; associated measurements and survey points are removed with deleted projects.
- Navigate to a project's map-points view.
- Switch between light and dark themes.
- Use sample survey data and a control-point placeholder for new projects.

## Technical approach

| Area | Implementation |
| --- | --- |
| Language | Kotlin |
| UI | Jetpack Compose, Material 3 |
| Navigation | Navigation Compose with project-ID route arguments |
| State | Compose state lists and saveable theme state |
| Testing | JUnit, AndroidX and Compose test dependencies |

The app currently maintains project data in Compose state. It is a prototype, not a certified surveying or real-time mapping instrument. Persistent storage, verified field measurements and mapping integrations are potential future improvements.

## Run locally

1. Clone this repository and open it in Android Studio.
2. Install Android SDK 36 and let Gradle sync.
3. Select an Android emulator or compatible device (API 24+).
4. Run the app module.

The repository includes a Gradle configuration; these instructions describe the intended workflow. A fresh build was not performed as part of this documentation update.

## Portfolio focus

Mobile architecture, state management, navigation, user-centered workflow design and domain-data modeling.
