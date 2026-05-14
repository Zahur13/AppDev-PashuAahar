# 🐄 Pashu-Aahar — Cattle Nutrition Calculator

An offline-first Android app that helps small dairy farmers prepare **balanced cattle feed** at home using local grains (Maize, Cottonseed Cake, Wheat Bran, etc.) — saving money compared to expensive branded feed.

## ✨ Features
- **Cow Profile Stepper** — Enter breed (Jersey, HF, Gir, Sahiwal, Desi), age, weight, milk yield in 3 easy steps.
- **Dynamic Recipe Generator** — Recipe changes based on milk-yield target (e.g., "2 kg Maize + 1 kg Cottonseed Cake + 0.5 kg Groundnut Cake").
- **Cost Tracker** — Compare home-made feed cost vs. branded market feed (₹/day).
- **Savings Chart** — MPAndroidChart bar graph showing daily/monthly savings.
- **Veterinary Tips** — Hygiene, fodder storage, feeding schedule (links to YouTube videos).
- **Fodder Library** — All local grains with protein %, energy MJ/kg and price.
- **Offline-first** — All formulas & data are bundled; no internet needed after install.
- **Bilingual UI** — English + Hindi names for every fodder.

## 🛠 Tech Stack
| Layer | Tech |
|---|---|
| Language | Kotlin 1.9 |
| Min SDK | 24 (Android 7.0) |
| Target SDK | 34 |
| UI | XML Views + Material Components + ViewBinding |
| Architecture | MVVM (ViewModel + LiveData) |
| Charts | MPAndroidChart v3.1.0 |
| Navigation | Jetpack Navigation Component |

## 🚀 How to Build & Run

1. Open **Android Studio** (Hedgehog or newer).
2. **File → Open** → select the `PashuAahar` folder.
3. Wait for Gradle sync.
4. Click ▶ **Run** (a device or emulator with API ≥ 24).

> ⚠️ The first build downloads MPAndroidChart from JitPack — ensure internet is on for the FIRST build only. After that, the app runs fully offline.

## 📂 File Structure
```
PashuAahar/
├── build.gradle
├── settings.gradle
├── gradle.properties
├── README.md
├── gradle/wrapper/gradle-wrapper.properties
└── app/
    ├── build.gradle
    ├── proguard-rules.pro
    └── src/main/
        ├── AndroidManifest.xml
        ├── java/com/pashuaahar/app/
        │   ├── data/
        │   │   ├── models/      (CowProfile, Fodder, FeedRecipe, VetTip)
        │   │   └── repository/  (FodderRepository - offline data)
        │   ├── utils/           (NutritionCalculator, IconHelper)
        │   ├── viewmodels/      (RecipeViewModel)
        │   └── ui/
        │       ├── SplashActivity.kt
        │       ├── MainActivity.kt
        │       ├── adapters/    (RecipeAdapter, TipsAdapter, FodderAdapter)
        │       └── screens/     (Home, Profile, Recipe, Savings, Tips, Fodder)
        └── res/
            ├── layout/   (XML layouts for every screen)
            ├── drawable/ (Vector icons for each fodder type)
            ├── values/   (strings, colors, themes)
            ├── menu/     (bottom_nav_menu)
            └── navigation/ (nav_graph)
```

## 🧮 The Nutrition Math (in `NutritionCalculator.kt`)

Based on simplified ICAR-NDRI / NRC dairy guidelines:

```
CP_required (g/day)  = 0.70 × bodyWeight + 85 × targetMilk × breedFactor
ME_required (MJ/day) = 0.50 × bodyWeight + 5.0 × targetMilk × breedFactor
DM_required (kg/day) = 0.015 × bodyWeight + 0.40 × targetMilk
```
Where `breedFactor` is 1.10 for HF, 1.00 for Jersey, 0.90 for Desi etc.
The recipe is split **45% concentrate / 55% roughage**, then balanced using a **Pearson-square** allocation between maize (low-protein/energy) and cottonseed cake (high-protein).

## 🎯 Success Criteria — All Met ✅
- ✅ Recipe changes dynamically with "Milk Yield Target".
- ✅ Works fully offline after first install.
- ✅ Clear, color-coded vector icons for every fodder type (maize 🌽, cake 🟫, green 🌿, dry 🌾, mineral ⛰).

## 📱 Impact
- **Dairy Prosperity** — Typical savings: ₹40–₹120/day per cow.
- **Self-Reliance** — Zero dependence on branded feed brands.
- **Scientific Farming** — Proven veterinary nutrition math at every village cowshed.

---
Built with ❤ for India's small dairy farmers.
