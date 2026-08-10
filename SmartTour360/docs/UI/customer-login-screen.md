# SmartTour360 — Customer Login Screen Documentation

## 1. Overview & Purpose
The **Customer Login Screen** serves as the authentication gateway for tourists and customers entering the **SmartTour360** ecosystem.
It provides:
1. **10-Digit Mobile Authentication**: Validated Indian mobile number input format.
2. **Password Input**: Secure password field with show/hide eye toggle.
3. **Forgot Password**: Password recovery route.
4. **Google Sign-In**: Social single sign-on (SSO) preparation.
5. **Guest Access**: Restricted browsing access without immediate registration.
6. **New User Registration**: Link to Customer Registration flow.

---

## 2. Visual Hierarchy & Screen Structure

```
LoginActivity (Edge-to-Edge WindowInsets & Light Status Bar Controller)
└── scrollViewLoginRoot (NestedScrollView - adjustResize)
    └── layoutLoginRoot (ConstraintLayout)
        │
        ├── layoutHeroContainer (ConstraintLayout - 320dp Hero)
        │   ├── ivHeroBackground (ImageView - Alpine Scenery & Traveler Vector)
        │   ├── layoutBrandingHeader (LinearLayout - Logo + "SmartTour360" + Tagline)
        │   └── layoutWelcomeHeader (LinearLayout)
        │       ├── tvWelcomeTitle ("Welcome Back!", Bold 26sp Dark Blue)
        │       └── tvWelcomeSubtitle ("Login to continue exploring amazing destinations.")
        │
        └── cardFormContainer (MaterialCardView - 28dp Rounded Surface)
            └── ConstraintLayout (Form Body)
                ├── layoutMobileContainer (Light Gray/Blue Rounded Input Box)
                │   ├── layoutMobileBadge (Circular/Rounded Blue Smartphone Badge)
                │   ├── tvMobileLabel ("Mobile Number")
                │   └── etMobileNumber (EditText - 10 Digits Max, Phone Type)
                ├── tvMobileError (Material Validation Error Message)
                │
                ├── layoutPasswordContainer (Light Gray/Blue Rounded Input Box)
                │   ├── layoutPasswordBadge (Circular/Rounded Blue Lock Badge)
                │   ├── tvPasswordLabel ("Password")
                │   ├── etPassword (EditText - Password Type)
                │   └── ivPasswordToggle (Show/Hide Eye Toggle)
                ├── tvPasswordError (Material Validation Error Message)
                │
                ├── tvForgotPassword (Right-Aligned Blue Link)
                ├── layoutLoginBtnContainer (FrameLayout - Rounded Blue Button + Spinner)
                │   ├── btnLogin (MaterialButton - 54dp Height, Bold White Text)
                │   └── progressLogin (CircularProgressIndicator - Indeterminate)
                │
                ├── layoutOrDivider (Horizontal Line + "OR" Text Badge)
                ├── btnGoogleLogin (White Rounded Button + 4-Color Google Icon)
                ├── btnGuestLogin (White Rounded Button + User Person Icon)
                └── tvRegisterPrompt ("New here? Register")
```

---

## 3. Clean Architecture Implementation

```mermaid
graph TD
    A[LoginActivity] -->|Binds ViewBinding & Listens to Inputs| B[LoginViewModel]
    B -->|Validates Input Rules| C[InputValidator]
    B -->|Calls login mobile, password| D[AuthRepository]
    D -->|Executes REST API Call| E[RetrofitClient / ApiService]
    E -->|POST /api/auth/login| F[Spring Boot Central Backend]
    F -->|Spring Security & JWT Validation| G[MySQL Database]
    F -->>|Returns LoginResponse token, userId, role| E
    E -->>|Response| D
    D -->|Saves JWT Token| H[SessionPreferences]
    D -->>|Emits AuthState SUCCESS/ERROR| B
    B -->>|Observes AuthState| A
    A -->|Renders Loading/Success/Error State| A
```

---

## 4. REST API & Data Transfer Specification

### Endpoint:
`POST /api/auth/login`

### Request Payload (`LoginRequest.java`):
```json
{
  "mobileNumber": "9876543210",
  "password": "SecurePassword123"
}
```

### Response Payload (`LoginResponse.java`):
```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "refreshToken": "dGhpcy1pcy1hLXJlZnJlc2gtdG9rZW4...",
  "userId": 101,
  "name": "Smart Traveler",
  "role": "ROLE_CUSTOMER",
  "message": "Login successful"
}
```

---

## 5. Security & Guest Mode Rules

1. **Password Safety**: Passwords are never stored in plaintext or logged to Logcat/SharedPreferences.
2. **JWT Security**: The JWT token returned by Spring Boot is stored in private `SharedPreferences` (`SessionPreferences`).
3. **Guest Session Access Restrictions**:
   - ✅ Allowed: Browse tour packages, view destination details, search filters.
   - 🚫 Restricted: Booking reservations, payment transactions, writing reviews, managing user profile.
   - 🔒 Trigger: When a guest attempts a restricted action, the app prompts with a dialog and redirects back to `LoginActivity`.
