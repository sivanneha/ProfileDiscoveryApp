Profile Discovery App - Android(Kotlin)

An Android application built with Jetpack Compose for profile management, discovery features and API integration using the MVVM architecture.

 1.Project Setup Instructions
   Prerequisites
Android Studio: Ladybug or newer
JDK: JDK 17
Gradle: version 8.0+

  Environment Configuration
Minimum SDK: 24
Target/Compile SDK: 36
Kotlin Version: 2.0.21

 2. Architecture Overview

The app follows the MVVM design pattern.

UI (Jetpack Compose) → ViewModel → Repository → Room (local) / Retrofit (remote)

UI Layer: Built entirely with Jetpack Compose. It observes states from ViewModels and renders them using Material 3 components.
ViewModel: Acts as a state holder. It manages UI state using StateFlow and handles user events by communicating with the Repository.
Repository Layer: Serves as the single source of truth for the UI. It merges data from the local database and remote API.
Room Database: Persists user credentials, personal profile data, and discovery profile favorite states.
Retrofit: Fetches real-time random quotes from the dummyjson.com API(GET https://dummyjson.com/quotes/random).
Navigation: Uses Navigation Compose with a NavGraph to manage transitions between Auth, Main Tabs, and Detail screens.

3. Libraries Used

Libraries	                   Purpose
Jetpack Compose and Material 3	 Building UI, Latest Material Design
Navigation Compose	         Navigation
Room	                         Local Database
Retrofit and Gson	         Network requests and JSON parsing
Coroutines and Flow	         Asynchronous
Coil	                         Image loading
Core splashscreen	         Splash screen integration


4. Assumptions and Decisions

Login/Register uses local database
No API key required
Images are loaded from drawable/resources
Data is stored locally where required.


Architecture Diagram

  UI (Compose)
      |
      v
   ViewModel
      |
      v
  Repository
      |
----------------
|              |
Room         Retrofit
Database     API
