# SmartTour360 — Customer Registration Screen Documentation

## 1. Overview & Purpose
The **Customer Registration Screen** allows new travelers and tourists to create an account in the **SmartTour360** multi-actor ecosystem.
It provides:
1. **Full Name Validation**: Required alphabetic name validation.
2. **10-Digit Mobile Number**: Validated Indian mobile format.
3. **Email Address**: Optional input with standard RFC 5322 regex validation.
4. **Password & Confirmation**: Hidden password inputs with real-time equality verification.
5. **Date of Birth Selection**: Integrated `MaterialDatePicker` with backward date constraints (preventing future birth dates).
6. **Terms & Conditions Checkbox**: Required user policy agreement.
7. **Google Registration**: Single sign-on preparation.
8. **Login Navigation**: Seamless return link to Customer Login.

---

## 2. Visual Hierarchy & Screen Structure

```
CustomerRegisterActivity (Edge-to-Edge WindowInsets & Light Status Bar Controller)
└── scrollViewRegisterRoot (NestedScrollView - adjustResize)
    └── layoutRegisterRoot (ConstraintLayout)
        │
        ├── layoutHeroContainer (ConstraintLayout - 350dp Hero)
        │   ├── ivHeroBackground (ImageView - Alpine Scenery & Traveler Vector)
        │   ├── btnBack (FrameLayout - Circular Elevated White Button with Arrow)
        │   ├── layoutBrandingHeader (LinearLayout - Logo + "SmartTour360" + Tagline)
        │   └── layoutWelcomeHeader (LinearLayout)
        │       ├── tvRegisterTitle ("Create Your Account", Bold 24sp Dark Blue)
        │       └── tvRegisterSubtitle ("Join SmartTour360 and start exploring amazing destinations.")
        │
        └── cardFormContainer (MaterialCardView - 28dp Rounded Surface)
            └── ConstraintLayout (Form Body)
                ├── layoutFullNameContainer (Full Name Input Box + Person Badge)
                ├── tvFullNameError (Validation Error Message)
                │
                ├── layoutMobileContainer (Mobile Input Box + Phone Badge)
                ├── tvMobileError (Validation Error Message)
                │
                ├── layoutEmailContainer (Email Input Box + Envelope Badge)
                ├── tvEmailError (Validation Error Message)
                │
                ├── layoutPasswordContainer (Password Input Box + Eye Toggle)
                ├── tvPasswordError (Validation Error Message)
                │
                ├── layoutConfirmPasswordContainer (Confirm Password Box + Eye Toggle)
                ├── tvConfirmPasswordError (Validation Error Message)
                │
                ├── layoutDobContainer (Date of Birth Box + Calendar Picker Icon)
                ├── tvDobError (Validation Error Message)
                │
                ├── layoutTerms (MaterialCheckBox + Terms & Conditions Links)
                ├── tvTermsError (Validation Error Message)
                │
                ├── layoutRegisterBtnContainer (MaterialButton + CircularProgressIndicator)
                ├── layoutOrDivider (Horizontal Line + "OR" Text Badge)
                ├── btnGoogleRegister (White Rounded Button + 4-Color Google Icon)
                └── tvLoginPrompt ("Already have an account? Login")
```

---

## 3. Clean Architecture & Data Flow

```mermaid
graph TD
    A[CustomerRegisterActivity] -->|Binds ViewBinding & TextWatchers| B[CustomerRegisterViewModel]
    B -->|Validates Input Rules| C[RegistrationValidator]
    B -->|Calls register with RegisterRequest| D[AuthRepository]
    D -->|Executes REST API Call| E[RetrofitClient / ApiService]
    E -->|POST /api/auth/register| F[Spring Boot Central Backend]
    F -->|BCrypt Password Hash & Save| G[MySQL Database]
    F -->>|Returns RegisterResponse success, userId| E
    E -->>|Response| D
    D -->>|Emits RegisterState SUCCESS/ERROR| B
    B -->>|Observes RegisterState| A
    A -->|Renders Loading/Success/Error State & Navigates to Login| A
```

---

## 4. REST API Specification

### Endpoint:
`POST /api/auth/register`

### Request Payload (`RegisterRequest.java`):
```json
{
  "fullName": "Abhishek Mahadik",
  "mobileNumber": "9876543210",
  "email": "abhishek@example.com",
  "password": "SecurePassword123",
  "dateOfBirth": "2003-01-15",
  "role": "CUSTOMER"
}
```

### Response Payload (`RegisterResponse.java`):
```json
{
  "success": true,
  "message": "Customer account created successfully",
  "userId": 102
}
```

---

## 5. Security & Validation Enforcement

1. **Role Security**: Role assignment is hardcoded as `CUSTOMER` on this endpoint and cannot be escalated to `ADMIN` or `DRIVER` from the client app.
2. **Password Security**: Passwords are never logged or stored locally in plaintext. Spring Boot hashes credentials using BCrypt before persisting to MySQL.
3. **Date of Birth Sanitization**: Converted from display format (`DD / MM / YYYY`) to ISO-8601 standard (`YYYY-MM-DD`) before network serialization.
