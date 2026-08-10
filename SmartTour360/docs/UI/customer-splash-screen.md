# SmartTour360 Customer App — Splash Screen Documentation

## 1. Overview & Purpose
The Splash Screen serves as the initial visual gateway and entry point for the **SmartTour360 Customer Mobile Application**. Its primary responsibilities are:
- Delivering an immediate, high-aesthetic first impression aligned with our enterprise travel identity (scenic vistas, signature teal/blue palette, gold accents).
- Bridging the cold-boot initialization gap smoothly using the modern **AndroidX Core SplashScreen** API.
- Executing non-blocking startup evaluation (checking first-launch onboarding status and cached session tokens).
- Routing the user seamlessly to Onboarding, Login, or the Customer Dashboard without UI jank.

---

## 2. Visual & Architectural Hierarchy

```
SplashActivity (Edge-to-Edge Container)
└── layoutRoot (ConstraintLayout)
    ├── ivSplashBackground (ImageView - Scenic alpine/bus backdrop, centerCrop)
    ├── viewSplashOverlay (View - Linear gradient overlay for contrast)
    ├── layoutBrandingContainer (LinearLayout - Centered vertically at 22% bias)
    │   ├── ivBrandLogo (ImageView - Vector logo ic_smarttour360_logo)
    │   ├── tvBrandName (TextView - "SmartTour360", Bold White 36sp)
    │   ├── tvTagline (TextView - "Plan • Explore • Manage • Experience", 15sp)
    │   └── tvSecondaryTagline (TextView - "One Platform. Four Powerful Apps.", 15sp)
    │
    └── layoutLoadingContainer (LinearLayout - Pinned to bottom with 52dp margin)
        ├── progressLoadingIndicator (CircularProgressIndicator - Indeterminate White/Teal)
        └── tvLoadingMessage (TextView - "Getting everything ready for you...", 13sp)
```

---

## 3. Animation Sequence & Timing
To deliver a refined, modern user experience without distracting delays, the entrance animations are coordinated as follows:

| Element | Animation Type | Duration | Interpolator | Purpose |
| :--- | :--- | :--- | :--- | :--- |
| **Branding Group** | `slide_up_fade.xml` (Alpha 0.0 → 1.0 + $\Delta Y$: 25dp → 0dp) | 650 ms | Decelerate | Smoothly introduces the brand logo, title, and taglines |
| **Bottom Loading Group** | `fade_in.xml` (Alpha 0.0 → 1.0) | 700 ms | Decelerate | Gently introduces the spinner and preparation message |
| **Circular Spinner** | Continuous indeterminate rotation | Ongoing | Smooth | Confirms active background task readiness |

---

## 4. MVVM Architecture & Navigation Responsibility

```mermaid
graph TD
    A[Cold App Launch] --> B[AndroidX Core SplashScreen]
    B --> C[SplashActivity.onCreate]
    C --> D[Initialize ViewBinding & UI Animations]
    C --> E[SplashViewModel.initializeAppStartup]
    E --> F[Evaluate SharedPreferences / Auth Tokens]
    F -->|First Launch = true| G[SplashState.NAVIGATE_TO_ONBOARDING]
    F -->|No Active Token| H[SplashState.NAVIGATE_TO_LOGIN]
    F -->|Valid Session Token| I[SplashState.NAVIGATE_TO_HOME]
    G --> J[SplashActivity Observes LiveData]
    H --> J
    I --> J
    J --> K[Intent Dispatch & Activity Finish]
```

### Why MVVM for Splash?
- **Separation of Concerns**: `SplashActivity` only manages UI inflation, window styling, and transitions. `SplashViewModel` handles startup logic.
- **Lifecycle Safety**: Asynchronous delay timers or token validation runs within the ViewModel lifecycle, eliminating memory leaks and avoiding crashes during screen rotation.
- **No UI Thread Blocking**: Replaces dangerous `Thread.sleep()` calls with coroutine/handler scheduling and reactive LiveData observation.

---

## 5. System Splash vs. Branded Splash Separation
Android 12+ (API 31+) mandates a native system splash screen displayed by the OS window manager before the application process draws its first frame.

- **System Splash (`Theme.SmartTour360.Starting`)**: Instantly rendered by the OS kernel using window background color (`#063B63`) and application icon (`ic_splash_icon.xml`).
- **Branded Splash (`SplashActivity` + `activity_splash.xml`)**: Displays our rich, scenic travel visual identity, comprehensive brand taglines, and active loading indicators.
- **AndroidX Bridge**: `SplashScreen.installSplashScreen(this)` smoothly transitions between the system window and our branded activity without screen flickering.

---

## 6. Future Authentication & Session Integration
The `SplashViewModel` is pre-architected with clean hooks for the upcoming authentication module:

```java
// Future AuthRepository / SessionManager integration hook
if (authRepository.isLoggedIn() && authRepository.isTokenValid()) {
    splashState.setValue(SplashState.NAVIGATE_TO_HOME);
} else if (sessionManager.isFirstLaunch()) {
    splashState.setValue(SplashState.NAVIGATE_TO_ONBOARDING);
} else {
    splashState.setValue(SplashState.NAVIGATE_TO_LOGIN);
}
```

---

## 7. Artifacts & Files Created

| File Path | Category | Purpose |
| :--- | :--- | :--- |
| `android/customer-app/settings.gradle` | Build Config | Multi-project Gradle settings |
| `android/customer-app/build.gradle` | Build Config | Root project build script |
| `android/customer-app/gradle.properties` | Build Config | JVM & AndroidX property flags |
| `android/customer-app/app/build.gradle` | Build Config | App module dependencies & ViewBinding |
| `android/customer-app/app/proguard-rules.pro` | Build Config | Code shrinking & obfuscation rules |
| `android/customer-app/app/src/main/AndroidManifest.xml` | Manifest | Activity registration & splash launcher theme |
| `.../ui/splash/SplashState.java` | Java Code | Enum for startup and routing states |
| `.../ui/splash/SplashViewModel.java` | Java Code | Lifecycle-aware startup & session business logic |
| `.../ui/splash/SplashActivity.java` | Java Code | ViewBinding, window insets, animations, and routing |
| `.../res/layout/activity_splash.xml` | XML Layout | Responsive ConstraintLayout structure |
| `.../res/drawable/ic_smarttour360_logo.xml` | Drawable | Vector brand logo (mountains, pin, plane) |
| `.../res/drawable/ic_splash_icon.xml` | Drawable | System splash vector icon |
| `.../res/drawable/splash_overlay.xml` | Drawable | Three-stop gradient contrast overlay |
| `.../res/drawable/splash_background.xml` | Drawable | Compilable fallback scenic vector background |
| `.../res/anim/fade_in.xml` | Animation | 700ms decelerate alpha fade |
| `.../res/anim/slide_up_fade.xml` | Animation | 650ms slide-up & fade combined animation |
| `.../res/values/colors.xml` | Values | Centralized brand color palette |
| `.../res/values/strings.xml` | Values | Centralized brand copy & accessibility labels |
| `.../res/values/dimens.xml` | Values | Scalable spacing, sizing, and typography dimensions |
| `.../res/values/styles.xml` | Values | Typography text appearance styles |
| `.../res/values/themes.xml` | Values | App themes and AndroidX SplashScreen theme |
| `.../res/values-v31/themes.xml` | Values | Android 12+ splash screen theme specialization |

---

## 8. Verification & Testing Checklist
- [x] Responsive layout renders without hardcoded pixel coordinates across screen sizes.
- [x] Vector assets scale crisply on `hdpi`, `xhdpi`, `xxhdpi`, and `xxxhdpi` displays.
- [x] Contrast ratio verified with white text over gradient overlay.
- [x] No `Thread.sleep()` or main-thread blocking operations.
- [x] AndroidX `core-splashscreen` compatibility configured for both API < 31 and API 31+.
- [x] Memory leaks prevented with `binding = null` and handler callback removal in `onCleared()`.
- [x] Accessibility content descriptions provided for all visual elements.
