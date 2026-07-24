# Stock Pattern Scanner (Upstox) - Android

Production-ready Android app scaffold built with Kotlin, Jetpack Compose, MVVM, Hilt, Retrofit, Room, WorkManager, and secure session storage.

## Features Implemented
- Upstox OAuth connect flow (official authorization URL + callback handling)
- Secure token storage via Android Keystore + EncryptedSharedPreferences
- Splash -> Connect -> Dashboard -> Scanner -> Results navigation
- Scanner settings (pattern toggles, timeframe, notifications, watchlist type)
- Watchlist support (NIFTY 50 / 100 / 200 / F&O / custom)
- Pattern scanners:
  - Hammer
  - Inverted Hammer
  - Pin Bar
  - First 5-minute red candle
- Room persistence:
  - watchlist
  - scan_results
  - notification_history
  - user_preferences
- Background scanning via WorkManager (5m loop + 15m + 30m + hourly + daily)
- Duplicate-notification prevention by stock + pattern + candle key
- Search/sort/pull-to-refresh on results

## Project Structure
`com.stockscanner`
- `ui`, `navigation`, `screens`, `viewmodel`
- `repository`, `network`, `scanner`
- `worker`, `database`, `dao`, `entity`, `model`
- `notification`, `utils`, `di`

## Upstox OAuth Setup
1. Create an Upstox app in your own Upstox developer account.
2. Configure redirect URI as `stockscanner://oauth` (or provide your own URI in the app connect screen).
3. Run the app.
4. On first launch, enter:
   - Client ID
   - Redirect URI
   - Client Secret (if required by your app type)
5. Tap **Connect Upstox** and complete login/authorization.

## Build
Open in latest Android Studio and sync Gradle.

If you use command line:
```bash
./gradlew assembleDebug
```

## Notes
- WorkManager periodic work has Android system constraints; this project includes a 5-minute loop with chained one-time work plus periodic workers for larger intervals.
- Predefined watchlists include representative stocks and can be expanded by extending `PredefinedWatchlists`.
