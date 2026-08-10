# SmartTour360 — Role Selection Screen Documentation

## 1. Overview & Purpose
The **Role Selection Screen** serves as the central gateway for the **SmartTour360** multi-actor ecosystem. Following initial onboarding, it enables users to self-select their operational portal:
- **Customer**: Browse packages, customized itinerary planning, booking management.
- **Driver**: Transport navigation, route schedules, passenger pick-up alerts, live location broadcasting.
- **Tour Guide**: Group coordination, schedule management, tourist check-ins, guided experiences.
- **Administrator**: Comprehensive operations, revenue analytics, user oversight, fleet/guide management.

---

## 2. Visual Hierarchy & Architecture

```
RoleSelectionActivity (WindowInsets & Light Status Bar Controller)
└── scrollViewRoleRoot (NestedScrollView - fillViewport)
    └── layoutRoleContent (ConstraintLayout)
        │
        ├── layoutHeaderContainer (LinearLayout - Centered)
        │   ├── ivBrandLogo (ImageView - 92dp Vector SmartTour360 Emblem)
        │   ├── tvBrandName (TextView - "SmartTour360", Bold 32sp Dark Blue)
        │   ├── tvScreenTitle (TextView - "Choose Your Role", Bold 28sp)
        │   └── tvScreenDescription (TextView - "Select how you want to continue with SmartTour360")
        │
        ├── rvRoleCards (RecyclerView - Data-Driven Card List)
        │   └── item_role.xml (MaterialCardView - 20dp Rounded, 1.2dp Stroke)
        │       ├── ivRoleImage (ImageView - Left Character Illustration)
        │       ├── layoutRoleHeader (LinearLayout)
        │       │   ├── layoutIconBadge (FrameLayout - Circular Tinted Badge)
        │       │   │   └── ivRoleIcon (ImageView - White Vector Role Icon)
        │       │   └── tvRoleTitle (TextView - Role Accent Color Title)
        │       ├── tvRoleDescription (TextView - Secondary Gray Copy)
        │       └── ivRoleArrow (ImageView - Tinted Forward Chevron)
        │
        └── layoutSettingsNote (LinearLayout - Bottom Centered Note)
            ├── layoutSettingsBadge (FrameLayout - Circular Light Blue Badge)
            │   └── ivSettingsIcon (ImageView - Settings Gear Icon)
            └── tvSettingsMessage (TextView - "You can change your role anytime in Settings")
```

---

## 3. Supported Role Types & Visual Identity

| Role Type | Title | Accent Color | Surface Tint | Border Color | Vector Icon | Primary Responsibility |
| :--- | :--- | :---: | :---: | :---: | :---: | :--- |
| **`CUSTOMER`** | Customer | `#1455B8` | `#EFF6FF` | `#9CC5FF` | `ic_customer.xml` | Tour exploration, customized bookings, trip tracking |
| **`DRIVER`** | Driver | `#159A73` | `#EFFAF6` | `#A8DEC9` | `ic_driver.xml` | Vehicle trip management, GPS route navigation |
| **`GUIDE`** | Tour Guide | `#F57C00` | `#FFF7ED` | `#FFD3A3` | `ic_tour_guide.xml` | Tour itinerary execution, group coordination |
| **`ADMIN`** | Admin | `#5B3DBB` | `#F5F3FF` | `#C9BEFF` | `ic_admin.xml` | Enterprise operations, audit, user & booking management |

---

## 4. MVVM Architecture & Component Responsibilities

```mermaid
graph TD
    A[RoleSelectionActivity.onCreate] --> B[Initialize ViewBinding & Window Insets]
    A --> C[Initialize RoleSelectionViewModel]
    A --> D[Setup RecyclerView & RoleSelectionAdapter]
    C --> E[Exposes LiveData: List<RoleItem>]
    E --> F[RoleSelectionAdapter.submitList]
    F --> G[Renders item_role.xml with Role-Specific Palette]
    G --> H[User Taps Role Card]
    H --> I[RoleSelectionViewModel.onRoleSelected]
    I --> J[SessionPreferences.saveSelectedRole]
    I --> K[RoleSelectionViewModel Emits selectedRoleEvent]
    K --> L[RoleNavigator.navigateToRole]
    L --> M[Dispatches Navigation to Specific Portal]
```

### Architectural Principles:
1. **Single Activity Strategy**: One `RoleSelectionActivity` renders all 4 roles via a reusable `RecyclerView.Adapter`, eliminating redundant activities (`CustomerRoleActivity`, `DriverRoleActivity`, etc.).
2. **Data-Driven Model (`RoleItem`)**: Encapsulates resource IDs, theme tints, and vector icons.
3. **Decoupled Navigation (`RoleNavigator`)**: Isolates activity navigation logic so internal routes or cross-app deep links can be modified without touching UI code.
4. **Session Preferences (`SessionPreferences`)**: Centralizes storage of `selected_role`, auth tokens, and session flags.

---

## 5. Security Architecture & Role Verification

> [!IMPORTANT]
> **Client-Side Role Selection is NOT Authorization!**
> The role selected on this screen only guides the frontend UI flow to the corresponding login portal. Real authorization is enforced on the server-side via **Spring Boot**, **Spring Security**, and **JWT claims**:
> 1. The client sends login credentials to `/api/v1/auth/login`.
> 2. The Spring Boot backend validates credentials against MySQL and generates a signed JWT containing server-verified roles (e.g. `ROLE_CUSTOMER`, `ROLE_ADMIN`).
> 3. The Android client parses the server's signed JWT to confirm access privileges. A user cannot gain administrative access simply by choosing the Admin card.

---

## 6. Accessibility & Responsiveness

- **Full-Card Click Target**: The entire `MaterialCardView` is clickable with a Material ripple effect (touch target height $> 120\text{dp}$).
- **Scrollable Safety (`NestedScrollView`)**: The content automatically scrolls smoothly on compact 5-inch displays without clipping the bottom settings note.
- **Edge-to-Edge Compliance**: Integrates `WindowCompat` to prevent content overlap with the status bar, notch cutouts, and navigation bar.
- **Screen Reader Support**: Content descriptions provided for brand emblems, icons, and action chevrons.
