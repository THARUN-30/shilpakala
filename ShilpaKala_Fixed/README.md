# Shilpa-Kala 🎨
### Digital Portfolio Assistant for Karnataka Artisans

An Android app that helps wood carvers and Gombe makers in Channapatna & Kinnala take professional product photos and share them on WhatsApp/Facebook with "Handmade in Karnataka" branding.

---

## ✅ How to Run in Android Studio

### Step 1 — Prerequisites
| Tool | Required Version |
|------|-----------------|
| Android Studio | Hedgehog (2023.1.1) or newer |
| JDK | 17 (bundled with Android Studio) |
| Android SDK | API 24–34 |
| Device/Emulator | Android 7.0+ (API 24+) |

### Step 2 — Open the Project
1. Open **Android Studio**
2. Click **"Open"** (not "New Project")
3. Browse to the **`ShilpaKala`** folder and click **OK**
4. Wait for Gradle sync to complete (first time takes 2–5 minutes, downloads dependencies)

### Step 3 — Run the App
**On a Physical Device (Recommended for camera):**
1. Enable **Developer Options** on your Android phone
2. Enable **USB Debugging**
3. Connect phone via USB → tap "Allow" on phone
4. In Android Studio, select your device from the dropdown
5. Click the ▶️ **Run** button

**On Emulator (Camera simulated):**
1. In Android Studio → **Device Manager** → Create Virtual Device
2. Choose **Pixel 6** → API 33 → Finish
3. Start emulator → Click ▶️ **Run**

### Step 4 — Using the App
1. **Home Screen** → Tap "📷 Start Capturing Your Product"
2. **Camera Screen** → Grant camera permission → Place product in the guide corners → Tap "Capture"
3. **Details Screen** → Enter your name, product name, wood type, price → Tap "✨ Generate"
4. **Preview Screen** → See your branded photo → Share on WhatsApp/Facebook or Save to Gallery

---

## 📁 Project Structure
```
ShilpaKala/
├── app/src/main/
│   ├── java/com/shilpakala/
│   │   ├── MainActivity.kt          — App entry point, Navigation host
│   │   ├── HomeFragment.kt          — Landing screen
│   │   ├── CameraFragment.kt        — CameraX integration with guide overlay
│   │   ├── GuideOverlayView.kt      — Custom Canvas view for product framing
│   │   ├── DetailsFragment.kt       — Form for artisan/product info
│   │   ├── ImageProcessor.kt        — Bitmap branding (badge, price, text)
│   │   └── PreviewFragment.kt       — Branded photo preview + share/save
│   ├── res/
│   │   ├── layout/                  — XML layouts for each screen
│   │   ├── navigation/nav_graph.xml — Navigation flow between fragments
│   │   ├── values/                  — Colors, strings, themes, dimensions
│   │   └── xml/file_paths.xml       — FileProvider paths for sharing
│   └── AndroidManifest.xml
├── build.gradle                     — Root build config
├── app/build.gradle                 — App dependencies
├── gradle.properties                — JVM and Android settings
└── gradlew / gradlew.bat            — Gradle wrapper scripts
```

---

## 🔧 Key Technologies
- **CameraX** — Camera preview and image capture
- **Canvas / Bitmap** — Heritage badge and price tag overlay
- **Navigation Component** — Fragment navigation
- **Kotlin Coroutines** — Background image processing (no ANR)
- **FileProvider** — Secure file sharing with WhatsApp/Facebook
- **MediaStore API** — Save photos to gallery (Android 10+)
- **Material Components** — UI widgets (Chips, TextInput, Buttons)

---

## ❓ Common Issues & Fixes

| Problem | Fix |
|---------|-----|
| Gradle sync fails | File → Invalidate Caches → Restart |
| Camera not working on emulator | Use a physical device for best results |
| WhatsApp share fails | WhatsApp must be installed on device |
| Photo appears black | Check camera permission is granted in phone Settings |
| Save to Gallery fails | Grant storage permission in phone Settings |

---

## 🌿 Impact
- **Brand India** — Heritage labels enhance perceived value of Karnataka crafts
- **Digital Literacy** — Teaches artisans the power of visual branding  
- **Economic Empowerment** — Enables premium pricing through professional photography
