# A221017_MuhammadIqmalHaikal_SirIzwan_Project2

> LapauApp — An Android application aligned with UN SDG 2 Zero Hunger

[![Kotlin](https://img.shields.io/badge/Kotlin-2.2.10-7F52FF?logo=kotlin&logoColor=white)](https://kotlinlang.org/)
[![Compose](https://img.shields.io/badge/Jetpack%20Compose-2026.02-4285F4?logo=jetpackcompose&logoColor=white)](https://developer.android.com/jetpack/compose)
[![Firebase](https://img.shields.io/badge/Firebase-Firestore-FFCA28?logo=firebase&logoColor=black)](https://firebase.google.com/)
[![SDG](https://img.shields.io/badge/UN%20SDG-2%20Zero%20Hunger-E5243B)](https://sdgs.un.org/goals/goal2)

---

## Student Information

| Field | Value |
|---|---|
| **Name** | Muhammad Iqmal Haikal bin Mansor |
| **Matric No.** | A221017 |
| **Programme** | Information Technology |
| **Instructor** | Sir Izwan |
| **Project** | Project 2 — Advanced Data, APIs, and Sensor Integration |

---

## Project Description

LapauApp is an Android mobile application that addresses food waste and hunger by combining food ordering with community donation features. Built progressively across two projects and five labs, it demonstrates a complete production-ready architecture covering local persistence, cloud integration, REST API consumption, and on-device sensor usage.

The app turns everyday food orders into measurable social impact — every three items ordered funds one meal for someone in need. Users can also scan food barcodes to track items in a personal fridge, look up live product details from the OpenFoodFacts database, and donate surplus food to a real-time community food bank powered by Firebase Firestore.

---

## SDG Theme

**UN Sustainable Development Goal 2 — Zero Hunger**

> "End hunger, achieve food security and improved nutrition and promote sustainable agriculture."

LapauApp contributes to this goal through three mechanisms:

1. **Automatic meal donations** — every three items in a cart funds one community meal
2. **Community food sharing** — surplus food shared in real time across users
3. **Personal waste prevention** — fridge tracking with expiry warnings reduces individual food waste

---

## Features

### Core Application
- Splash screen with branded onboarding flow
- Food ordering with category filtering (Burger, Pizza, Dessert, Drink)
- Interactive shopping cart with quantity controls
- Order calculator with delivery fees, service charges, SST, and automatic donations
- Profile management with role-based user data
- Multi-screen navigation across 14 destinations

### Project 2 Advanced Features

#### Local Persistence — Room Database
- `DonationEntity` and `FridgeItem` entities stored in SQLite
- DAO interfaces with `@Insert`, `@Query`, `@Delete` operations
- Repository pattern connecting ViewModel to DAO
- `Flow<List<>>` for reactive UI updates
- Data survives app restarts permanently

#### Cloud Integration — Firebase Firestore
- Real-time `community_donations` collection
- Snapshot listener for live UI updates across devices
- Donations sync from device to cloud and back
- Data persists across reinstalls (not tied to local device)

#### Internet Data — Retrofit REST API
- OpenFoodFacts API integration via Retrofit
- Live product lookups by barcode
- Async fetching with coroutines and suspend functions
- Coil image loading for product photos

#### Hardware Sensor — CameraX and ML Kit
- On-device barcode scanning with ML Kit
- Runtime camera permission handling
- Auto-detection of EAN-13, UPC, and ISBN codes
- Automatic API call triggered on successful scan

---

## Tech Stack

| Layer | Technology |
|---|---|
| Language | Kotlin 2.2.10 |
| UI Framework | Jetpack Compose (BOM 2026.02.01) |
| Architecture | MVVM + Repository Pattern |
| Local Database | Room 2.7.1 with KSP |
| Cloud Database | Firebase Firestore |
| Networking | Retrofit 2.9.0 + OkHttp 4.12.0 |
| Image Loading | Coil 2.5.0 |
| Camera | CameraX 1.3.1 |
| Barcode Scanning | ML Kit Barcode 17.2.0 |
| Permissions | Accompanist 0.32.0 |
| Async | Kotlin Coroutines + Flow + StateFlow |
| Navigation | Navigation Compose 2.7.7 |

---

## Setup Instructions

### Prerequisites

- Android Studio Hedgehog or newer
- JDK 11 or higher
- Android device or emulator running API 26 or above (Android 8.0+)
- Physical Android device required for camera testing
- Internet connection for API calls and Firebase sync

### Installation

```bash
# Clone the repository
git clone https://github.com/MalKal3105/A221017_MuhammadIqmalHaikal_SirIzwan_Project2.git

# Open in Android Studio
cd A221017_MuhammadIqmalHaikal_SirIzwan_Project2
```

### Firebase Configuration

The Firebase configuration file (`google-services.json`) is required to enable cloud features:

1. Create a Firebase project at [Firebase Console](https://console.firebase.google.com/)
2. Add an Android app with package name `com.example.lapauapp`
3. Download `google-services.json`
4. Place the file inside the `app/` folder
5. Enable Cloud Firestore in test mode
6. Set security rules to allow read/write for testing

### Build and Run

```bash
# Sync Gradle
./gradlew --refresh-dependencies

# Build the project
./gradlew assembleDebug

# Run on connected device
./gradlew installDebug
```

Or simply open the project in Android Studio and click the Run button (Shift+F10).

---

## App Architecture

```
UI Layer (Jetpack Compose)
        ↓
ViewModel (StateFlow)
        ↓
Repository (single source of truth)
        ↓
Data Sources
├── Room Database (local SQLite)
├── Firebase Firestore (cloud)
├── Retrofit (REST API)
└── CameraX + ML Kit (sensor)
```

---

## Project Structure

```
com.example.lapauapp/
├── data/
│   ├── DonationEntity.kt           Room entity for donations
│   ├── FridgeItem.kt               Room entity for fridge items
│   ├── DonationDao.kt              Donation DAO interface
│   ├── FridgeDao.kt                Fridge DAO interface
│   ├── LapauDatabase.kt            Room database singleton
│   ├── DonationRepository.kt       Donation repository
│   ├── FridgeRepository.kt         Fridge repository
│   ├── CommunityDonation.kt        Firestore data model
│   ├── FirebaseRepository.kt       Firebase repository
│   └── FoodProductRepository.kt    API repository
├── network/
│   ├── OpenFoodFactsApi.kt         Retrofit interface
│   ├── OpenFoodFactsResponse.kt    API response models
│   └── RetrofitClient.kt           Retrofit singleton
├── camera/
│   └── BarcodeAnalyzer.kt          ML Kit image analyzer
├── ui/theme/                       Material Design 3 theme
├── FoodViewModel.kt                Main app ViewModel
├── DonationViewModel.kt            Room donations ViewModel
├── FridgeViewModel.kt              Fridge ViewModel
├── CommunityViewModel.kt           Firebase ViewModel
├── FoodProductViewModel.kt         API ViewModel
├── LapauApplication.kt             Application class
└── MainActivity.kt                 Entry point + NavGraph
```

---

## Screens Overview

The application contains 14 screens, well above the minimum 7 required:

| # | Screen | Purpose |
|---|---|---|
| 1 | Splash | Branded launch screen |
| 2 | Onboarding | First-time user introduction |
| 3 | Home | Food ordering with cart |
| 4 | Profile | User information and role |
| 5 | About | Impact summary |
| 6 | Donate | Submit food donation |
| 7 | Donation List | Personal donations (Room) |
| 8 | Impact Calculator | Calculate community impact |
| 9 | Food Aid Locations | Directory of aid centers |
| 10 | Checkout | Order summary and payment |
| 11 | Food Detail | API product lookup |
| 12 | Barcode Scanner | CameraX scanning |
| 13 | My Fridge | Personal fridge (Room) |
| 14 | Community Food Bank | Live donations (Firebase) |

---

## Demonstration

- **Project 2 VSR Video:** [Watch on YouTube](https://youtu.be/YVnVzIQQfos)
- **Project 1 VSR Video:** [Watch on YouTube](https://youtu.be/Fhyd39ulhyg)
- **All Labs:** [e-Portfolio](https://malkal3105.github.io/)

---

## License

This project was created as academic coursework for the Mobile Application Development module. All source code is original work by the author.

---

## Acknowledgements

- **OpenFoodFacts** for the free product database API
- **Google** for Jetpack Compose, Firebase, CameraX, and ML Kit
- **Square** for Retrofit and OkHttp
- **Instructor Sir Izwan** for guidance throughout the coursework
