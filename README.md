# 📱 User Directory — Offline-First Android App

An Android Jetpack Compose app that displays a list of users fetched from a public API and supports full offline access using Room Database caching. Built with MVVM architecture, Retrofit, Room, Kotlin Coroutines, and Material 3.

---

## 🚀 App Overview

User Directory fetches user data from the JSONPlaceholder API and stores it locally so the app remains fully functional even without an internet connection. The UI always reads from the Room database, ensuring fast loading and reliable offline support. Search is performed locally using SQL queries in Room, allowing instant filtering without hitting the network.

**Two-line implementation summary:**  
*Fresh user data is fetched from the API using Retrofit and stored in Room as the single source of truth.*  
*If the API request fails (offline mode), the app shows cached Room data instantly and displays an offline warning banner.*

---

## 📸 Screenshots

### 🖼 Main Screen (Online)
![Main Screen](screenshots/main_online.png)

### 🛑 Offline Mode (No Internet)
![Offline Mode](screenshots/offline_mode.png)

### 🔎 Search Feature
![Search](screenshots/search.png)

### 📂 Project Structure
![Project Structure](screenshots/project_structure.png)

---

## 🛠 Tech Stack

- **Jetpack Compose** — Modern declarative UI  
- **Room Database** — Local persistence & offline caching  
- **Retrofit** — Network calls (GET users)  
- **Kotlin Coroutines + Flow** — Asynchronous streams & reactive UI  
- **MVVM Architecture** — Clean separation of UI and data layers  
- **Material 3** — Modern UI components  

---

## 📡 API Used

JSONPlaceholder Public API  
**Endpoint used:**  
`https://jsonplaceholder.typicode.com/users`

---

## 📂 Project Structure

```
com.example.userdirectory
│
├── data
│   ├── local   # Room Database (UserEntity, UserDao, AppDatabase)
│   └── remote  # Retrofit (ApiService, RetrofitInstance, UserDto)
│
├── domain
│   └── UserRepository
│
├── ui
│   ├── UserDirectoryScreen
│   ├── UserViewModel
│   ├── UserViewModelFactory
│   └── components (optional)
│
├── ui.theme   # Material 3 theme files
│
└── UserDirectoryApp.kt
```

---

## 🧪 Features Implemented

- Fetch users from API (GET only)  
- Cache user list locally in Room  
- Offline-first architecture  
- Auto-refresh on app startup  
- Show cached data when offline  
- Display offline warning banner  
- Local search by name/email  
- Uses StateFlow + Compose for reactive UI updates  

---

## ▶ How to Run

1. Clone the repository  
2. Open it in Android Studio  
3. Allow Gradle to sync  
4. Connect a device or start an emulator  
5. Run the app via **Run ▶**