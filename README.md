# HAMBAA App — Smart Dairy Farm Management System

HAMBAA is an enterprise-grade Android application designed for comprehensive dairy farm operations management. Built with modern Android architecture (**Jetpack Compose**, **Kotlin Coroutines**, **Retrofit**, and **Kotlinx Serialization**), the app seamlessly connects with the HAMBAA backend API.

---

## 🚀 Backend API Configuration
- **Base URL**: `https://hambaa.sgp.appwrite.run/`
- **Authentication**: Bearer JWT tokens managed securely via Jetpack DataStore (`TokenManager`).

---

## 📱 Core Roles & Capabilities
1. **Farm Owner (`FARM_OWNER`)**: Full administrative access to farm analytics, live dashboard KPIs, cow herd management, milk production tracking, feed inventory, employee management, task assignment, sales, and expenses.
2. **Cow Worker (`COW_WORKER`)**: Record milk production, log feeding schedules, report health issues, and view assigned cattle.
3. **Cleaner (`CLEANER`)**: Manage sanitation tasks, update task statuses, and submit sanitation reports.
4. **Watchman (`WATCHMAN`)**: Track gate attendance, record visitor entries/exits, log vehicle movements, deliveries, and report security incidents.
5. **Salesman (`SALESMAN`)**: Manage dairy products inventory, record customer orders, and track sales revenue.

---

## 🛠️ Integrated API Modules
- **Auth (`/api/auth`)**: Login & current user profile (`AuthApi`).
- **Dashboard (`/api/dashboard`)**: Role-based farm dashboards (`DashboardApi`).
- **Cows (`/api/cows`)**: Cattle registration, worker assignment, updates, and archiving (`CowsApi`).
- **Milk (`/api/milk`)**: Shift-wise milk recording, daily/monthly summaries (`MilkApi`).
- **Feed Inventory (`/api/feeds`)**: Feed stocks, suppliers, and restock actions (`FeedsApi`).
- **Feeding Records (`/api/feeding`)**: Daily feeding schedules and logs (`FeedingApi`).
- **Animal Health (`/api/health`)**: Health issues reporting, reviews, and veterinary records (`HealthApi`).
- **Cleaning (`/api/cleaning`)**: Cleaning task assignments, statuses, and sanitation reports (`CleaningApi`).
- **Watchman / Security (`/api/watchman`)**: Gate attendance, visitors, vehicles, deliveries, and incidents (`WatchmanApi`).
- **Sales (`/api/sales`)**: Products, customers, sales orders, and revenue summaries (`SalesApi`).
- **Employees (`/api/employees`)**: Staff accounts, roles, password resets, and status management (`EmployeesApi`).

---

## 🏗️ Architecture & Tech Stack
- **UI Framework**: Jetpack Compose with Material 3 design system.
- **State Management**: Kotlin Flow and StateFlow in MVVM (`HambaaViewModel`).
- **Network Client**: OkHttp with Auth Interceptor, Logging Interceptor, and Retrofit with Kotlinx Serialization.
- **Local Storage**: Jetpack DataStore Preferences for secure JWT persistence.

---

## 📦 Building & Running
1. Clone the repository and open in **Android Studio**.
2. Sync project with Gradle files.
3. Run or deploy to an emulator or physical Android device (`app:assembleDebug`).
