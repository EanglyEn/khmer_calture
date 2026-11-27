<p align="center">
  <img src="docs/images/logo.png" alt="Khmer Culture logo" width="120" />
</p>

<h1 align="center">Khmer Culture Explorer</h1>
<p align="center"><b>បេតិកភណ្ឌវប្បធម៌ខ្មែរ</b></p>

<p align="center">
  Discover Cambodia's temples, dance, silk, food, music and festivals in English and Khmer.
</p>

<p align="center">
  <img alt="Platform" src="https://img.shields.io/badge/platform-Android%207.0%2B-3DDC84" />
  <img alt="Kotlin" src="https://img.shields.io/badge/Kotlin-2.2-7F52FF" />
  <img alt="Jetpack Compose" src="https://img.shields.io/badge/Jetpack%20Compose-Material%203-4285F4" />
</p>

---

## About

Khmer Culture Explorer is an Android app that works as a pocket guide to the heritage of Cambodia. It brings together **31 hand-picked cultural treasures** in **7 categories**, from the stone towers of Angkor Wat to the sound of the Chapei Dang Veng. Every item has both an English and a Khmer name.

All content is built into the app, so it works **offline**.

## Categories

| | Category | Examples |
|---|---|---|
| 🏛️ | **Architectural Wonders** | Angkor Wat, Bayon, Banteay Srei, Preah Vihear, Sambor Prei Kuk |
| 💃 | **Traditional Dance** | Royal Apsara dance, Lakhon Khol, Robam Trot, Pailin Peacock dance |
| 🎨 | **Fine Arts & Crafts** | Sbek Thom shadow theatre, Khmer silk weaving, silverwork, pottery |
| 👘 | **Traditional Clothing** | Sampot Chang Kben, Sampot Hol, royal ceremonial dress, Krama |
| 🎉 | **Festivals & Ceremonies** | Khmer New Year, Pchum Ben, Water Festival, Royal Ploughing Ceremony |
| 🍲 | **Khmer Cuisine** | Fish Amok, Samlor Korko, Nom Banh Chok, Beef Lok Lak, Kralan |
| 🎵 | **Traditional Instruments** | Roneat Ek, Chapei Dang Veng, Tro Khmer, Kraapeu, Chhing, Skor Thom |

## Features

- **Explorer with search:** search by name, Khmer title, place, province or tag. Filter by category and by historical period: Pre-Angkorian, Angkorian, Post-Angkorian or Modern.
- **Detail pages:** each item has an overview, its cultural significance, fun facts, its location in Cambodia, and specifications for its type. Temples list their builders and architectural style, dishes their ingredients and recipe steps, instruments their materials and playing method.
- **Festival guide:** see when each celebration takes place. Filter by dry season, monsoon season or the lunar calendar.
- **Built for every screen:** a bottom tab bar on phones, and a side navigation rail with the list and details side by side on tablets and foldables.
- **Bilingual:** English and Khmer (ខ្មែរ) names throughout.

## Tech stack

| Area | Library |
|---|---|
| Language | Kotlin |
| UI | Jetpack Compose, Material 3 |
| Adaptive layouts | Material 3 Adaptive (`ListDetailPaneScaffold`) |
| Architecture | MVVM with `ViewModel`, Kotlin Coroutines, `StateFlow` |
| Testing | JUnit 4, `kotlinx-coroutines-test` |

- **Min SDK:** 24 (Android 7.0)
- **Target / compile SDK:** 37
- **Build:** Gradle 9.6 (wrapper included), Android Gradle Plugin 9.5

## Getting started

### Requirements

- [Android Studio](https://developer.android.com/studio) (latest stable version)
- JDK 17 or newer
- Android SDK 37

### Run in Android Studio

1. Clone the repository:
   ```bash
   git clone https://github.com/EanglyEn/khmer_calture.git
   ```
2. Open the `khmer_calture` folder in Android Studio and wait for Gradle sync to finish.
3. Choose a phone or tablet emulator (or a connected device) and press **Run ▶**.

### Build from the command line

```bash
./gradlew assembleDebug
```

The APK is written to `app/build/outputs/apk/debug/app-debug.apk`.

### Run the tests

```bash
./gradlew testDebugUnitTest
```

There are 58 unit tests covering the data layer and all ViewModels.

## Project structure

```
app/src/main/java/com/eangly/khmer_calture/
├── MainActivity.kt                # App entry point
├── data/
│   ├── model/                     # CulturalItem, CultureCategory, HistoricalPeriod, ...
│   └── repository/                # Repository interface + offline sample data
└── ui/
    ├── adaptive/                  # Main app shell: navigation bar/rail, list/detail layout
    ├── categories/                # Categories home screen
    ├── explorer/                  # Search and filters
    ├── detail/                    # Item detail page
    ├── festivals/                 # Festival guide
    ├── player/                    # Audio player screen (UI only, see Roadmap)
    ├── navigation/                # App destinations
    └── theme/                     # Khmer gold, silk red and teak colour palette
tools/
└── generate_launcher_icon.py      # Generates the launcher icon
```

## App icon

The logo shows Angkor Wat at sunrise: five gold lotus-bud towers on a deep silk-red background.

<p align="center">
  <img src="docs/images/icon_preview.png" alt="App icon in round, squircle, legacy, themed and small sizes" />
</p>

All icon files (adaptive, themed for Android 13+, and legacy PNGs for older Android versions) are generated from one Python script. To change the colours or shapes, edit the values at the top of the script and run it from the project root (requires [Pillow](https://pypi.org/project/pillow/)):

```bash
python3 tools/generate_launcher_icon.py app/src/main/res /tmp/icon-preview
```

## Roadmap

- [ ] Load photos for each item (Coil)
- [ ] Real audio playback for instruments, music and narration
- [ ] Save favourites between app launches
- [ ] Full Khmer-language interface
- [ ] Remove unused dependencies (CameraX, Room, Retrofit and others)

## Author

Made by [EanglyEn](https://github.com/EanglyEn).
