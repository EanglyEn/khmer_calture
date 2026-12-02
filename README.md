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
  <a href="https://github.com/EanglyEn/khmer_calture/actions/workflows/ci.yml"><img alt="CI" src="https://github.com/EanglyEn/khmer_calture/actions/workflows/ci.yml/badge.svg" /></a>
  <img alt="Jetpack Compose" src="https://img.shields.io/badge/Jetpack%20Compose-Material%203-4285F4" />
</p>

---

## About

Khmer Culture Explorer is an Android app that works as a pocket guide to the heritage of Cambodia. It brings together **43 hand-picked cultural treasures** in **10 categories**, from the stone towers of Angkor Wat to the sound of the Chapei Dang Veng. Every item has both an English and a Khmer name.

Every item has a **real photo**. Photos, text and audio are all built into the app, so it works fully **offline** (only the map, song search and sign-in use the internet).

## Screenshots

<p align="center">
  <img src="docs/images/screenshots/home.png" alt="Home screen" width="160" />
  <img src="docs/images/screenshots/explore.png" alt="Explore screen with search and filters" width="160" />
  <img src="docs/images/screenshots/detail.png" alt="Detail page for Robam Tep Apsara" width="160" />
  <img src="docs/images/screenshots/festivals.png" alt="Festivals, soonest first" width="160" />
  <img src="docs/images/screenshots/wishlist.png" alt="Wishlist" width="160" />
</p>

## Categories

| | Category | Examples |
|---|---|---|
| 🏛️ | **Architectural Wonders** | Angkor Wat, Bayon, Banteay Srei, Preah Vihear, Sambor Prei Kuk, Koh Ker, Ta Prohm |
| 💃 | **Traditional Dance** | Royal Apsara dance, Lakhon Khol, Robam Trot, Pailin Peacock dance |
| 🎨 | **Fine Arts & Crafts** | Sbek Thom shadow theatre, Khmer silk weaving, silverwork, pottery |
| 👘 | **Traditional Clothing** | Sampot Chang Kben, Sampot Hol, royal ceremonial dress, Krama |
| 🎉 | **Festivals & Ceremonies** | Khmer New Year, Pchum Ben, Water Festival, Royal Ploughing Ceremony |
| 🍲 | **Khmer Cuisine** | Fish Amok, Samlor Korko, Nom Banh Chok, Beef Lok Lak, Kralan |
| 🎵 | **Traditional Instruments** | Roneat Ek, Chapei Dang Veng, Tro Khmer, Kraapeu, Chhing, Skor Thom |
| 🥋 | **Martial Arts & Sports** | Kun Lbokator, Kun Khmer, Teanh Prot (tug of war) |
| 📜 | **Language & Literature** | Khmer script, Reamker |
| 🙏 | **Beliefs & Customs** | Sampeah greeting, Khmer wedding, Neak Ta & spirit houses, monks & pagoda life |

## Features

- **Modern look:** an Angkor Wat photo header on Home, soft gold gradients with a faint Khmer flower-lattice pattern behind every screen, one calm gold-and-bronze palette (categories differ by icon, not colour), and a solid tab bar that stays smooth on mid-range phones.
- **Home:** a "Recently viewed" row to pick up where you left off, featured highlights, photo category tiles, the next upcoming festival, and a "Did you know?" fact that changes daily.
- **Explore:** search by name, Khmer title, place, province, era or tag. Filter by category and by historical period: Pre-Angkorian, Angkorian, Post-Angkorian or Modern.
- **Real photos:** every temple, dance, dish, festival and instrument has a photo of the real thing, credited on its page.
- **Detail pages:** an overview, why it matters, quick facts (era, place, UNESCO status), details for its type (a temple's builders and style, a dish's ingredients and recipe steps, an instrument's materials and playing method), numbered fun facts, related topics to search, and "More like this".
- **Festival guide:** celebrations sorted by which comes next, with calendar badges. Filter by dry season, monsoon season or the lunar calendar. Turn on **festival reminders** in Settings for a notification 3 days before Khmer New Year, the Royal Ploughing Ceremony, Pchum Ben and the Water Festival (dates are calculated for any year with the Khmer lunar calendar, checked against the published holidays for 2022–2027; officially announced dates in `FestivalDates.kt` take priority, so add each year's official dates when the government publishes them).
- **Wishlist:** tap the heart on any item to add it to your wishlist. It stays after the app is closed.
- **Back always works:** every screen is on a back stack, so Back returns to where you came from, and to Home before leaving the app.
- **Built for every screen:** a bottom tab bar on phones; a side navigation rail with the list and details side by side on tablets and foldables.
- **Color themes:** pick Khmer Gold, Silk Red, Mekong Blue or Emerald Green in Settings (⚙️ on Home). The whole app follows one calm accent color, in light and dark mode, and the choice is remembered.
- **Styles:** pick Angkor Classic, Royal Silk, Temple Stone, Modern Minimal or Liquid Glass in Settings. A style changes the whole look, not just colours: the background art (flower lattice, silk weave, carved stone or plain), corner shapes, cards (glassy, raised, outlined or flat), the Home header (photo, patterned banner or plain), the tab bar, title fonts and icons. Any style works with any colour theme. Liquid Glass has see-through cards and a floating frosted tab bar: real blur on Android 12+ phones with at least 4 GB of memory, nearly solid glass without blur on older or low-memory phones, so it stays smooth everywhere.
- **Light or dark, and text size:** choose Auto (follow the phone), Light or Dark, and Normal, Large or Larger text in Settings. Larger text helps with Khmer script; it adds to the phone's own font size.
- **Quiz:** 10 questions from the collection (guess the photo, the category, the Khmer name); your best score is saved.
- **Map:** every place on an OpenStreetMap map of Cambodia; tap a pin for its card. On a detail page, "Open in Maps" opens the place in your maps app.
- **Khmer phrases:** everyday phrases in Khmer script, with pronunciation and meaning; a speaker button reads them aloud if the phone has a Khmer voice.
- **Share as a picture:** share any item as a picture card (photo, both names, short description) to Telegram, Facebook and other apps.
- **Learning progress:** mark items as learned; Home shows how many you have learned in each category.
- **Khmer songs:** search any Khmer song by title or singer (or tap a suggestion like Pinpeat, Chapei Dang Veng or Sinn Sisamouth) and play it inside the app in YouTube's official player. Instrument and dance pages have a "Listen on YouTube" button.
- **Optional Google sign-in:** sign in with Google in Settings to back up your wishlist, learned items and best quiz score and keep them the same on all your phones. Everything works without signing in. You can sign out or delete the account (and its cloud copy) at any time.
- **Forgiving search:** finds Khmer words however they are spelled in English (Pchum or Phchum Ben, krama or kroma, Bokator).
- **About & privacy:** version, credits for every photo, libraries used, and the [privacy policy](PRIVACY.md) (no personal data is collected unless you choose to sign in).
- **English or Khmer (ខ្មែរ):** switch the whole interface in Settings (⚙️ on Home) (or, on Android 13+, in Settings → Apps → Khmer Culture → Language). Item and category names appear in both languages, the chosen one first. Descriptions, "why it matters" and fun facts are in Khmer too (first draft in `KhmerTranslations.kt`, to be reviewed by a native speaker); detail values such as ingredients and recipe steps are translated too.

## Tech stack

| Area | Library |
|---|---|
| Language | Kotlin |
| UI | Jetpack Compose, Material 3 |
| Navigation | Navigation 3 (typed, saveable back stack) |
| Adaptive layouts | Material 3 Adaptive (list-detail scene strategy for Navigation 3) |
| Architecture | MVVM with `ViewModel`, Kotlin Coroutines, `StateFlow` |
| Dependency injection | Hilt (singleton repositories, assisted injection for screen arguments) |
| Images | Coil (one shared, Hilt-provided image loader with memory and disk cache) |
| Map | osmdroid with OpenStreetMap tiles (no API key needed) |
| Storage | DataStore Preferences (wishlist and settings) |
| Reminders | WorkManager (festival reminder notifications) |
| Songs | YouTube Data API v3 (search) and android-youtube-player (YouTube's official IFrame player) |
| Sign-in & sync | Firebase Authentication (Google, via Android Credential Manager) and Cloud Firestore |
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

Debug builds are called **Khmer Culture Dev** and use the app ID `com.eangly.khmer_calture.debug`, so they install beside the release (Google Play) version without replacing it or its data.

### Build from the command line

```bash
./gradlew assembleDebug
```

The APK is written to `app/build/outputs/apk/debug/app-debug.apk`.

### Set up Google sign-in (Firebase)

The app builds and runs without this; the Account section in Settings then says sign-in isn't set up. To turn it on:

1. Create a project at the [Firebase console](https://console.firebase.google.com/) and add an **Android app** with the package name `com.eangly.khmer_calture`. Add a second Android app with `com.eangly.khmer_calture.debug` too: debug builds use that ID so they can be installed beside the release version, and the build needs both in `google-services.json`.
2. Add your app's **SHA-1 fingerprints** to that Android app in Firebase (Project settings → Your apps). Get the debug one with:
   ```bash
   ./gradlew signingReport
   ```
   Also add the SHA-1 of your release key, and, once the app is on Google Play, the one from Play Console → App integrity → App signing.
3. Download **google-services.json** and put it in the `app/` folder (git ignores it).
4. In Firebase: **Authentication** → Sign-in method → enable **Google**.
5. In Firebase: **Firestore Database** → create a database, then open **Rules**, paste the contents of [`firestore.rules`](firestore.rules) and publish. They let each user read and write only their own data.
6. Rebuild the app. Settings now shows **Sign in with Google**.

Each signed-in user's data is one Firestore document, `users/{uid}`, with their wishlist, learned items and best quiz score.

### Set up song search (YouTube)

Without this the app builds and runs; the Songs screen says search isn't set up. Playing songs needs no key, only searching does.

1. In [Google Cloud console](https://console.cloud.google.com/), create (or pick) a project and enable **YouTube Data API v3**.
2. Under **APIs & Services → Credentials**, create an **API key**. Restrict it: *Application restrictions* → **Android apps**, adding `com.eangly.khmer_calture` and `com.eangly.khmer_calture.debug` with their SHA-1 fingerprints (see the Firebase steps for how to get them); *API restrictions* → **YouTube Data API v3**. The app sends its package name and fingerprint with each search, so a key copied out of the APK is useless elsewhere.
3. Add the key to `local.properties` in the project folder (git ignores this file):
   ```properties
   youtube.api.key=YOUR_KEY
   ```
   For CI, add it as a repository secret named `YOUTUBE_API_KEY` instead (optional; CI builds fine without it).
4. Rebuild the app.

**Quota:** the free quota is 10,000 units a day, and each search costs 100, so about **100 searches a day across all users**. The app saves quota by only searching when you press search or tap a suggestion, and by remembering results for the session. If the app becomes popular, ask Google for more quota (Google Cloud console → YouTube Data API v3 → Quotas); this requires a short compliance review of the app.

YouTube's terms apply: songs play only in YouTube's player, not in the background, and YouTube may show ads.

### Build a signed release (for Google Play)

1. Create your own release key once, from the project folder (keep the file and passwords safe: Google Play needs the same key for every update):
   ```bash
   keytool -genkeypair -v -keystore khmer-culture-release.jks -alias khmer-culture -keyalg RSA -keysize 4096 -validity 10000
   ```
   (`keytool` comes with Android Studio, in `<Android Studio>/jbr/bin`.)
2. Copy `keystore.properties.example` to `keystore.properties` and fill in your passwords. Both files are ignored by git.
3. Build the bundle for Google Play:
   ```bash
   ./gradlew bundleRelease
   ```
   It is written to `app/build/outputs/bundle/release/app-release.aab`.

The privacy policy for the store listing is in [PRIVACY.md](PRIVACY.md).

### Run the tests

```bash
./gradlew testDebugUnitTest
```

There are 122 unit tests covering the data layer, all ViewModels, the navigation rules, the Khmer lunar calendar and festival reminder dates, sign-in and sync, the styles, and that every English text and every item has a Khmer translation.

They also run automatically on GitHub for every push and pull request ([CI workflow](.github/workflows/ci.yml)); each run attaches the built debug APK, which you can download from the run's page under **Artifacts**.

## Translations

All on-screen text lives in string resources: English in `app/src/main/res/values/strings.xml`, Khmer in `app/src/main/res/values-km/strings.xml`. When you add a string, add it to both files; the `TranslationsTest` unit test fails if one is missing.

## Project structure

```
app/src/main/java/com/eangly/khmer_calture/
├── KhmerCultureApplication.kt     # @HiltAndroidApp: creates the app-wide dependency container
├── MainActivity.kt                # @AndroidEntryPoint: hosts the Compose app
├── di/                            # Hilt modules: which implementation to inject, singletons
├── data/
│   ├── model/                     # CulturalItem, CultureCategory, HistoricalPeriod, FestivalCalendar
│   └── repository/                # Culture data, wishlist (DataStore), today's date
└── ui/
    ├── KhmerCultureApp.kt         # App shell: tab bar / rail, NavDisplay, list-detail on tablets
    ├── navigation/                # Routes, tabs and AppNavigator (back-stack rules)
    ├── account/                   # Account section: Google sign-in, sign out, delete account
    ├── settings/                  # Settings sheet: color theme and language
    ├── language/                  # In-app language switch and bilingual helpers
    ├── components/                # Shared cards, category artwork, empty states
    ├── home/                      # Home screen
    ├── explorer/                  # Search and filters
    ├── detail/                    # Item detail page
    ├── festivals/                 # Festival guide
    ├── wishlist/                  # Wishlist
    └── theme/                     # Warm neutral palette + the four color themes
tools/
└── generate_launcher_icon.py      # Generates the launcher icon
```

### How dependency injection works

Hilt creates one shared (singleton) instance of each repository for the whole app and passes it to the ViewModels that need it:

- `KhmerCultureRepository` → `OfflineKhmerCultureRepository` (the built-in data)
- `WishlistRepository` → `DataStoreWishlistRepository` (the wishlist, on disk)
- `SettingsRepository` → `DataStoreSettingsRepository` (color theme, on disk)
- `DataStore<Preferences>`, which must be a singleton so two instances never write the same file
- Coil's `ImageLoader`, so all photos share one memory and disk cache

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

- [x] Wishlist kept between app launches
- [x] Real photos for every item, built into the app for offline use
- [x] Audio player (Kun Khmer fight music so far)
- [ ] More free recordings for instruments, Smot and narration
- [x] Khmer-language interface (menus, buttons, labels)
- [x] Translate item descriptions and facts into Khmer (native-speaker review still needed)
- [x] Translate detail values (builders, ingredients, materials) into Khmer
- [x] Festival reminders
- [ ] Add festival dates for 2028 and later once announced
- [x] Remove unused dependencies (CameraX, Room, Retrofit and others)

## Photo credits

All photos come from [Wikimedia Commons](https://commons.wikimedia.org/) and are built into the app (resized to at most 960 px, WebP, in `app/src/main/assets/photos/`). They are used under their licences: the app credits every photographer, licence and source in **About & credits**, and pictures shared from the app carry the credit when the licence requires it. Resized CC BY-SA photos stay under CC BY-SA.

To replace a photo, put a new `<item id>.webp` in `app/src/main/assets/photos/` and update that item's `imageCredit` in `KhmerCultureSampleData.kt`.

<details>
<summary>Show all 43 photo credits</summary>

| Item | Photographer / source | Licence |
|---|---|---|
| Angkor Wat | [Bjørn Christian Tørrissen](https://commons.wikimedia.org/wiki/File:Angkor_Wat.jpg) | CC BY-SA 4.0 |
| Bayon Temple | [Diego Delso](https://commons.wikimedia.org/wiki/File:Bayon,_Angkor_Thom,_Camboya,_2013-08-17,_DD_37.JPG) | CC BY-SA 3.0 |
| Banteay Srei | [Tsui](https://commons.wikimedia.org/wiki/File:Banteay_Srei_full2.jpg) | CC BY-SA 3.0 |
| Preah Vihear Temple | [PsamatheM](https://commons.wikimedia.org/wiki/File:03_Prasat_Preah_Vihear-nX-06478.jpg) | CC BY-SA 4.0 |
| Sambor Prei Kuk | [Pierre André](https://commons.wikimedia.org/wiki/File:Sambor_Prei_Kuk_N16_(2)_en_2014.jpg) | CC BY-SA 4.0 |
| Robam Tep Apsara | [Apsara dancer](https://commons.wikimedia.org/wiki/File:Apsara_Cambodia12.jpg) | CC0 |
| Lakhon Khol Wat Svay Andet | [Nara1989](https://commons.wikimedia.org/wiki/File:Cambodian_Lakhon_Khol_C.20th_Century.jpg) | Public domain |
| Robam Trot | [Thyreach01](https://commons.wikimedia.org/wiki/File:Trot_Dances.jpg) | CC BY-SA 4.0 |
| Robam Kngaek Pailin | [Marcin Konsek](https://commons.wikimedia.org/wiki/File:2016_Phnom_Penh,_Tradycyjny_Kambod%C5%BCa%C5%84ski_Pokaz_Ta%C5%84ca_(076).jpg) | CC BY-SA 4.0 |
| Sbek Thom Shadow Theater | [Daderot](https://commons.wikimedia.org/wiki/File:Rama_removes_the_arrow_that_wounded_Laksmana,_Nang_Sbek,_Cambodia_-_Museu_do_Oriente_-_Lisbon,_Portugal_-_DSC06803.JPG) | CC0 |
| Khmer Golden Silk Weaving (Hol & Pidau) | [MoonsMoon](https://commons.wikimedia.org/wiki/File:Khmer_silk_weaving_golden.jpg) | CC BY 4.0 |
| Khmer Silverware Crafting | [MoonsMoon](https://commons.wikimedia.org/wiki/File:Download~2_Apsara_motif_silver_Khmer_Cambodian_kbach.jpg) | CC BY 4.0 |
| Kampong Chhnang Earthenware | [Kiensvay](https://commons.wikimedia.org/wiki/File:Cambodian_pottery_on_cow_cart.JPG) | CC BY-SA 3.0 |
| Sampot Chang Kben | [Emile Gsell](https://commons.wikimedia.org/wiki/File:Emile-gsell-femme-cambodgienne-1_6de777ed4c5f4948fc8924edc23620f8.webp) | Public domain |
| Khmer Krama | [Ik T](https://commons.wikimedia.org/wiki/File:Krama_-_%E3%81%8A%E5%9C%9F%E7%94%A3%E3%81%AB%E8%B2%B7%E3%81%A3%E3%81%9F%E3%82%AF%E3%83%AD%E3%83%9E%E3%83%BC%EF%BC%88%E3%83%9E%E3%83%95%E3%83%A9%E3%83%BC%EF%BC%89.jpg) | CC BY 2.0 |
| Sampot Hol | [Hiart](https://commons.wikimedia.org/wiki/File:Woman%27s_hip_wrapper_from_Cambodia,_Honolulu_Museum_of_Art_11104.1.JPG) | CC0 |
| Chut Preah Reach Pithi | [dalbera](https://commons.wikimedia.org/wiki/File:Traditional_clothes_Cambodian_queen_Phnom_Penh.jpg) | CC BY 2.0 |
| Choul Chnam Thmey | [Dethsovann002](https://commons.wikimedia.org/wiki/File:Khmer_New_Year_Sand_Hill_Ceremony.jpg) | CC BY-SA 4.0 |
| Phchum Ben (Ancestors' Day) | [Wikikh1](https://commons.wikimedia.org/wiki/File:Pchum_Ben_Day_-_Bay_Ben.jpg) | Public domain |
| Bon Om Touk (Water & Moon Festival) | [Codas](https://commons.wikimedia.org/wiki/File:Water_festival_in_Phnom_Penh_16.jpg) | CC BY-SA 4.0 |
| Preah Reach Pithi Chrot Preah Neangkoal | [United States Embassy Phnom Penh, Cambodia photo by Un Yarat](https://commons.wikimedia.org/wiki/File:26630682203_86a6494b44_o_-_Copy.jpg) | Public domain |
| Fish Amok | [sharonang](https://commons.wikimedia.org/wiki/File:Fish_Amok_with_Rice.jpg) | CC0 |
| Samlor Korko | [Mx. Granger](https://commons.wikimedia.org/wiki/File:Samlor_Korko_Khmer_at_Peace_Cafe.jpg) | CC0 |
| Nom Banh Chok | [Thomas Wanhoff from Siem Reap, Cambodia](https://commons.wikimedia.org/wiki/File:Num_Banh_Chok.jpg) | CC BY-SA 2.0 |
| Beef Lok Lak | [Stefan Fussan](https://commons.wikimedia.org/wiki/File:Cambodian_Lok_Lak.jpg) | CC BY-SA 3.0 |
| Kralan Sticky Rice | [Bahnfrend](https://commons.wikimedia.org/wiki/File:Roadside_kralan_vendor,_Siem_Reap_Province,_2018_(01).jpg) | CC BY-SA 4.0 |
| Roneat Ek | [Emile Gsell](https://commons.wikimedia.org/wiki/File:Roneat_Ek.jpg) | Public domain |
| Chapei Dang Veng | [Émile Gsell (1838-1879)](https://commons.wikimedia.org/wiki/File:Cambodian_musician_playing_Chapey,_1880.jpg) | Public domain |
| Tro Khmer | [Emile Gsell](https://commons.wikimedia.org/wiki/File:Emile_gsell_cambodian_woman.jpg) | Public domain |
| Kraapeu (Crocodile Zither) | [Turaids](https://commons.wikimedia.org/wiki/File:Krapeu_(Sounds_of_Angkor).jpg) | CC BY-SA 4.0 |
| Chhing Finger Cymbals | [Paul_012](https://commons.wikimedia.org/wiki/File:Ching_(musical_instrument).jpg) | CC BY-SA 3.0 |
| Skor Thom Barrel Drums | [Turaids](https://commons.wikimedia.org/wiki/File:Skor_thom_(Sounds_of_Angkor).jpg) | CC BY-SA 4.0 |
| Koh Ker | [Arian Zwegers](https://commons.wikimedia.org/wiki/File:Koh_Ker,_Prasat_Thom_(6225843693).jpg) | CC BY 2.0 |
| Ta Prohm | [David Sim](https://commons.wikimedia.org/wiki/File:Tree_roots_and_temple,_Ta_Prohm,_Angkor,_Cambodia.jpg) | CC BY 2.0 |
| Kun Lbokator | [Labokatorkh](https://commons.wikimedia.org/wiki/File:Bokator_1920_(MMA).jpg) | Public domain |
| Kun Khmer | [Ian Taylor](https://commons.wikimedia.org/wiki/File:Cambodia_Kun_Khmer_Battambang_2006_Ian_Taylor_01.jpg) | CC BY 4.0 |
| Teanh Prot (Tug of War) | [Michael Gunther](https://commons.wikimedia.org/wiki/File:Asura_West_Causeway_Preah_Khan_Angkor1012.jpg) | CC BY-SA 4.0 |
| Khmer Script | [Petr Ruzicka](https://commons.wikimedia.org/wiki/File:Ancient_Khmer_script.jpg) | CC BY 2.0 |
| Reamker | [Pierre André](https://commons.wikimedia.org/wiki/File:Silver_pagoda,_Phnom_Penh_Fresques_du_Ramayana.jpg) | CC BY-SA 4.0 |
| Sampeah Greeting | [n ole](https://commons.wikimedia.org/wiki/File:Sampeah.jpg) | CC BY 2.0 |
| Khmer Wedding | [Ttee9898](https://commons.wikimedia.org/wiki/File:Traditional_Khmer_wedding_dress.jpg) | CC0 |
| Neak Ta & Spirit Houses | [SOPHEAP92](https://commons.wikimedia.org/wiki/File:The_spirit_house.jpg) | CC BY-SA 4.0 |
| Monks & Pagoda Life | [Mark J. Sebastian](https://commons.wikimedia.org/wiki/File:Monks_in_Cambodia.jpg) | CC BY-SA 2.0 |

</details>

## Author

Made by [EanglyEn](https://github.com/EanglyEn).
