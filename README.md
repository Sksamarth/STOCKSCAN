# RScan - Professional Stock Pattern Scanner & Indicator Analysis App

RScan is a high-performance Android application built with Kotlin and Jetpack Compose designed for real-time stock pattern scanning, technical indicator analysis, and customizable market watchlists across the Indian stock market (NSE).

## 🚀 Features

### 🔍 Advanced Stock Pattern & Indicator Scanning
- **Candlestick Patterns**: Hammer, Inverted Hammer, Pin Bar, Doji, Shooting Star, Red Candle.
- **Technical Indicators**:
  - **Custom EMA Crossover**: Fast & Slow Exponential Moving Average crossover detection.
  - **MACD Crossover**: Fast, Slow, and Signal line momentum crossover detection.
  - **Volume Spikers**: Simple Moving Average (SMA) volume spike detection with customizable multiplier and period.
- **Breakout & Gap Analysis**:
  - **Range Breakout**: High/Low range breakouts within customizable time windows (e.g. 09:15 to 09:45).
  - **Precision Gap Up / Gap Down**: Detects true gaps where Today's Opening price opens above Yesterday's High (Gap Up) or below Yesterday's Low (Gap Down).

### ⚡ Performance & Parallel Processing
- **Throttled Parallel Scanning**: Processes stocks in parallel batches of 10 using Kotlin Coroutines (`async` / `awaitAll`) to deliver 5x-8x faster scanning without hitting Yahoo Finance API rate limits.
- **Intraday & Historical Date Support**: Scan live market data or select any custom date in the past with automatic historical back-fetching.

### 🛡️ Authentication & Backend Security
- **Email OTP Verification**: Seamless background OTP delivery using Google SMTP (`marketflowwwwww@gmail.com`) for one-time account registration.
- **Cloud Backend Management**: Supabase Auth integration with standalone Web Admin Panel (`supabase_admin_panel.html`) for user management, real-time access control, and account banning.

### 📊 Comprehensive Market Universe
- Integrated ~2,400 NSE symbols with pre-configured market watchlists:
  - **NIFTY 50**, **NIFTY NEXT 50**, **NIFTY 100**, **NIFTY 500**, **NIFTY 1000**, **NIFTY BANK**, **F&O STOCKS**, and **ALL STOCKS**.
  - **Custom Watchlists**: Create and manage personalized stock groups.

---

## 🛠️ Architecture & Tech Stack

- **Language**: Kotlin 100%
- **UI Framework**: Jetpack Compose with Material 3 Design
- **Architecture**: MVVM with Clean Architecture principles
- **Dependency Injection**: Hilt (Dagger)
- **Local Persistence**: Room Database v14
- **Networking**: Retrofit 2, OkHttp 4, Yahoo Finance API
- **Email Delivery**: JavaMail API via SSL/TLS SMTP (Port 465 / 587)
- **Authentication**: Supabase Auth + Local Encrypted Session Store

---

## 📋 Setup & Installation

### Prerequisites
- Android Studio Ladybug (2024.2.1+) or newer
- JDK 17
- Android SDK 34+

### Building the Project
```bash
# Clone the repository
git clone https://github.com/Sksamarth/STOCKSCAN.git
cd STOCKSCAN

# Build Debug APK
./gradlew assembleDebug
```

The compiled APK will be located at:
`app/build/outputs/apk/debug/app-debug.apk`

---

## 🔒 Security Notice
- All SMTP credentials and backend email options are handled exclusively on the backend/coroutine layer and are **never displayed on the user interface** to ensure max security.
- Admin Panel access for user management is maintained securely via `supabase_admin_panel.html` using Supabase `service_role` secrets.

---

## 📜 License
Developed for professional stock scanning & market analysis.
