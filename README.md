<img width="1672" height="941" alt="TravelMate_ Explore the World" src="https://github.com/user-attachments/assets/e686fc51-5735-4890-97d4-a7d04ab7b223" />


## ✈️ TravelMate – Android Travel Discovery App

**TravelMate** is an Android travel discovery application developed using **Java and Android XML layouts**. It helps users explore travel destinations, discover countries, browse different activity categories, view travel information, and save their favorite places.

With an intuitive interface and convenient navigation, TravelMate makes discovering potential travel destinations simple and enjoyable.

## ✨ Features

- 🚀 **Onboarding Experience** – Three-screen introduction for new users.
- 🔐 **Login Interface** – Dedicated login screen.
- 🌍 **Destination Discovery** – Explore countries and travel destinations.
- 🔎 **Country Search** – Search for countries and discover new places.
- 🏝️ **Activity Categories** – Browse destinations across:
  - Beaches
  - Forests
  - Mountains
  - Islands
- 🏨 **Travel Information** – Explore destinations, hotels, attractions, and experiences.
- ❤️ **Favorites Management** – Add and remove favorite destinations.
- 🧭 **Bottom Navigation** – Easily navigate between Home, Search, Favorites, and Profile.

## 🛠️ Tech Stack

| Technology | Purpose |
|---|---|
| Java | Android application development |
| Android SDK | Android platform development |
| XML | User interface layouts |
| Gradle (Kotlin DSL) | Build configuration |
| AndroidX AppCompat | Backward-compatible Android components |
| Material Components | UI components and design elements |
| ConstraintLayout | Responsive layout design |
| RecyclerView | Efficient list and item display |

## 📱 Requirements

- Android Studio
- JDK 17
- Android SDK 36
- Android emulator or physical Android device
- Android API 24 (Android 7.0) or newer

## 🚀 Getting Started

### 1. Clone the Repository

```bash
git clone https://github.com/thisari-hettiarachchi/TravelMate.git
cd TravelMate
```

### 2. Open in Android Studio

- Launch Android Studio.
- Select **Open** and choose the cloned TravelMate project.
- Allow Gradle to sync.
- Make sure Android SDK 36 is installed.

### 3. Run the Application

- Start an Android emulator or connect a physical device.
- Select the `app` run configuration.
- Click **Run** to build and launch TravelMate.

### Alternative: Build Using Gradle

**Linux / macOS**
```bash
./gradlew assembleDebug
./gradlew installDebug
```

**Windows**
```powershell
.\gradlew.bat assembleDebug
.\gradlew.bat installDebug
```

The generated debug APK will be available at:

```text
app/build/outputs/apk/debug/app-debug.apk
```

## 📂 Project Structure

```text
TravelMate/
├── app/
│   └── src/
│       └── main/
│           ├── java/
│           │   └── com/example/travelmate/
│           │       ├── *Activity.java
│           │       ├── FavoriteItem.java
│           │       ├── FavoriteManager.java
│           │       └── FavoritesAdapter.java
│           ├── res/
│           │   ├── drawable/
│           │   ├── layout/
│           │   ├── menu/
│           │   ├── mipmap-*/
│           │   └── values/
│           └── AndroidManifest.xml
├── gradle/
├── build.gradle.kts
├── settings.gradle.kts
└── README.md
```

## 🧪 Testing

Run local unit tests:

```bash
./gradlew test
```

Run Android instrumentation tests using a connected emulator or device:

```bash
./gradlew connectedAndroidTest
```

On Windows, use `.\gradlew.bat` instead of `./gradlew`.

## 💾 Data & Persistence

TravelMate currently uses an in-memory `FavoriteManager` to manage favorite destinations.

- Users can add and remove favorite destinations.
- Favorite items remain available while the application process is active.
- Favorites are cleared when the application is closed or its process is terminated.

**Note:** Permanent favorite storage is not currently implemented.

## 🔮 Future Enhancements

- 💾 Persistent storage for favorite destinations.
- 🗺️ Interactive maps and destination navigation.
- 🌦️ Real-time weather information.
- 🌐 Integration with travel and destination APIs.
- 👤 User profile management.
- ⭐ Destination ratings and reviews.

## 🤝 Contributing

Contributions, suggestions, and improvements are welcome!

1. Fork the repository.
2. Create a feature branch.
3. Commit your changes.
4. Push your branch.
5. Open a Pull Request.

⭐ If you find TravelMate interesting, consider giving the repository a star!

<div align="center">

### ✈️ Explore More. Discover Places. Create Memories.

**Your next adventure starts with TravelMate!** 🌍

Built with ❤️ using Java, Android SDK and XML.

</div>
