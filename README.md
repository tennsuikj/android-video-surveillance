# Android Video Surveillance App

An Android video surveillance client built with Java + MVVM. Login, camera grouping, live video preview, PTZ control, and intercom.

[中文版 README](README_CN.md)

## Features

- **Login** — token-based auth with `AuthInterceptor` (auto-attach token, 401 handling)
- **Camera list** — group by organization, pull-to-refresh, search
- **Video preview** — live preview player with playback / PTZ (pan-tilt-zoom) control / intercom buttons
- **Local cache** — Room (SQLite) for cameras, groups, and users
- **Mock data** — `MockDataProvider` for offline development

## Tech Stack

- Java 11, Android SDK 36 (minSdk 24)
- MVVM: `ViewModel` + `LiveData` (AndroidX Lifecycle)
- Retrofit + OkHttp (logging interceptor) + Gson
- Room (SQLite ORM)
- Material Design, RecyclerView, SwipeRefreshLayout, ViewPager2

## Project Structure

```
android-video-surveillance/
├── app/
│   └── src/main/java/com/example/surveillance/
│       ├── LoginActivity / MainActivity / CameraListActivity / VideoPreviewActivity
│       ├── AuthRepository / CameraRepository / RetrofitClient / SurveillanceApi
│       ├── entity/          # Camera/Group/User entities + DTOs
│       ├── greendao/        # Room database & DAOs
│       ├── adapter/         # CameraAdapter, MainPagerAdapter
│       ├── utils/           # Constants, PermissionUtils, PreferencesManager, MockDataProvider
│       └── res/             # Layouts, drawables (PTZ/intercom/playback icons)
├── gradle/                  # Version catalog (libs.versions.toml)
└── build.gradle / settings.gradle
```

## How to Run

1. Open the project in **Android Studio**
2. Sync Gradle (SDK 36 required)
3. Configure the server address in `app/src/main/java/com/example/surveillance/utils/Constants.java`
4. Run on a device/emulator (needs camera & network permissions)
