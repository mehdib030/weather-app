# Weather App (Sunshine)

An Android weather application that displays weather forecasts using the **OpenWeatherMap** API. Users can view daily forecasts, detailed weather information, and customize their preferred location and units in settings.

## Tech Stack

- **Java** / **Android SDK**
- **OpenWeatherMap API**
- **RecyclerView** for forecast list
- **SharedPreferences** for user settings
- **Gradle**

## Features

- Daily weather forecast list
- Detailed view for each day (temperature, humidity, pressure, wind)
- Weather condition icons (clear, cloudy, rain, snow, storm, fog)
- Settings screen for location and temperature units
- Share weather details

## Project Structure

```
app/src/main/java/com/example/android/sunshine/
├── MainActivity.java                    # Forecast list screen
├── DetailActivity.java                  # Single day detail + share
├── ForecastAdapter.java                 # RecyclerView adapter
├── data/
│   └── SunshinePreferences.java         # User preferences
└── utilities/
    ├── NetworkUtils.java                # API calls
    ├── OpenWeatherJsonUtils.java        # JSON parsing
    ├── SunshineDateUtils.java           # Date formatting
    └── SunshineWeatherUtils.java        # Weather display helpers
```

## Prerequisites

- Android Studio
- An OpenWeatherMap API key — get one at https://openweathermap.org/api

## Setup

1. Clone the repository
2. Open in Android Studio
3. Add your API key in `NetworkUtils.java`
4. Sync Gradle files
5. Run on an emulator or connected device (API 21+)
