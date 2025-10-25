import java.util.*;
import java.net.HttpURLConnection;
import java.net.URL;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

public class WeatherApp {

    public static JSONObject getWeatherData(String locationName){
        JSONArray locationData = getLocationData(locationName);
        if(locationData == null || locationData.isEmpty()) return null;

        //get longitude and latitude data
        JSONObject location = (JSONObject) locationData.get(0);
        double latitude = ((Number) location.get("latitude")).doubleValue();
        double longitude = ((Number) location.get("longitude")).doubleValue();

        String urlString = "https://api.open-meteo.com/v1/forecast?" +
                "latitude=" + latitude + "&longitude=" + longitude +
                "&hourly=temperature_2m,weathercode,wind_speed_10m,relative_humidity_2m&timezone=auto";

        try {
            HttpURLConnection con = fetchApiResponse(urlString);
            if(con.getResponseCode() != 200){
                System.out.println("Error: Could not connect to API");
                return null;
            }

            StringBuilder resultJson = new StringBuilder();
            Scanner sc = new Scanner(con.getInputStream());
            while(sc.hasNext()){
                resultJson.append(sc.nextLine());
            }
            sc.close();
            con.disconnect();

            JSONParser parser = new JSONParser();
            JSONObject resultJsonObj = (JSONObject) parser.parse(resultJson.toString());
            JSONObject hourly = (JSONObject) resultJsonObj.get("hourly");

            JSONArray time = (JSONArray) hourly.get("time");
            int index = findIndexOfCurrentTime(time);
            if (index < 0 || index >= time.size()) {
                index = Math.max(0, time.size() - 1); // fallback
            }

            //temperature
            JSONArray temperatureData = (JSONArray) hourly.get("temperature_2m");
            double temperature = ((Number) temperatureData.get(index)).doubleValue();

            //weather code
            JSONArray weathercode = (JSONArray) hourly.get("weathercode");
            String weatherCondition = convertWeatherCode(((Number) weathercode.get(index)).longValue());

            //humidity
            JSONArray relativeHumidity = (JSONArray) hourly.get("relative_humidity_2m");
            long humidity = ((Number) relativeHumidity.get(index)).longValue();

            //windspeed
            JSONArray windspeedData = (JSONArray) hourly.get("wind_speed_10m");
            double windspeed = ((Number) windspeedData.get(index)).doubleValue();

            //create weather json obj so we can access from frontend
            JSONObject weatherData = new JSONObject();
            weatherData.put("temperature", temperature);
            weatherData.put("weather_condition", weatherCondition);
            weatherData.put("humidity", humidity);
            weatherData.put("windspeed", windspeed);

            return weatherData;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    public static JSONArray getLocationData(String locationName){
        locationName = locationName.replaceAll(" ", "+");
        String urlString = "https://geocoding-api.open-meteo.com/v1/search?name=" + 
                locationName + "&count=10&language=en&format=json";

        try {
            HttpURLConnection con = fetchApiResponse(urlString);
            if(con.getResponseCode() != 200){
                System.out.println("Error: Could not connect to API");
                return null;
            }

            StringBuilder resultJson = new StringBuilder();
            Scanner sc = new Scanner(con.getInputStream());
            while(sc.hasNext()){
                resultJson.append(sc.nextLine());
            }
            sc.close();
            con.disconnect();

            JSONParser parser = new JSONParser();
            JSONObject resultsJsonObj = (JSONObject) parser.parse(resultJson.toString());

            JSONArray locationData = (JSONArray) resultsJsonObj.get("results");
            return locationData;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    private static HttpURLConnection fetchApiResponse(String urlString){
        try {
            URL url = new URL(urlString);
            HttpURLConnection con = (HttpURLConnection) url.openConnection();
            con.setRequestMethod("GET");
            con.connect();
            return con;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    private static int findIndexOfCurrentTime(JSONArray timeList){
        String currentTime = getCurrentTime();
        for(int i = 0; i < timeList.size(); i++){
            String time = (String) timeList.get(i);
            if(time.startsWith(currentTime.substring(0, 13))) { // match hour
                return i;
            }
        }
        return -1;
    }

    public static String getCurrentTime(){
        LocalDateTime currentDateTime = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH':00'");
        return currentDateTime.format(formatter);
    }

    private static String convertWeatherCode(long weathercode){
        if(weathercode == 0L) return "Clear";
        else if(weathercode <= 3L) return "Cloudy";
        else if((weathercode >= 51L && weathercode <= 67L) || (weathercode >= 80L && weathercode <= 99L)) return "Rain";
        else if(weathercode >= 71L && weathercode <= 77L) return "Snow";
        return "Unknown";
    }
}




