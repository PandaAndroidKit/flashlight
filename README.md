# Panda Flashlight 🔦

**Panda Flashlight** is a modern, ultra-lightweight, and lightning-fast flashlight application for Android. Designed with efficiency and simplicity in mind, it provides instant illumination without clutter or heavy UI overhead.

---

## 🌟 Key Features & Functions

1. **Instant Toggle on Launch (`MainActivity`)**
   - Tapping the app icon immediately toggles the camera flash (ON/OFF) and exits instantly (`Theme.NoDisplay`). There are no settings screens or unnecessary UI layouts to slow you down.

2. **Quick Settings Control Center Tile (`FlashlightTileService`)**
   - Add the Flashlight tile to your Android Quick Settings panel to turn the light on or off from any screen or app with a single tap.

3. **Interactive Home Screen Widget (`FlashlightWidgetProvider`)**
   - Place a sleek widget on your home screen. It reflects real-time status (`Flashlight ON` / `Flashlight OFF`) with dynamic icons and background styles, and toggles the torch instantly when tapped.

4. **Robust Camera2 API & Real-time State Synchronization (`FlashlightManager`)**
   - Uses Android's modern `CameraManager` API with robust back-camera detection and fallback handling.
   - Registers `TorchCallback` to keep the app UI, Quick Settings Tile, and Widgets synchronized in real-time if the torch state changes from external sources.

5. **Multi-Language Localization**
   - Fully localized strings supporting **English, Turkish, German, Spanish, French, Italian, Japanese, Portuguese, Russian, and Chinese (`zh-rCN`)**.

---

## 📂 Project Architecture

```
app/src/main/java/github/pandaandroidkit/flashlight/
├── FlashlightManager.kt        # Core logic managing Camera2 torch state & synchronization callbacks
├── FlashlightTileService.kt    # Android Quick Settings Tile integration
├── FlashlightWidgetProvider.kt # Home Screen AppWidget provider and click handler
└── MainActivity.kt             # Launcher activity providing instant toggle & auto-finish
```

---

## 🛠️ Technical Specifications

- **Min SDK:** Compatible with modern Android versions.
- **Target / Compile SDK:** Latest Android SDK.
- **Permissions:** `android.permission.CAMERA`
- **Hardware Feature:** `android.hardware.camera.flash` (Required)

---

## 🌐 Git Repository

This project is connected to GitHub:
- **Repository URL:** [https://github.com/PandaAndroidKit/flashlight.git](https://github.com/PandaAndroidKit/flashlight.git)

---

## 📄 License

[MIT License](LICENSE)
