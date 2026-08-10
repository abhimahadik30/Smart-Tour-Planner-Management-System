# SmartTour360 — Customer Home Dashboard Documentation

## 1. Overview & Purpose
The **Customer Home Dashboard** (`CustomerHomeActivity`) serves as the central operational hub for travelers in the **SmartTour360** multi-actor travel management platform.
It features:
1. **Dynamic Greeting Header**: Personalized welcoming text from `SessionManager.getGreeting()`, hamburger drawer trigger, notification bell with unread badge, and profile avatar with active online indicator.
2. **Global Search & Filter Bar**: Unified entry point for destination, tour package, and activity discovery.
3. **Hero Promotional Carousel**: Horizontally swipeable `ViewPager2` displaying curated travel campaigns (e.g. Goa Escape) with synchronized indicator dots.
4. **Top Destinations List**: Horizontally scrolling `RecyclerView` showcasing trending tourist spots with locations and aggregate star ratings.
5. **Popular Categories Section**: Category selector (Adventure, Beach, Hill Stations, Wildlife, Heritage, More).
6. **Recommended Tour Packages**: Highlighting bestseller packages with pricing per person, duration, and interactive **Wishlist toggling**.
7. **Promotional Discount Card**: Quick-action card for coupon application (`FIRST10`).
8. **Fixed Material 3 Bottom Navigation**: Persistent 5-tab bar (Home, Bookings, Explore, Wishlist, Profile).

---

## 2. Component Hierarchy & Layout Structure

```
CustomerHomeActivity (WindowInsets & Light Status Bar Controller)
└── ConstraintLayout (Root)
    ├── scrollHomeContent (NestedScrollView)
    │   └── LinearLayout (Vertical Form Container)
    │       ├── layoutHomeHeader (Greeting, Menu, Notifications & Profile Avatar)
    │       ├── cardSearchBar (Search input container with Filter button)
    │       ├── viewPagerPromotions (Promotional Carousel - ViewPager2)
    │       ├── layoutPageIndicator (Dynamic active/inactive dots)
    │       ├── Top Destinations Section (rvTopDestinations - Horizontal LinearLayoutManager)
    │       ├── Popular Categories Section (rvPopularCategories - Horizontal LinearLayoutManager)
    │       ├── Recommended Tours Section (rvRecommendedTours - Horizontal LinearLayoutManager)
    │       └── cardPromoCoupon (Discount banner & Book Now CTA)
    │
    └── bottomNavigation (Material BottomNavigationView - Fixed 5 Tabs)
```

---

## 3. Data & State Architecture

```mermaid
graph TD
    A[CustomerHomeActivity] -->|Observes LiveData| B[CustomerHomeViewModel]
    B -->|Fetches Data| C[CustomerHomeRepository]
    B -->|Reads User Profile| D[SessionManager]
    C -->|Local / Remote API| E[CustomerHomeApi / RetrofitClient]
    C -->|Wishlist State| F[WishlistRepository]
    E -->|GET /api/destinations/trending| G[Spring Boot Backend]
    E -->|GET /api/packages/recommended| G
    G -->|Hibernate JPA| H[(MySQL Database)]
```

---

## 4. Models & API Endpoints

### Models:
- `Promotion.java`: `id`, `title`, `mainTitle`, `subtitle`, `imageUrl`, `buttonText`, `packageId`.
- `Destination.java`: `id`, `name`, `location`, `rating`, `reviewCount`, `imageUrl`.
- `Category.java`: `id`, `name`, `iconResId`, `accentColorResId`.
- `TourPackage.java`: `id`, `name`, `duration`, `pricePerPerson`, `rating`, `reviewCount`, `isBestseller`, `isWishlisted`, `imageUrl`.

### REST Endpoints Prepared:
- `GET /api/promotions`
- `GET /api/destinations/trending`
- `GET /api/categories`
- `GET /api/packages/recommended`
