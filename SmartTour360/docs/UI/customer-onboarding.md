# SmartTour360 Customer App — Onboarding Flow Documentation

## 1. Overview & Purpose
The **Customer App Onboarding Flow** is a high-impact, 4-screen introduction sequence presented immediately following the initial application launch. Its core purposes are:
- Educating first-time travellers on the primary value propositions of the **SmartTour360** ecosystem.
- Showcasing the integrated four-app synergy (Customer, Driver, Guide, Admin).
- Providing an intuitive, swipeable walkthrough powered by modern `ViewPager2` with dynamic pagination indicators and fluid navigation controls.
- Storing completion state in persistent local storage (`OnboardingPreferences`) so returning users bypass the onboarding flow directly into the authentication gateway.

---

## 2. Four Onboarding Screens Reference

| Screen # | Page Index | Title | Description | Visual Concept / Asset |
| :--- | :---: | :--- | :--- | :--- |
| **Screen 2** | `0` | **Discover<br>Amazing Places** | *Explore trending destinations and hidden gems.* | Solo backpacker overlooking majestic alpine mountains and turquoise lake (`onboarding_discover.webp`) |
| **Screen 3** | `1` | **Plan Your<br>Perfect Trip** | *Create personalized itineraries and travel your way.* | Interactive map routes, waypoints, and travel itinerary compass (`onboarding_plan.webp`) |
| **Screen 4** | `2` | **Explore<br>Expert Guides** | *Travel with trusted guides and local experiences.* | Professional tour guide badge, historic landmarks, and certified local guides (`onboarding_guides.webp`) |
| **Screen 5** | `3` | **Manage<br>Everything Easily** | *Bookings, itineraries and trips all in one place.* | Smartphone dashboard displaying live bookings, guide check-ins, and transport tracking (`onboarding_manage.webp`) |

---

## 3. UI Hierarchy & Architecture

```
OnboardingActivity (WindowInsets & Light Status Bar Controller)
└── layoutOnboardingRoot (ConstraintLayout)
    │
    ├── viewPagerOnboarding (ViewPager2 - match_parent)
    │   └── item_onboarding.xml
    │       ├── layoutTextContainer (LinearLayout - Top text header)
    │       │   ├── tvOnboardingTitle (TextView - Bold Dark Blue 32sp, 2 lines)
    │       │   └── tvOnboardingDescription (TextView - Dark Gray 17sp)
    │       │
    │       └── ivOnboardingImage (ImageView - CenterCrop Scenic Photo)
    │
    ├── btnSkip (TextView - Top-Right Safe Touch Target, 16sp Semi-bold)
    ├── viewBottomGradient (View - Bottom Subtle Contrast Shadow Overlay)
    ├── layoutPaginationIndicators (LinearLayout - Dynamic 4-Dot Pill Indicator)
    └── btnNext (MaterialButton - Full-Width Rounded Blue Action Button)
```

---

## 4. ViewPager2 Architecture & Data Flow

```mermaid
graph TD
    A[OnboardingActivity.onCreate] --> B[Initialize ViewBinding & WindowInsets]
    A --> C[Initialize OnboardingViewModel]
    A --> D[Setup ViewPager2 + OnboardingAdapter]
    C --> E[Exposes LiveData: List<OnboardingItem>]
    E --> F[OnboardingAdapter.submitList]
    F --> G[Renders item_onboarding.xml for Pages 0..3]
    A --> H[ViewPager2.registerOnPageChangeCallback]
    H --> I[Update Active Indicator Pill]
    H --> J[OnboardingViewModel.setCurrentPage]
    J -->|Page 0..2| K[btnNext text = 'Next']
    J -->|Page 3| L[btnNext text = 'Get Started']
    A --> M[User Taps Next or Skip]
    M --> N[OnboardingPreferences.setOnboardingCompleted true]
    N --> O[Navigate to LoginActivity & finish]
```

---

## 5. Architectural Components

### 5.1 `OnboardingItem.java` (Model Layer)
An immutable data object defining string resource IDs (`titleResId`, `descriptionResId`), drawable asset ID (`imageResId`), and `pageIndex`.

### 5.2 `OnboardingAdapter.java` (Adapter Layer)
A lightweight `RecyclerView.Adapter` utilizing `ItemOnboardingBinding` for zero-overhead view recycling and memory-safe image binding.

### 5.3 `OnboardingViewModel.java` (ViewModel Layer)
Maintains current page position, emits active slide collections, calculates last-page thresholds, and handles completion business logic independently of device orientation or activity lifecycle changes.

### 5.4 `OnboardingPreferences.java` (Data Layer)
Thread-safe singleton managing persistent `SharedPreferences` keys (`key_onboarding_completed`, `key_is_first_time_user`).

---

## 6. Design System & Brand Palette

- **Primary Blue (`#1455B8`)**: Next/Get Started button background, active pagination indicator pill, and Skip button touch color.
- **Dark Blue (`#0A347A`)**: Header typography and brand elements.
- **Text Secondary (`#475467`)**: Description body text.
- **Background Light (`#FFFFFF` / `#F5F9FF`)**: Header surface color.
- **Pagination Inactive (`#B3FFFFFF` with `#66000000` stroke)**: Ensures crisp contrast whether overlaid on light or dark portions of the scenic background.

---

## 7. Accessibility & Touch Targets
- **Skip Button**: Padded to a minimum 48dp $\times$ 48dp touch target with `?attr/selectableItemBackgroundBorderless` ripple.
- **Next Button**: 56dp height with 16dp rounded corner radius.
- **Content Descriptions**: Dedicated `@string/cd_onboarding_skip_button`, `@string/cd_onboarding_next_button`, and `@string/cd_onboarding_page_indicator` tags for Android TalkBack.
- **WCAG Compliance**: High contrast ratios on all text and controls.

---

## 8. Photographic Asset Guide

To add high-resolution raster photographs:
1. Place WebP/PNG assets into:  
   `android/customer-app/app/src/main/res/drawable-nodpi/`
   - `onboarding_discover.webp`
   - `onboarding_plan.webp`
   - `onboarding_guides.webp`
   - `onboarding_manage.webp`
2. Android will automatically prefer the `drawable-nodpi` raster image without resizing or memory overhead.
3. Fallback vector drawables are built-in inside `res/drawable/` to guarantee immediate zero-error compilation out-of-the-box.
