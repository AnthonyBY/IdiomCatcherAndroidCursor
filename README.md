# Idiom Catcher (Android)

![Idiom Catcher screenshots](docs/screenshots.png)

A simplified Android version of [IdiomsCatcher](https://github.com/AnthonyBY/IdiomsCatcher) — a read-only idiom browser with all bundles unlocked.

This app is intentionally minimal: browse idiom categories and swipe through cards. There is no payment, gamification, practice mode, or accounts.

## Features

- **All idiom bundles unlocked** — 16 categories including Animals, Food, Latin, Weather, Baseball, Work, Technology, and more
- **Slide-style viewer** — swipe horizontally through idioms with title, meaning, origin, and examples
- **Tap to translate** — tap any word on a card to translate it on the device with ML Kit, powered by [Google Translate](https://cloud.google.com/translate)
- **Simple dashboard** — grid of categories with cover images and idiom counts
- **Search** — find idioms by words of the title or the meaning
- **Favorites** — save idioms with the heart on a card, stored on the device
- **Settings** — light and dark theme, feedback by email, share, rate, privacy policy and terms

## Requirements

- Android Studio (Ladybug or newer recommended)
- Android SDK with API 36
- JDK 11+
- An Android device or emulator for installation

## Getting started

### 1. Clone the repository

```bash
git clone https://github.com/AnthonyBY/IdiomCatcherAndroidCursor.git
cd IdiomCatcherAndroidCursor
```

### 2. Configure the SDK path

Create `local.properties` in the project root:

```properties
sdk.dir=/path/to/your/Android/sdk
```

On macOS with a default Android Studio install:

```properties
sdk.dir=/Users/YOUR_USERNAME/Library/Android/sdk
```

### 3. Run the app

**Option A — helper script** (starts an emulator if none is connected):

```bash
./run.sh
```

**Option B — Gradle directly** (device or emulator must already be running):

```bash
./gradlew :IdiomCatcher:installDebug
```

**Option C — Android Studio**

Open the project and run the `IdiomCatcher` configuration.

### Build APK only

```bash
./gradlew :IdiomCatcher:assembleDebug
```

Output: `IdiomCatcher/build/outputs/apk/debug/IdiomCatcher-debug.apk`

## Project structure

```
IdiomCatcherAndroid/
├── IdiomCatcher/              # Android UI (Jetpack Compose)
│   └── src/commonMain/      # Screens, components, theme, images
├── core/data/               # Idiom models and category data
├── run.sh                   # Install & launch helper script
└── gradle/                  # Version catalog and wrapper
```

## Tech stack

- Kotlin Multiplatform (Android target only)
- Jetpack Compose Multiplatform
- Material 3
- HorizontalPager for idiom slides

## Related projects

- iOS app: IdiomsCatcher
- Full KMP version: IdiomsCatcher_common

## License

Private project. All rights reserved.
