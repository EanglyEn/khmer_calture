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

Khmer Culture Explorer is an Android app that works as a pocket guide to the heritage of Cambodia. It brings together **32 hand-picked cultural treasures** in **7 categories**, from the stone towers of Angkor Wat to the sound of the Chapei Dang Veng. Every item has both an English and a Khmer name.

All content is built into the app, so it works **offline**.

## Screenshots

<p align="center">
  <img src="docs/images/screenshots/home.png" alt="Home screen" width="160" />
  <img src="docs/images/screenshots/explore.png" alt="Explore screen with search and filters" width="160" />
  <img src="docs/images/screenshots/detail.png" alt="Detail page for Robam Tep Apsara" width="160" />
  <img src="docs/images/screenshots/festivals.png" alt="Festivals, soonest first" width="160" />
  <img src="docs/images/screenshots/saved.png" alt="Saved items" width="160" />
</p>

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

- **Home:** featured highlights, colourful category tiles, the next upcoming festival, and a "Did you know?" fact that changes daily.
- **Explore:** search by name, Khmer title, place, province, era or tag. Filter by category and by historical period: Pre-Angkorian, Angkorian, Post-Angkorian or Modern.
- **Detail pages:** an overview, why it matters, quick facts (era, place, UNESCO status), details for its type (a temple's builders and style, a dish's ingredients and recipe steps, an instrument's materials and playing method), numbered fun facts, related topics to search, and "More like this".
- **Festival guide:** celebrations sorted by which comes next, with calendar badges. Filter by dry season, monsoon season or the lunar calendar.
- **Saved:** tap the heart on any item to keep it. Saved items stay after the app is closed.
- **Back always works:** every screen is on a back stack, so Back returns to where you came from, and to Home before leaving the app.
- **Built for every screen:** a bottom tab bar on phones; a side navigation rail with the list and details side by side on tablets and foldables.
- **Bilingual:** English and Khmer (ខ្មែរ) names throughout.

## Tech stack

| Area | Library |
|---|---|
| Language | Kotlin |
| UI | Jetpack Compose, Material 3 |
| Navigation | Navigation 3 (typed, saveable back stack) |
| Adaptive layouts | Material 3 Adaptive (list-detail scene strategy for Navigation 3) |
| Architecture | MVVM with `ViewModel`, Kotlin Coroutines, `StateFlow` |
| Dependency injection | Hilt (singleton repositories, assisted injection for screen arguments) |
| Storage | DataStore Preferences (saved items) |
| Testing | JUnit 4, `kotlinx-coroutines-test`, hand-written fakes |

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

There are 59 unit tests covering the data layer, all ViewModels and the navigation rules.

## Project structure

```
app/src/main/java/com/eangly/khmer_calture/
├── KhmerCultureApplication.kt     # @HiltAndroidApp: creates the app-wide dependency container
├── MainActivity.kt                # @AndroidEntryPoint: hosts the Compose app
├── di/                            # Hilt modules: which implementation to inject, singletons
├── data/
│   ├── model/                     # CulturalItem, CultureCategory, HistoricalPeriod, FestivalCalendar
│   └── repository/                # Culture data, saved items (DataStore), today's date
└── ui/
    ├── KhmerCultureApp.kt         # App shell: tab bar / rail, NavDisplay, list-detail on tablets
    ├── navigation/                # Routes, tabs and AppNavigator (back-stack rules)
    ├── components/                # Shared cards, category artwork, empty states
    ├── home/                      # Home screen
    ├── explorer/                  # Search and filters
    ├── detail/                    # Item detail page
    ├── festivals/                 # Festival guide
    ├── saved/                     # Saved items
    └── theme/                     # Khmer gold, silk red and teak colour palette
tools/
└── generate_launcher_icon.py      # Generates the launcher icon
```

### How dependency injection works

Hilt creates one shared (singleton) instance of each repository for the whole app and passes it to the ViewModels that need it:

- `KhmerCultureRepository` → `OfflineKhmerCultureRepository` (the built-in data)
- `FavoritesRepository` → `DataStoreFavoritesRepository` (saved items, on disk)
- `DataStore<Preferences>`, which must be a singleton so two instances never write the same file

Screens get their ViewModel with `hiltViewModel()`. The Detail and Explore ViewModels also receive their navigation arguments (the item id, the starting category or search) through Hilt's assisted injection. Tests create ViewModels directly with fake repositories, without Hilt.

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

- [x] Save favourites between app launches
- [ ] Load photos for each item (Coil); items currently show category artwork
- [ ] Real audio playback for instruments, music and narration
- [ ] Full Khmer-language interface
- [ ] Remove unused dependencies (CameraX, Room, Retrofit and others)

## Author

Made by [EanglyEn](https://github.com/EanglyEn).
