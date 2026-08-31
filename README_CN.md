# Android 视频监控 App

基于 Java + MVVM 的 Android 视频监控客户端，支持登录、摄像头分组、实时视频预览、云台控制、对讲。

[English README](README.md)

## 功能

- **登录** — Token 认证，`AuthInterceptor` 自动携带 token 并处理 401
- **摄像头列表** — 按组织分组展示，下拉刷新、搜索
- **视频预览** — 实时预览播放器，支持播放/云台（PTZ）控制/对讲按钮
- **本地缓存** — Room（SQLite）存储摄像头、分组、用户数据
- **模拟数据** — `MockDataProvider` 支持无后端离线开发调试

## 技术栈

- Java 11，Android SDK 36（minSdk 24）
- MVVM 架构：`ViewModel` + `LiveData`（AndroidX Lifecycle）
- Retrofit + OkHttp（日志拦截器）+ Gson
- Room（SQLite ORM）
- Material Design、RecyclerView、SwipeRefreshLayout、ViewPager2

## 项目结构

```
android-video-surveillance/
├── app/
│   └── src/main/java/com/example/surveillance/
│       ├── LoginActivity / MainActivity / CameraListActivity / VideoPreviewActivity
│       ├── AuthRepository / CameraRepository / RetrofitClient / SurveillanceApi
│       ├── entity/          # Camera/Group/User 实体 + DTO
│       ├── greendao/        # Room 数据库与 DAO
│       ├── adapter/         # CameraAdapter、MainPagerAdapter
│       ├── utils/           # Constants、PermissionUtils、PreferencesManager、MockDataProvider
│       └── res/             # 布局与图标（云台/对讲/播放按钮等）
├── gradle/                  # 版本目录（libs.versions.toml）
└── build.gradle / settings.gradle
```

## 运行方式

1. 用 **Android Studio** 打开项目
2. 同步 Gradle（需要 SDK 36）
3. 在 `app/src/main/java/com/example/surveillance/utils/Constants.java` 配置后端服务器地址
4. 运行到真机/模拟器（需要相机和网络权限）
