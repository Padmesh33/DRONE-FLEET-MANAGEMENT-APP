# Drone Fleet Management App

A production-ready Android application that displays a list of drones with comprehensive features for searching, filtering, sorting, and viewing detailed drone information.

## Features

✅ **Drone List Screen** - Display drones with ID, Name, Battery, Status, and Location
✅ **Search Functionality** - Search by Drone ID, Name, or Location
✅ **Filter Functionality** - Filter drones by status (Flying, Idle, Charging)
✅ **Sort Functionality** - Sort drones by battery percentage (High to Low, Low to High)
✅ **Drone Detail Screen** - View comprehensive drone details including altitude, speed, and battery status
✅ **Battery Indicator** - Visual battery status (Healthy >50%, Warning 20-50%, Critical <20%)
✅ **Pull to Refresh** - Refresh drone data
✅ **Room Database** - Local persistent storage of drone data
✅ **MVVM Architecture** - Clean architecture with separation of concerns
✅ **Material Design 3** - Modern UI with Material Components

## Technology Stack

- **Language:** Kotlin
- **Architecture:** MVVM (Model-View-ViewModel)
- **UI Framework:** Android Jetpack (ViewBinding, RecyclerView, Navigation)
- **Database:** Room Database (SQLite)
- **Networking:** Retrofit + OkHttp (ready for API integration)
- **Dependency Injection:** Hilt
- **Concurrency:** Coroutines + Flow
- **Material Design:** Material Components 3

## Project Structure

```
app/src/main/
├── java/com/generalaeronautics/dronefleet/
│   ├── model/              # Data models (Drone, BatteryStatus)
│   ├── db/                 # Database (DroneDatabase, DroneDao)
│   ├── repository/         # Data repository layer
│   ├── viewmodel/          # ViewModels for UI state management
│   ├── ui/                 # Activities (MainActivity, DroneDetailActivity)
│   ├── adapter/            # RecyclerView adapters
│   └── util/               # Utility classes
├── res/
│   ├── layout/             # Activity and item layouts
│   ├── values/             # Resources (strings, colors, themes)
│   ├── drawable/           # Drawable resources
│   └── menu/               # Menu definitions
└── AndroidManifest.xml
```

## Setup Instructions

### Prerequisites
- Android Studio Arctic Fox or later
- Android SDK 24 (API 24) or higher
- Gradle 8.0+

### Steps to Open in Android Studio

1. **Extract the ZIP file**
   ```bash
   unzip drone-fleet-app.zip
   cd drone-fleet-app
   ```

2. **Open in Android Studio**
   - Open Android Studio
   - Click "Open" and select the `drone-fleet-app` directory
   - Android Studio will automatically detect and configure the project

3. **Wait for Gradle Sync**
   - Let Gradle finish syncing and downloading dependencies
   - This may take 2-5 minutes on first setup

4. **Build the Project**
   - Go to `Build` → `Make Project` or press `Ctrl+F9`
   - Wait for the build to complete

5. **Run on Emulator or Device**
   - Connect a physical Android device or launch an emulator
   - Click `Run` → `Run 'app'` or press `Shift+F10`
   - Select your target device and click OK

## Features Overview

### 1. Drone List Screen
- RecyclerView displaying all drones
- Shows: ID, Name, Battery %, Status, Location
- Battery indicator with color coding
- Click on a drone to view full details

### 2. Search Functionality
- Real-time search as you type
- Search by:
  - Drone ID (e.g., "GA-001")
  - Drone Name (e.g., "Survey Drone")
  - Location (e.g., "Mysore")

### 3. Filter by Status
- Flying
- Idle
- Charging
- View all drones (clear filter)

### 4. Sort by Battery
- High to Low (Descending)
- Low to High (Ascending)
- No sort (Default order)

### 5. Drone Detail Screen
Shows complete information:
- Drone ID and Name
- Current Status
- Location
- Battery Status with visual indicator
- Altitude (meters)
- Speed (km/h)
- Last Updated timestamp

### 6. Battery Status Indicator
- **Healthy** (Green): Battery > 50%
- **Warning** (Yellow/Orange): Battery 20-50%
- **Critical** (Red): Battery < 20%

## Code Quality Features

✅ MVVM Architecture with clear separation
✅ Repository Pattern for data management
✅ Coroutines and Flow for async operations
✅ LiveData for reactive UI updates
✅ ViewBinding for type-safe view access
✅ Room Database with Dao pattern
✅ Proper error handling
✅ Material Design components
✅ Null safety with Kotlin

## Sample Data

The app includes sample drone data:
- GA-001: Survey Drone (85% battery, Flying, Mysore)
- GA-002: Spray Drone (42% battery, Idle, Mandya)
- GA-003: Mapping Drone (18% battery, Charging, Bangalore)
- GA-004: Inspection Drone (67% battery, Flying, Tumkur)
- GA-005: Agriculture Drone (95% battery, Idle, Hassan)

## Future Enhancement Possibilities

- Real API integration with Retrofit
- WebSocket support for real-time drone tracking
- Map integration for drone location visualization
- Push notifications for critical battery status
- Dark mode support
- Dashboard with statistics
- Drone telemetry charts
- Multi-language support

## API Ready

The app is structured to easily integrate with a real backend:
1. Create API endpoints in your service
2. Replace mock data in `DroneRepository` with Retrofit calls
3. Update ViewModels to handle API responses
4. Implement proper error handling for network failures

## Performance Optimizations

- DiffUtil for efficient RecyclerView updates
- Coroutines for non-blocking database operations
- Flow for reactive data streams
- View recycling in RecyclerView
- Efficient search and filter algorithms

## Dependencies

- AndroidX libraries (Core, AppCompat, Lifecycle)
- Material Components 3
- Room Database
- Retrofit 2
- Gson
- Hilt (Dependency Injection)
- Coroutines
- Navigation Components

## License

This project is provided as-is for educational purposes.

## Support

For issues or questions about the project structure and implementation, refer to:
- Android Developer Documentation: https://developer.android.com
- Jetpack Architecture Guide: https://developer.android.com/jetpack/guide
- Material Design: https://material.io/design

---

**Build Status:** Production Ready ✅
**Last Updated:** June 2024
**Target API:** 34 (Android 14)
**Minimum API:** 24 (Android 7.0)
