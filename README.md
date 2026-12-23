<div align="center">

<img src="docs/logo.png" alt="App icon" width="110">

# HarrisonWorld Brasil Hub

**A concept app that brings a Japanese publisher's indie games closer to players in Brazil 🇧🇷<br>One Kotlin codebase for Android and iPhone.**

[![Build](https://img.shields.io/github/actions/workflow/status/Jhonathan-Henrique/harrisonworld-brasil-hub/build.yml?branch=main&style=flat-square&logo=githubactions&logoColor=white&label=Android%20%2B%20iOS)](https://github.com/Jhonathan-Henrique/harrisonworld-brasil-hub/actions/workflows/build.yml)
![Kotlin](https://img.shields.io/badge/Kotlin-2.5-7F52FF?style=flat-square&logo=kotlin&logoColor=white)
![Compose Multiplatform](https://img.shields.io/badge/Compose_Multiplatform-1.12-4285F4?style=flat-square&logo=jetpackcompose&logoColor=white)
![Android](https://img.shields.io/badge/Android-minSdk_26-3DDC84?style=flat-square&logo=android&logoColor=white)
![iOS](https://img.shields.io/badge/iOS-16%2B-000000?style=flat-square&logo=apple&logoColor=white)

**English** • [Português](README.pt-BR.md)

[Why it exists](#why-it-exists) • [Screens](#screens) • [Features](#key-features) • [Technical decisions](#technical-decisions) • [Architecture](#architecture) • [How to run](#how-to-run) • [Author](#author)

<img src="docs/cover.png" alt="HarrisonWorld Brasil Hub: game details, home and community screens" width="100%">

### [⬇️ Download the Android APK](https://github.com/Jhonathan-Henrique/harrisonworld-brasil-hub/releases/latest)

</div>

> **Concept prototype, not an official app.** This is an independent project. Game names, artwork and videos belong to HarrisonWorld and the studios. Images are loaded from Steam and YouTube and are not bundled with the app; they appear in this repository only as screenshots.

## Why it exists

[HarrisonWorld](https://www.hsworld.co.jp/) is a Tokyo publisher that takes indie games to players around the world. Its games already have prices in Brazilian reais on Steam, but on December 23, 2026 **none of the 8 titles in the app supported Portuguese**.

| Language | Share of Steam users | In the catalog |
| --- | ---: | --- |
| **Portuguese (Brazil)** | **4.34%** | **No game yet** |
| German | 2.89% | Yes |
| French | 2.44% | Yes |
| Japanese | 2.27% | Yes |

<sub>Source: [Steam Hardware & Software Survey](https://store.steampowered.com/hwsurvey/Steam-Hardware-Software-Survey-Welcome-to-Steam), November 2026.</sub>

The app explores one question: what would it look like if this catalog spoke directly to Brazilian players and creators?

## Screens

<table>
  <tr>
    <td align="center"><img src="docs/screenshots/home.png" width="165" alt="Home with a featured game and prices in reais"><br><sub><b>Home</b></sub></td>
    <td align="center"><img src="docs/screenshots/games.png" width="165" alt="Game list with search and filters"><br><sub><b>Games</b></sub></td>
    <td align="center"><img src="docs/screenshots/detail.png" width="165" alt="Game details with release date, genre and studio"><br><sub><b>Game details</b></sub></td>
    <td align="center"><img src="docs/screenshots/language.png" width="165" alt="Languages card with the request for Portuguese turned on"><br><sub><b>Ask for Portuguese</b></sub></td>
  </tr>
  <tr>
    <td align="center"><img src="docs/screenshots/quiz.png" width="165" alt="Quiz result recommending Skewer Squad"><br><sub><b>Quiz result</b></sub></td>
    <td align="center"><img src="docs/screenshots/videos.png" width="165" alt="Trailers and Shorts from the official channel"><br><sub><b>Videos</b></sub></td>
    <td align="center"><img src="docs/screenshots/player.png" width="165" alt="A vertical Short playing inside the app"><br><sub><b>Shorts in the app</b></sub></td>
    <td align="center"><img src="docs/screenshots/community.png" width="165" alt="Chart of Steam users by language"><br><sub><b>Community</b></sub></td>
  </tr>
</table>

<div align="center"><sub>The interface is in Portuguese because the app is made for Brazilian players. Captured on an Android emulator.</sub></div>

### Same code on both systems

<table align="center">
  <tr>
    <td align="center"><img src="docs/screenshots/home.png" width="220" alt="Home screen on Android"><br><sub><b>Android</b></sub></td>
    <td align="center"><img src="docs/screenshots/iphone.png" width="220" alt="Home screen on the iPhone simulator"><br><sub><b>iPhone</b></sub></td>
  </tr>
</table>

<div align="center"><sub>The iPhone screenshot is taken by GitHub Actions, which builds the app and opens it on a simulator.</sub></div>

## Key features

<table>
<tr>
<th width="50%">For players</th>
<th width="50%">For creators and the publisher</th>
</tr>
<tr>
<td valign="top">

- Prices in reais, updated from Steam when the app opens
- Search, genre filters and saved favorites
- Game pages with screenshots, reviews, languages and DLCs
- Three-question quiz that recommends a game
- Trailers and Shorts that play inside the app
- News translated into Portuguese

</td>
<td valign="top">

- "I want it in Portuguese" button on every game
- Steam language chart with the source one tap away
- Ready-to-film scripts for Shorts, Reels and TikTok
- Review key request form for creators (demo: nothing is sent)
- New videos from the official channel show up on their own
- Links to the website, Steam curator page and YouTube

</td>
</tr>
</table>

## Technical decisions

- **One codebase, two platforms:** business rules and interface live in `commonMain`. Only the video player, local storage and entry points are platform code.
- **Works offline:** the app ships with a checked copy of the catalog. Live prices replace it when there is a connection, and the screen always says how fresh the prices are.
- **Color as a fallback:** each game has its own accent color. It draws the diagonal panels and stands in for artwork that has not loaded.
- **Official YouTube player:** videos run in the YouTube embed (`WebView` on Android, `WKWebView` on iOS), straight from the channel, with nothing copied or re-uploaded.
- **Money as integer cents:** prices are never stored as decimals, which avoids rounding errors.
- **One variable font:** wide, heavy titles and regular text come from the same Roboto Flex file.
- **Small download:** R8 takes the APK from 22 MB to under 3 MB.

## Architecture

```mermaid
flowchart LR
    A["androidApp<br/>MainActivity"] --> UI
    I["iosApp<br/>SwiftUI + Xcode"] --> UI
    subgraph S["composeApp / commonMain"]
        UI["Screens<br/>Compose Multiplatform"] <--> ST["HubState<br/>navigation, favorites"]
        ST --> C["Catalog<br/>checked copy"]
        ST <-- live prices --> L["LiveData<br/>Ktor"]
    end
    L --> SW[("Steam<br/>prices in BRL")]
    L --> YT[("YouTube<br/>channel feed")]
```

| Area | What was used |
| --- | --- |
| **Language** | Kotlin 2.5 and Coroutines |
| **Interface** | Compose Multiplatform 1.12 and Material 3 |
| **Network and images** | Ktor 3, kotlinx.serialization and Coil 3 |
| **Platforms** | Android (minSdk 26) and iOS 16+ |
| **Tests** | `kotlin.test`: prices, video feed, filters, catalog links and every quiz path |
| **Build** | Gradle Kotlin DSL, version catalog, Android Gradle Plugin 9 and GitHub Actions |

## Folder structure

```text
composeApp/src/
├── commonMain/kotlin/br/com/hwbrasilhub/   # shared by Android and iOS
│   ├── App.kt                              # navigation and tabs
│   ├── HubState.kt                         # state, favorites and requests
│   ├── data/                               # catalog, live data and quiz
│   ├── theme/                              # colors, type and diagonal shapes
│   └── ui/                                 # screens and components
├── androidMain/ and iosMain/               # video player and storage
└── commonTest/                             # tests

androidApp/                                 # Android entry point and icon
iosApp/                                     # Xcode project (Swift)
```

## How to run

```bash
git clone https://github.com/Jhonathan-Henrique/harrisonworld-brasil-hub.git
```

### Android

**You need:** a recent Android Studio with Android SDK 37.

Open the folder, choose **androidApp** and click **Run ▶**. Or, with JDK 17 or newer:

```bash
./gradlew :androidApp:assembleDebug
```

> If the project is inside a OneDrive folder, the build output goes to `.hwbrasilhub-build` in your user folder, because syncing locks the files and breaks the build.

### iOS

**You need:** a Mac with Xcode 16 or newer, JDK 17+ and the Android SDK, which Gradle uses to configure the project.

1. Open `iosApp/iosApp.xcodeproj` in Xcode.
2. For a physical iPhone, fill in `TEAM_ID` in `iosApp/Configuration/Config.xcconfig`.
3. Choose a simulator or iPhone and click **Run**.

### Tests

```bash
./gradlew :composeApp:testAndroidHostTest
```

## Project status

Working prototype, tested on an Android emulator and opened on a Galaxy S24 Ultra. On iOS, it builds and opens on the iPhone simulator; the other screens have not been tested there yet.

- [x] Android app with live prices and videos
- [x] iOS app building and opening on the simulator
- [ ] Test every screen on a physical iPhone
- [ ] Backend for Portuguese requests and creator applications, which today stay on the device
- [ ] Notifications for launches and sales

## Author

**Jhonathan Henrique** — Software Engineer | Android Developer

[![GitHub](https://img.shields.io/badge/GitHub-Jhonathan--Henrique-181717?style=flat-square&logo=github&logoColor=white)](https://github.com/Jhonathan-Henrique)
[![Portfolio](https://img.shields.io/badge/Portfolio-website-1D4ED8?style=flat-square&logo=googlechrome&logoColor=white)](https://jhonathan-henrique.github.io/jhonathan-portfolio/)

<sub>Roboto Flex is used under the [SIL Open Font License](docs/RobotoFlex-OFL.txt).</sub>
