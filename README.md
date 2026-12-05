<div align="center">

# ⚡ NutriSport

**Multi-Modular Sports Nutrition E-Commerce App for Android & iOS**

Built with **Kotlin Multiplatform (KMP)**, **Compose Multiplatform**, **Firebase**, and **PayPal Checkout**

[![Kotlin](https://img.shields.io/badge/Kotlin-2.3.21-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white)](https://kotlinlang.org/)
[![Compose Multiplatform](https://img.shields.io/badge/Compose_Multiplatform-1.11.0-4285F4?style=for-the-badge&logo=jetpackcompose&logoColor=white)](https://www.jetbrains.com/lp/compose-multiplatform/)
[![Firebase](https://img.shields.io/badge/Firebase-Firestore_%26_Storage-FFCA28?style=for-the-badge&logo=firebase&logoColor=black)](https://firebase.google.com/)
[![Koin](https://img.shields.io/badge/Koin-4.2.1-3C2D2E?style=for-the-badge)](https://insert-koin.io/)
[![Platforms](https://img.shields.io/badge/Platforms-Android_%7C_iOS-brightgreen?style=for-the-badge)]()

<p>
  <a href="#-app-screens--ui-showcase"><strong>📱 UI Showcase</strong></a> •
  <a href="#-architecture--modules"><strong>🏗️ Architecture</strong></a> •
  <a href="#-getting-started"><strong>🚀 Getting Started</strong></a>
</p>

</div>

---

## 📖 Overview

**NutriSport** is a full-featured, production-grade **multi-modular e-commerce mobile application** targeting both **Android** and **iOS** from a shared Kotlin codebase. Designed for sports nutrition and fitness supplements (*Protein, Creatine, Pre-Workout, Gainers, and Accessories*), the app delivers a unified Material 3 Compose UI, real-time Firebase Firestore synchronization, Google Sign-In, PayPal & Cash-on-Delivery checkout, and a built-in Admin Panel for inventory management.

---

## 📱 App Screens & UI Showcase

> *UI illustrations below are crafted directly from NutriSport's Compose Multiplatform screen implementations, color tokens, and typography.*

<table>
  <tr>
    <td align="center" width="33%">
      <img src="assets/nutrisport_auth_screen.png" alt="NutriSport Auth Screen" width="240"/><br/>
      <strong>Authentication</strong><br/>
      <sub>Google One-Tap / Firebase Auth with <code>KMPAuth</code> & animated <code>MessageBarKMP</code> feedback</sub>
    </td>
    <td align="center" width="33%">
      <img src="assets/nutrisport_home_screen.jpg" alt="NutriSport Home Screen" width="240"/><br/>
      <strong>Home & Products Overview</strong><br/>
      <sub>Animated hero product carousel, discounted items list, custom drawer & badge-aware bottom bar</sub>
    </td>
    <td align="center" width="33%">
      <img src="assets/nutrisport_details_screen.jpg" alt="NutriSport Product Details Screen" width="240"/><br/>
      <strong>Product Details</strong><br/>
      <sub>Interactive flavor chips, quantity stepper, weight metadata & Add-to-Cart action</sub>
    </td>
  </tr>
</table>

<table>
  <tr>
    <td align="center" width="50%">
      <img src="assets/nutrisport_cart_checkout.png" alt="NutriSport Cart and Checkout Screen" width="260"/><br/>
      <strong>Cart & Checkout</strong><br/>
      <sub>Live cart quantity updates, item removal, PayPal REST API checkout & Pay on Delivery</sub>
    </td>
    <td align="center" width="50%">
      <img src="assets/nutrisport_admin_panel.png" alt="NutriSport Admin Panel Screen" width="260"/><br/>
      <strong>Admin Panel</strong><br/>
      <sub>Live product search, catalog management & quick-create FAB for adding or editing products</sub>
    </td>
  </tr>
</table>

---

## ✨ Key Features

- **🔐 Seamless Authentication**: Google Sign-In powered by `KMPAuth` integrated with Firebase Authentication and automatic customer profile creation in Firestore.
- **🏠 Dynamic Home & Discovery**:
  - Scaling & rotating `MainProductCard` carousel for newly released products.
  - Curated **Discounted Products** feed, **Categories** browser (`Protein`, `Creatine`, `Pre-Workout`, `Gainers`, `Accessories`), and real-time **Category Search**.
- **🛒 Smart Cart & Dual Checkout**:
  - Flavor-aware cart items with real-time quantity updates.
  - **PayPal Checkout** (via Ktor + `BrowserKMP` deep-link flow) and **Pay on Delivery** support.
  - Automated **Order Confirmation Emails** triggered via Firebase Cloud Functions (`createEmailDocument` on `order/{orderId}`).
- **👤 Customer Profile**: Editable shipping address, country/dial-code picker dialog, and persisted local preferences via `Multiplatform Settings`.
- **🛠️ Built-in Admin Panel**: Searchable product catalog, native Android/iOS `PhotoPicker`, and Firebase Storage image uploads for creating or updating products.
- **🔔 Push & In-App Notifications**: Cross-platform push notifications (`KMPNotifier`) and styled toast/message bars (`MessageBarKMP`).

---

## 🎨 Design System

NutriSport uses a bold, high-contrast athletic visual identity defined in [`Colors.kt`](shared/src/commonMain/kotlin/com/nutrisport/shared/Colors.kt) and [`Fonts.kt`](shared/src/commonMain/kotlin/com/nutrisport/shared/Fonts.kt):

| Token | Hex | Usage |
| :--- | :---: | :--- |
| **Brand Yellow** (`Yellowish`) | `#EEFF00` | Primary CTA buttons, FAB, featured prices |
| **Secondary Orange** (`Orange`) | `#F24C00` | Brand title, active navigation icons, card prices |
| **Surface White** (`White`) | `#FFFFFF` | Main screen background |
| **Surface Lighter** (`GrayLighter`) | `#FAFAFA` | Product cards, bottom navigation bar, flavor sheet |
| **Category Accents** | `#FFC738` / `#38B3FF` / `#19D109` / `#8E5EFF` / `#FF5E60` | Protein, Creatine, Pre-Workout, Gainers, Accessories |
| **Typography** | `Bebas Neue` & `Roboto Condensed` | Condensed uppercase headers & crisp product copy |

---

## 🛠️ Tech Stack

| Category | Libraries & Tools |
| :--- | :--- |
| **Language & UI** | Kotlin `2.3.21`, Compose Multiplatform `1.11.0`, Material 3 `1.9.0` |
| **Architecture & DI** | Multi-Modular Clean Architecture, Koin `4.2.1`, Lifecycle ViewModel `2.10.0` |
| **Navigation** | JetBrains Navigation Compose `2.9.2`, Kotlinx Serialization `1.11.0` |
| **Backend & Cloud** | GitLive Firebase SDK `2.4.0` (Firestore, Storage), Firebase Cloud Functions (Node.js) |
| **Auth & Notifications** | `KMPAuth` `2.3.1`, `KMPNotifier` `1.6.1` |
| **Networking & Media** | Ktor `3.5.0` (Android & Darwin engines), Coil 3 `3.4.0` |
| **UX & Storage** | `MessageBarKMP` `1.0.10`, `BrowserKMP` `1.0.5`, `Multiplatform Settings` `1.3.0` |

---

## 🏗️ Architecture & Modules

The project follows a scalable **17-module** feature-based Clean Architecture configured in [`settings.gradle.kts`](settings.gradle.kts) with type-safe project accessors:

### 1. Clean Architecture & Data Flow

```mermaid
flowchart TD
    subgraph App["App Entry Points"]
        Android["Android App (MainActivity)"]
        iOS["iOS App (MainViewController)"]
    end

    subgraph Orchestration["Orchestration & DI"]
        ComposeApp[":composeApp"]
        Nav[":navigation (Type-Safe Compose Nav)"]
        DI[":di (Koin Modules)"]
    end

    subgraph Presentation["Presentation Layer (:feature:*)"]
        UI["Compose Multiplatform UI + ViewModels"]
    end

    subgraph DataLayer["Data Layer (:data)"]
        Repo["Repositories & Firebase Data Sources"]
    end

    subgraph Core["Core (:shared)"]
        Shared["Design System, Domain Models & Utils"]
    end

    subgraph External["Backend, Cloud & Local"]
        Firebase["Firebase (Auth, Firestore, Storage)"]
        Functions["Firebase Cloud Functions (Node.js)"]
        PayPal["PayPal REST API (Ktor)"]
        Prefs["Multiplatform Settings"]
    end

    Android --> ComposeApp
    iOS --> ComposeApp
    ComposeApp --> Nav
    ComposeApp --> DI
    Nav --> UI
    DI -.-> UI
    DI -.-> Repo
    UI --> Repo
    UI --> Shared
    Repo --> Shared
    Repo --> Firebase
    Repo --> PayPal
    Repo --> Prefs
    Firebase --> Functions
```

### 2. Module Dependency Graph

```mermaid
flowchart TD
    composeApp[":composeApp"]
    navigation[":navigation"]
    di[":di"]
    data[":data"]
    shared[":shared"]

    subgraph Features["Feature Modules (:feature:*)"]
        auth[":feature:auth"]
        home[":feature:home"]
        products[":feature:home:products_overview"]
        cart[":feature:home:cart"]
        checkout[":feature:home:cart:checkout"]
        categories[":feature:home:categories"]
        catSearch[":feature:home:categories:category_search"]
        details[":feature:details"]
        profile[":feature:profile"]
        payment[":feature:payment_completed"]
        admin[":feature:admin_panel"]
        manageProd[":feature:admin_panel:manage_product"]
    end

    composeApp --> navigation
    composeApp --> di
    composeApp --> data
    composeApp --> shared

    navigation --> auth
    navigation --> home
    navigation --> details
    navigation --> profile
    navigation --> admin
    navigation --> manageProd
    navigation --> catSearch
    navigation --> checkout
    navigation --> payment
    navigation --> shared

    di --> auth
    di --> home
    di --> products
    di --> cart
    di --> checkout
    di --> catSearch
    di --> details
    di --> profile
    di --> payment
    di --> admin
    di --> manageProd
    di --> data
    di --> shared

    home --> products
    home --> cart
    home --> categories
    home --> catSearch

    Features --> data
    Features --> shared
    data --> shared
```

### 3. Project Folder Structure

```text
NutriSport/
├── composeApp/                          # Android & iOS app entry points & Splash Screen
├── navigation/                          # Type-safe Compose Navigation graph
├── di/                                  # Koin dependency injection modules (common, android, ios)
├── data/                                # Repositories & Firebase data sources
├── shared/                              # Design system (Colors, Fonts, Components), domain models & utils
├── feature/
│   ├── auth/                            # Google Sign-In & customer onboarding
│   ├── home/                            # Home scaffold, custom drawer & bottom bar
│   │   ├── products_overview/           # Featured carousel & discounted products
│   │   ├── categories/                  # Category grid
│   │   │   └── category_search/         # Filtered product search
│   │   └── cart/                        # Shopping cart management
│   │       └── checkout/                # Shipping summary & PayPal API integration
│   ├── details/                         # Product details, flavor selector & Add to Cart
│   ├── profile/                         # User profile & country picker
│   ├── payment_completed/               # Order confirmation & status screen
│   └── admin_panel/                     # Admin product list & search
│       └── manage_product/              # Create/Edit product + cross-platform PhotoPicker
└── FIREBASE/                            # Cloud Functions for order email triggers
```

---

## 🚀 Getting Started

### Prerequisites

- **Android Studio** (Ladybug or newer) with Kotlin Multiplatform plugin
- **Xcode** (15+ on macOS) for building the iOS target
- **JDK 17+**
- A **Firebase Project** (Firestore, Storage, Authentication with Google Sign-In enabled)
- *(Optional)* **PayPal Developer Sandbox** credentials for testing PayPal checkout

### Setup Instructions

1. **Clone the repository**
   ```bash
   git clone https://github.com/stevdza-san/NutriSport.git
   cd NutriSport
   ```

2. **Configure Firebase**
   - Place your Android `google-services.json` inside `composeApp/`.
   - Place your iOS `GoogleService-Info.plist` inside `iosApp/iosApp/`.
   - *(Optional)* Deploy the Cloud Function inside `FIREBASE/functions/` to enable automated order confirmation emails:
     ```bash
     cd FIREBASE/functions
     npm install
     firebase deploy --only functions
     ```

3. **Run on Android**
   ```bash
   ./gradlew :composeApp:assembleDebug
   ```
   Or open the project in Android Studio and run the `composeApp` configuration.

4. **Run on iOS**
   Open `iosApp/iosApp.xcodeproj` in Xcode, select a simulator or device, and press **Run (`⌘R`)**.

---

## 👨‍💻 Author

- Created by **[Riezki Maisyar](https://github.com/IkkyKun10)**.
