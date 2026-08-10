# SmartTour360

SmartTour360 is a comprehensive Tour Management System platform providing end-to-end solutions for customers, drivers, guides, and administrators.

## 📁 Repository Structure

```
SmartTour360/
│
├── README.md                 # Project Overview and Documentation
├── LICENSE                   # Project License
├── .gitignore                # Git Ignore Rules
│
├── docs/                     # Documentation & Architecture Assets
│   ├── SRS/                  # Software Requirements Specification
│   ├── UML/                  # UML Diagrams (Class, Use Case, Sequence, etc.)
│   ├── ERD/                  # Entity Relationship Diagrams
│   ├── API/                  # API Contracts & Specifications
│   ├── UI/                   # UI Mockups & Wireframes
│   └── Screenshots/          # System Screenshots & Visual Demos
│
├── backend/                  # Server-side Application & Services
│   └── smarttour-api/        # Core Backend API Service
│
├── android/                  # Mobile Applications (Android)
│   ├── customer-app/         # Customer Mobile Application
│   ├── driver-app/           # Driver Application
│   ├── guide-app/            # Tour Guide Application
│   └── admin-app/            # Mobile Admin App
│
├── desktop/                  # Desktop Applications
│   └── admin-desktop/        # Desktop Management Portal for Admins
│
├── database/                 # Database Resources
│   ├── schema.sql            # DDL Database Schema Script
│   ├── data.sql              # Initial Seed Data Script
│   └── backup/               # Database Backup Dumps
│
├── postman/                  # Postman API Collections & Environment Configs
├── design/                   # Design Assets, Graphics & Prototypes
├── assets/                   # Static Media Assets (Logos, Icons, Images)
└── scripts/                  # Automation & Build Scripts
```

## 🚀 Key Modules

- **Customer App**: Browse tours, book packages, view itineraries, and track travel schedules.
- **Driver App**: Navigation, trip assignments, route management, and passenger pick-up alerts.
- **Guide App**: Tour schedule management, tourist check-ins, audio/interactive guide tools.
- **Admin App & Admin Desktop**: Comprehensive operational management, booking oversight, driver/guide assignment, analytics, and revenue reporting.
- **Backend API**: RESTful API powering business logic, user auth, booking management, and real-time updates.

## 🛠️ Getting Started

1. Clone the repository.
2. Refer to `docs/SRS` for system requirements.
3. Import database schema from `database/schema.sql` and seed data from `database/data.sql`.
4. Configure environment variables for `backend/smarttour-api`.
5. Run application components as needed.

---
© 2026 SmartTour360. All Rights Reserved.
