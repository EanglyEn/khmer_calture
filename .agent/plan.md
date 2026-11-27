# Project Plan

Khmer Culture app (khmer_calture) built with Jetpack Compose showcasing Cambodian/Khmer culture, heritage, architecture & temples (e.g. Angkor Wat), traditional dance (Apsara), art, clothing, festivals (Pchum Ben, Khmer New Year), food, and music with interactive, modern Compose UI.

## Project Brief

# Project Brief: Khmer Culture App (khmer_culture)

## Features
1. **Interactive Cultural Heritage Explorer**: Browse curated categories of Cambodian culture including Architectural Wonders (e.g., Angkor Wat, Bayon), Traditional Dance (Apsara), Fine Arts, Traditional Clothing, Cuisine, and Instruments.
2. **Cultural Festivals Showcase**: Interactive guide for key Cambodian celebrations (e.g., Khmer New Year, Pchum Ben, Water Festival) detailing origins, customs, and traditional activities.
3. **Landmark & Architecture Detail View**: Immersive detail screens showcasing historic Khmer temples and architectural heritage with rich media and historical context.
4. **Interactive Audio & Media Player**: Visual and audio media showcase highlighting traditional Khmer musical instruments, audio samples, and cultural art galleries.

## High-Level Tech Stack
- **Language**: Kotlin
- **UI Framework**: Jetpack Compose (Material 3)
- **Navigation Strategy**: Jetpack Navigation 3 (State-driven backstack & scene navigation)
- **Adaptive Strategy**: Compose Material Adaptive Library (`ListDetailPaneScaffold` / Supporting Pane Layouts for phones, foldables, and tablets)
- **Asymmetrical & Async State**: Kotlin Coroutines, Flow, and StateFlow with ViewModel (MVVM Architecture)
- **Media / Image Loading**: Coil for Jetpack Compose

## Implementation Steps
**Total Duration:** 15m 13s

### Task_1_DataModelAndRepository: Define core data models for Khmer cultural categories (Architectural Wonders, Traditional Dance, Fine Arts, Clothing, Festivals, Cuisine, Instruments) and create repository providing rich sample data and audio/media references.
- **Status:** COMPLETED
- **Updates:** Defined data models (CultureCategory, CulturalItem, CategoryDetails, CulturalLocation), offline repository with 31 rich Khmer cultural items, and verified unit tests with ./gradlew test.
- **Acceptance Criteria:**
  - Data models defined for all Khmer culture categories, festivals, landmarks, and instruments
  - Repository implementation providing structured offline sample data for each category
  - Unit tests for domain models and data repository
- **Duration:** 8m 13s

### Task_2_NavigationAndAdaptiveLayout: Set up Jetpack Navigation 3 and Compose Material Adaptive layouts (ListDetailPaneScaffold) with ViewModel state management.
- **Status:** COMPLETED
- **Updates:** Implemented navigation destinations, ViewModels (CultureExplorerViewModel, CulturalDetailViewModel, FestivalsViewModel, AudioPlayerViewModel, MainAdaptiveViewModel), Material 3 adaptive layouts (ListDetailPaneScaffold, NavigationRail, NavigationBar), and screen components. All 48 unit tests pass.
- **Acceptance Criteria:**
  - Navigation system configured with state-driven backstack for category, detail, and festival screens
  - Adaptive layouts supporting phones, foldables, and tablets using ListDetailPaneScaffold
  - ViewModel state management with StateFlow created for navigation and category selection
- **Duration:** 7m

### Task_3_CulturalExplorerAndDetailUI: Build Jetpack Compose Material 3 screens including Cultural Explorer, Festival Showcase, Landmark/Architecture Detail View, and Interactive Audio/Media Player components using Coil.
- **Status:** IN_PROGRESS
- **Acceptance Criteria:**
  - Cultural Heritage Explorer screen displaying curated categories
  - Festivals Showcase screen presenting Cambodian celebrations with origins and customs
  - Landmark Detail View displaying architectural details with rich Coil images
  - Interactive Media Player component supporting audio sample playback and visual gallery
- **StartTime:** 2026-11-27 17:09:18 GMT+07:00

### Task_4_RunAndVerify: Perform full application build, execute unit tests, and instruct critic_agent to verify application stability, adaptive UI presentation, no crashes, and alignment with user requirements.
- **Status:** PENDING
- **Acceptance Criteria:**
  - make sure all existing tests pass
  - build pass
  - app does not crash
  - critic_agent verifies application stability, feature completeness, and user requirement alignment

