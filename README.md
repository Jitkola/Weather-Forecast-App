#  Weather Forecast Application (Java Swing)

##  Overview
This is a simple **Weather Forecast Application** built using **Java Swing**.  
It fetches real-time weather information such as **temperature**, **weather condition**, **wind speed**, and **humidity** for any city using the **Open-Meteo API**.  
The application provides a clean and user-friendly interface to quickly view current weather data.

---

##  Features
✅ Search weather by city name  
✅ Displays current temperature and weather condition  
✅ Shows wind speed (10m) and relative humidity (2m)  
✅ Automatically adjusts based on the user's time zone  
✅ Dynamic weather icons (Clear, Cloudy, Rain, Snow)  
✅ Simple and responsive Swing GUI

---

##  Tools & Technologies
- **Language:** Java  
- **Framework:** Swing (Java GUI Library)  
- **API:** [Open-Meteo Weather API](https://open-meteo.com/)  
- **Library:** `json-simple` (for JSON parsing)  
- **IDE:** IntelliJ IDEA / Eclipse / VS Code  
- **JDK Version:** Java 21 or later  

---

##  Components Used

| Component | Purpose |
|------------|----------|
| `JFrame` | Main application window |
| `JLabel` | Displays weather icons, text, and weather data |
| `JTextField` | For entering the city name |
| `JButton` | For triggering the weather search |
| `ImageIcon` | For displaying dynamic weather and status images |
| `JSONParser`, `JSONObject`, `JSONArray` | For parsing API responses |
| `HttpURLConnection` | For connecting to the weather API |

---

##  How to Run

###  Prerequisites
- Install **JDK 21** or above  
- Download `json-simple-1.1.1.jar` and place it inside the `lib` folder  
- Ensure all image assets are placed in the `src/assets` directory  
- Folder structure should look like this:

D:\WeatherForecastApp
├── src
│ ├── WeatherApp.java
│ ├── WeatherAppGUI.java
│ ├── Launcher.java
│ └── assets
│ ├── cloudy.png
│ ├── clear.png
│ ├── rain.png
│ ├── snow.png
│ ├── humidity.png
│ ├── windspeed.png
│ └── search.png
└── lib
└── json-simple-1.1.1.jar


---

### 🧾 Compile Command & Run Command
javac -cp ".;D:\WeatherForecastApp\lib\json-simple-1.1.1.jar" D:\WeatherForecastApp\src\*.java
java -cp ".;D:\WeatherForecastApp\lib\json-simple-1.1.1.jar;D:\WeatherForecastApp\src" Launcher

## Preview

## Main Interface:
Displays current temperature, condition icon, humidity, and wind speed dynamically.

## API Reference

This project uses the Open-Meteo API for:

Geocoding (latitude & longitude)

Hourly weather forecast

Temperature (2m)

Weather code

Wind speed (10m)

Relative humidity (2m)

More details at: https://open-meteo.com/

## Future Enhancements

Add 5-day forecast

Display sunrise & sunset times

Include support for dark mode UI

## Author

Developed by Jayant Singh


