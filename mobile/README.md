# Mobile App - Trao Đổi Quần Áo Cũ (Android)

## Cấu trúc thư mục

```
mobile/app/src/main/
├── java/com/app/clothexchange/
│   ├── data/
│   │   ├── api/          # API service & config
│   │   ├── local/        # PreferencesManager
│   │   ├── model/        # Data models
│   │   └── repository/   # Data repositories
│   ├── ui/
│   │   ├── auth/         # Login, Register
│   │   ├── main/         # MainActivity & Fragments
│   │   ├── product/      # Product activities
│   │   ├── chat/         # Chat activity
│   │   ├── profile/      # Profile activity
│   │   └── splash/       # Splash screen
│   ├── viewmodel/        # ViewModels
│   ├── utils/            # Extensions, Resource
│   └── ClothExchangeApp.kt
├── res/
│   ├── layout/           # XML layouts
│   ├── values/           # Strings, colors, themes
│   └── menu/             # Navigation menu
└── AndroidManifest.xml
```

## Công nghệ sử dụng

- **Kotlin** - Programming language
- **MVVM Architecture** - Design pattern
- **ViewModel & LiveData** - Lifecycle aware components
- **Coroutines** - Asynchronous programming
- **Retrofit** - REST API client
- **Room** - Local database
- **Glide** - Image loading
- **Socket.io** - Real-time chat
- **DataStore** - Preferences storage
- **Material Components** - UI components
- **Navigation Component** - Fragment navigation
- **ViewBinding** - View references

## Cấu hình

### API Base URL

Chỉnh sửa trong `ApiConfig.kt`:

```kotlin
// Emulator
private const val BASE_URL = "http://10.0.2.2:3000/api/"

// Thiết bị thật (thay IP của máy tính)
// private const val BASE_URL = "http://192.168.1.XXX:3000/api/"
```

## Permissions

```xml
<uses-permission android:name="android.permission.INTERNET" />
<uses-permission android:name="android.permission.ACCESS_NETWORK_STATE" />
<uses-permission android:name="android.permission.READ_MEDIA_IMAGES" />
<uses-permission android:name="android.permission.CAMERA" />
```

## Build & Run

### Debug Build

```bash
./gradlew assembleDebug
```

### Release Build

```bash
./gradlew assembleRelease
```

### Install on Device

```bash
./gradlew installDebug
```

## Màn hình chính

1. **Splash** - Kiểm tra auth status
2. **Login/Register** - Đăng nhập/đăng ký
3. **Home** - Danh sách sản phẩm
4. **Product Detail** - Chi tiết sản phẩm
5. **Add Product** - Thêm sản phẩm mới
6. **Favorites** - Sản phẩm yêu thích
7. **Chat** - Danh sách trò chuyện
8. **Profile** - Thông tin cá nhân

## Dependencies

Xem chi tiết trong `app/build.gradle`

## Minimum SDK

- minSdk: 24 (Android 7.0)
- targetSdk: 34 (Android 14)
- compileSdk: 34












